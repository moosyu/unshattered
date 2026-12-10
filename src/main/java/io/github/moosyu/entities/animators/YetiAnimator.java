package io.github.moosyu.entities.animators;

import io.github.moosyu.entities.mob.Yeti;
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

public class YetiAnimator extends AzEntityAnimator<Yeti> {
    private static final Identifier ANIMATIONS = UnshatteredUtils.getUnshatteredIdentifier("animations/entity/mobs/yeti.animation.json");
    private static final String ACTION_CONTROLLER = "action";
    private static final int ATTACK_FADE_OUT_TICKS = 6;
    private static final String HEAD_BONE = "head";
    // should keep >= maxBodyTwist() in yeti or things look out of whack
    private static final float MAX_YAW = 30.0f;
    private static final float MAX_PITCH = 30.0f;

    @Override
    public void registerControllers(AzAnimationControllerContainer<Yeti> controllers) {
        controllers.add(AzAnimationController.builder(this, "base").build());
        controllers.add(AzAnimationController.builder(this, ACTION_CONTROLLER).build());
    }

    @Override
    public @NonNull Identifier getAnimationLocation(Yeti yeti) {
        return ANIMATIONS;
    }

    @Override
    public void setCustomAnimations(Yeti yeti, float partialTicks) {
        super.setCustomAnimations(yeti, partialTicks);

        applyHeadRotation(yeti, partialTicks);
        updateActionFade(yeti);
    }

    private void updateActionFade(Yeti yeti) {
        AzAnimationController<Yeti> action = getAnimationControllerContainer().getOrNull(ACTION_CONTROLLER);
        if (action == null) {
            return;
        }

        if (yeti.isAttacking()) {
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

    private void applyHeadRotation(Yeti yeti, float partialTicks) {
        AzBoneCache boneCache = context().boneCache();
        AzBone head = boneCache.getBakedModel().getBoneOrNull(HEAD_BONE);
        if (head == null) {
            return;
        }

        // rotLerp so interpolation takes the short way around the 360 wrap
        float bodyYaw = Mth.rotLerp(partialTicks, yeti.yBodyRotO, yeti.yBodyRot);
        float headYaw = Mth.rotLerp(partialTicks, yeti.yHeadRotO, yeti.yHeadRot);
        float yaw = Mth.clamp(Mth.wrapDegrees(headYaw - bodyYaw), -MAX_YAW, MAX_YAW);
        float pitch = Mth.clamp(Mth.lerp(partialTicks, yeti.xRotO, yeti.getXRot()), -MAX_PITCH, MAX_PITCH);
        AzBoneSnapshot initial = head.getInitialAzSnapshot();
        boolean animated = boneCache.wasRotationAnimatedThisFrame(head);
        float baseX = animated ? head.getRotX() : initial.getRotX();
        float baseY = animated ? head.getRotY() : initial.getRotY();

        head.setRotX(baseX + pitch * Mth.DEG_TO_RAD);
        // head's y rotation runs opposite to minecraft's for whatever reason
        head.setRotY(baseY + -yaw * Mth.DEG_TO_RAD);
    }
}