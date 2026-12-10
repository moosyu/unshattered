package io.github.moosyu.entities.animators;

import io.github.moosyu.entities.mob.Frosty;
import io.github.moosyu.util.UnshatteredUtils;
import mod.azure.azurelib.animation.cache.AzBoneCache;
import mod.azure.azurelib.animation.controller.AzAnimationController;
import mod.azure.azurelib.animation.controller.AzAnimationControllerContainer;
import mod.azure.azurelib.animation.impl.AzEntityAnimator;
import mod.azure.azurelib.model.AzBakedModel;
import mod.azure.azurelib.model.AzBone;
import mod.azure.azurelib.model.AzBoneSnapshot;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import org.jspecify.annotations.NonNull;

public class FrostyAnimator extends AzEntityAnimator<Frosty> {
    private static final Identifier ANIMATIONS = UnshatteredUtils.getUnshatteredIdentifier("animations/entity/mobs/frosty.animation.json");
    private static final String ACTION_CONTROLLER = "action";
    private static final int ATTACK_FADE_OUT_TICKS = 6;
    private static final String MIDDLE_BONE = "body";
    private static final String HEAD_BONE = "head";
    private static final float MAX_YAW = 90.0f;
    private static final float MAX_PITCH = 40.0f;
    private static final float MIDDLE_YAW_SHARE = 0.55f;
    private static final float HEAD_YAW_SHARE = 0.45f;
    private static final float MIDDLE_PITCH_SHARE = 0.25f;
    private static final float HEAD_PITCH_SHARE = 0.75f;

    @Override
    public void registerControllers(AzAnimationControllerContainer<Frosty> controllers) {
        controllers.add(AzAnimationController.builder(this, ACTION_CONTROLLER).build());
    }

    @Override
    public @NonNull Identifier getAnimationLocation(Frosty frosty) {
        return ANIMATIONS;
    }

    @Override
    public void setCustomAnimations(Frosty frosty, float partialTicks) {
        super.setCustomAnimations(frosty, partialTicks);

        applyHeadRotation(frosty, partialTicks);
        updateActionFade(frosty);
    }

    private void updateActionFade(Frosty frosty) {
        AzAnimationController<Frosty> action = getAnimationControllerContainer().getOrNull(ACTION_CONTROLLER);
        if (action == null) {
            return;
        }

        if (frosty.isAttacking()) {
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

    private void applyHeadRotation(Frosty frosty, float partialTicks) {
        AzBoneCache boneCache = context().boneCache();
        AzBakedModel model = boneCache.getBakedModel();
        AzBone middle = model.getBoneOrNull(MIDDLE_BONE);
        AzBone head = model.getBoneOrNull(HEAD_BONE);
        if (middle == null || head == null) {
            return;
        }

        float bodyYaw = Mth.rotLerp(partialTicks, frosty.yBodyRotO, frosty.yBodyRot);
        float yaw = Mth.clamp(Mth.wrapDegrees(frosty.getViewYRot(partialTicks) - bodyYaw), -MAX_YAW, MAX_YAW);
        float pitch = Mth.clamp(frosty.getViewXRot(partialTicks), -MAX_PITCH, MAX_PITCH);

        turn(boneCache, middle, yaw * MIDDLE_YAW_SHARE, pitch * MIDDLE_PITCH_SHARE);
        turn(boneCache, head,   yaw * HEAD_YAW_SHARE,   pitch * HEAD_PITCH_SHARE);
    }

    private static void turn(AzBoneCache boneCache, AzBone bone, float yawDegrees, float pitchDegrees) {
        AzBoneSnapshot initial = bone.getInitialAzSnapshot();
        float baseX = boneCache.wasRotationAnimatedThisFrame(bone) ? bone.getRotX() : initial.getRotX();
        float baseY = boneCache.wasRotationAnimatedThisFrame(bone) ? bone.getRotY() : initial.getRotY();

        bone.setRotX(baseX + pitchDegrees * Mth.DEG_TO_RAD);
        bone.setRotY(baseY + yawDegrees * Mth.DEG_TO_RAD);
    }
}