package io.github.moosyu.player.fishing.handlers;

import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import org.joml.Matrix3x2fStack;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import static io.github.moosyu.Unshattered.MODID;

@EventBusSubscriber(modid = MODID, value = Dist.CLIENT)
public class FishingIndicatorHandler {
    private static final Identifier FISHING_WARNING = UnshatteredUtils.getUnshatteredIdentifier("textures/gui/fishing_warning_exclam.png");
    private static final int TEXTURE_SIZE = 16;
    private static final int HALF_WIDTH = 8;
    private static final int APPROACHING_U = 0;
    private static final int BITING_U = 8;

    public static boolean fishApproaching = false;
    private static boolean lastBiting = false;
    private static boolean hadState = false;
    private static float stateStartTime = 0f;

    @SubscribeEvent
    public static void onRenderGui(RenderGuiEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();
        Player player = minecraft.player;
        if (player == null) {
            return;
        }

        FishingHook hook = player.fishing;
        if (hook == null || hook.isRemoved()) {
            // doesn't let stale state carry over to the next cast
            resetState();
            return;
        }

        boolean biting = hook.getEntityData().get(FishingHook.DATA_BITING);
        if (!biting && !fishApproaching) {
            hadState = false;
            return;
        }

        float partialTick = minecraft.getDeltaTracker().getGameTimeDeltaPartialTick(false);
        float time = hook.tickCount + partialTick;

        // restart the animation whenever the state changes (or a new cast begins)
        if (!hadState || biting != lastBiting || time < stateStartTime) {
            stateStartTime = time;
            lastBiting = biting;
            hadState = true;
        }
        float age = time - stateStartTime;

        Camera camera = minecraft.gameRenderer.getMainCamera();
        Vec3 cameraPos = camera.position();
        Quaternionf inverse = new Quaternionf(camera.rotation()).conjugate();

        Vec3 hookPos = hook.getPosition(partialTick);
        Vector3f relativePosition = new Vector3f((float) (hookPos.x - cameraPos.x), (float) (hookPos.y + 0.6 - cameraPos.y), (float) (hookPos.z - cameraPos.z));
        relativePosition.rotate(inverse);

        float depth = -relativePosition.z;
        if (depth <= 0.05f) {
            return;
        }

        GuiGraphicsExtractor graphics = event.getGuiGraphics();
        double aspect = (double) graphics.guiWidth() / graphics.guiHeight();
        double projectionScale = 1.0 / Math.tan(Math.toRadians(minecraft.options.fov().get()) / 2.0);

        double normalizedDeviceX = (relativePosition.x / depth) * projectionScale / aspect;
        double normalizedDeviceY = (relativePosition.y / depth) * projectionScale;

        // ndc has 0,0 at centre, screen coordinates need 0,0 at top left
        float screenX = (float) ((normalizedDeviceX * 0.5 + 0.5) * graphics.guiWidth());
        float screenY = (float) ((0.5 - normalizedDeviceY * 0.5) * graphics.guiHeight());

        // 0.5 is the indicator's height in blocks
        double pixelsPerBlock = (graphics.guiHeight() * 0.5) * projectionScale / depth;
        float scale = Mth.clamp((float) (0.5 * pixelsPerBlock / TEXTURE_SIZE), 0.25f, 3.0f);

        float popProgress = Mth.clamp(age / 6f, 0f, 1f);
        // from ease out back function
        float overshoot = 1.70158f;
        float remaining = popProgress - 1f;
        float pop = 1f + (overshoot + 1f) * Mth.cube(remaining) + overshoot * Mth.square(remaining);

        float phase = (age * 0.22f) % 1f;
        float air = biting ? 4f * phase * (1f - phase) : 1f;
        float squash = (float) Math.pow(1f - air, 6); // only strong right at landing
        float hopHeight = TEXTURE_SIZE * scale * (biting ? 0.7f : 0.35f);
        float hopPx = air * hopHeight;
        float stretchY = 1f + 0.12f * air - 0.25f * squash;
        float stretchX = 1f - 0.05f * air + 0.25f * squash;

        float tiltDeg = biting ? Mth.sin(time * 2.2f) * 14f : Mth.sin(time * 0.15f) * 3f;

        // pulse is like stretch except it affects actual scale ratio
        float pulse = biting ? 1f + 0.08f * Mth.sin(time * 1.4f) : 1f;
        float finalScale = scale * Math.max(pop, 0f) * pulse;

        Matrix3x2fStack pose = graphics.pose();

        pose.pushMatrix();
        pose.translate(screenX, screenY - hopPx);
        pose.rotate((float) Math.toRadians(tiltDeg));
        pose.scale(finalScale * stretchX, finalScale * stretchY);
        // anchor bottom-centre so the mark sits on top of the bobber
        graphics.blit(RenderPipelines.GUI_TEXTURED,
                FISHING_WARNING,
                -HALF_WIDTH / 2,
                -TEXTURE_SIZE,
                biting ? BITING_U : APPROACHING_U,
                0,
                HALF_WIDTH,
                TEXTURE_SIZE,
                TEXTURE_SIZE,
                TEXTURE_SIZE
        );
        pose.popMatrix();
    }

    @SubscribeEvent
    public static void onClientPlayerLogout(ClientPlayerNetworkEvent.LoggingOut event) {
        resetState();
    }

    private static void resetState() {
        fishApproaching = false;
        hadState = false;
    }
}