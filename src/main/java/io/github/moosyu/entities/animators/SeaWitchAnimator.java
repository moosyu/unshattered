package io.github.moosyu.entities.animators;

import io.github.moosyu.entities.mob.SeaWitch;
import io.github.moosyu.util.UnshatteredUtils;
import mod.azure.azurelib.animation.cache.AzBoneCache;
import mod.azure.azurelib.animation.controller.AzAnimationController;
import mod.azure.azurelib.animation.controller.AzAnimationControllerContainer;
import mod.azure.azurelib.animation.impl.AzEntityAnimator;
import mod.azure.azurelib.model.AzBone;
import mod.azure.azurelib.model.AzBoneSnapshot;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import org.jspecify.annotations.NonNull;

public class SeaWitchAnimator extends AzEntityAnimator<SeaWitch> {
    private static final Identifier ANIMATIONS = UnshatteredUtils.getUnshatteredIdentifier("animations/entity/mobs/sea_witch.animation.json");
    private static final String ACTION_CONTROLLER = "action";
    private static final int ATTACK_FADE_OUT_TICKS = 6;
    private static final String HEAD_BONE = "head_group";
    private static final float MAX_YAW = 50.0f;
    private static final float MAX_PITCH = 30.0f;
    private static final float YAW_SIGN = -1.0f;
    private static final float PITCH_SIGN = -1.0f;

    @Override
    public void registerControllers(AzAnimationControllerContainer<SeaWitch> controllers) {
        controllers.add(AzAnimationController.builder(this, "base").build());
        controllers.add(AzAnimationController.builder(this, ACTION_CONTROLLER).build());
    }

    @Override
    public @NonNull Identifier getAnimationLocation(SeaWitch witch) {
        return ANIMATIONS;
    }

    @Override
    public void setCustomAnimations(SeaWitch witch, float partialTicks) {
        super.setCustomAnimations(witch, partialTicks);

        applyHeadRotation(witch, partialTicks);
        updateActionFade(witch);
    }

    private void updateActionFade(SeaWitch witch) {
        AzAnimationController<SeaWitch> action = getAnimationControllerContainer().getOrNull(ACTION_CONTROLLER);
        if (action == null) {
            return;
        }

        if (witch.isAttacking()) {
            if (action.isFadingWeight() || action.weight() < 1.0) {
                action.setWeight(1.0);
            }

            return;
        }

        if (action.stateMachine().isStopped() || action.isFadingWeight()) {
            return;
        }

        if (action.weight() <= 0.001) {
            action.stateMachine().stop();
            action.setWeight(1.0);
            return;
        }

        action.fadeWeight(0.0, ATTACK_FADE_OUT_TICKS);
    }

    private void applyHeadRotation(SeaWitch witch, float partialTicks) {
        AzBoneCache boneCache = context().boneCache();
        AzBone head = boneCache.getBakedModel().getBoneOrNull(HEAD_BONE);
        if (head == null) {
            return;
        }

        float bodyYaw = Mth.rotLerp(partialTicks, witch.yBodyRotO, witch.yBodyRot);
        float headYaw = Mth.rotLerp(partialTicks, witch.yHeadRotO, witch.yHeadRot);
        float yaw = Mth.clamp(Mth.wrapDegrees(headYaw - bodyYaw), -MAX_YAW, MAX_YAW);
        float pitch = Mth.clamp(Mth.lerp(partialTicks, witch.xRotO, witch.getXRot()), -MAX_PITCH, MAX_PITCH);

        AzBoneSnapshot initial = head.getInitialAzSnapshot();
        boolean animated = boneCache.wasRotationAnimatedThisFrame(head);
        float baseX = animated ? head.getRotX() : initial.getRotX();
        float baseY = animated ? head.getRotY() : initial.getRotY();

        head.setRotX(baseX + (PITCH_SIGN * pitch) * Mth.DEG_TO_RAD);
        head.setRotY(baseY + (YAW_SIGN * yaw) * Mth.DEG_TO_RAD);
    }
}