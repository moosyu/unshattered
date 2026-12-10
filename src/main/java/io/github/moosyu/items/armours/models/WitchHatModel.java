package io.github.moosyu.items.armours.models;

import io.github.moosyu.util.UnshatteredUtils;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;

public class WitchHatModel extends HumanoidModel<HumanoidRenderState> {
	public static final ModelLayerLocation LAYER_LOCATION =
			new ModelLayerLocation(UnshatteredUtils.getUnshatteredIdentifier("witch_hat"), "main");

	public WitchHatModel(ModelPart root) {
		super(root);
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition mesh = new MeshDefinition();
		PartDefinition root = mesh.getRoot();

		// Empty head: carries the rotation but draws nothing itself
		PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.ZERO);

		// "hat" must be a CHILD OF HEAD (HumanoidModel does head.getChild("hat"))
		head.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.ZERO);

		// These five are looked up on the root
		root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.ZERO);
		root.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.ZERO);
		root.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.ZERO);
		root.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.ZERO);
		root.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.ZERO);

		// Your hat geometry, hung off the empty head
		PartDefinition headwear = head.addOrReplaceChild("headwear",
				CubeListBuilder.create().texOffs(0, 0)
						.addBox(0.0f, 0.0f, 0.0f, 10.0f, 2.0f, 10.0f, new CubeDeformation(0.0f)),
				PartPose.offset(-5.0f, -9.05f, -5.0f));

		PartDefinition hat2 = headwear.addOrReplaceChild("hat2",
				CubeListBuilder.create().texOffs(0, 12)
						.addBox(-3.1037f, -3.7577f, -3.2011f, 7.0f, 4.0f, 7.0f, new CubeDeformation(0.0f)),
				PartPose.offsetAndRotation(4.75f, 0.0f, 5.0f, -0.0524f, 0.0f, 0.0262f));

		PartDefinition hat3 = hat2.addOrReplaceChild("hat3",
				CubeListBuilder.create().texOffs(0, 23)
						.addBox(-2.032f, -3.084f, -1.3186f, 4.0f, 4.0f, 4.0f, new CubeDeformation(0.0f)),
				PartPose.offsetAndRotation(0.5078f, -4.4508f, -0.212f, -0.1047f, 0.0f, 0.0524f));

		hat3.addOrReplaceChild("hat4",
				CubeListBuilder.create().texOffs(16, 23)
						.addBox(0.0f, 0.0f, 0.0f, 1.0f, 2.0f, 1.0f, new CubeDeformation(0.25f)),
				PartPose.offsetAndRotation(-0.282f, -5.084f, 0.6814f, -0.2094f, 0.0f, 0.1047f));

		return LayerDefinition.create(mesh, 32, 32);
	}
}