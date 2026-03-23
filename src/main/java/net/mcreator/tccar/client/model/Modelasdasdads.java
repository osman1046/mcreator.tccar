package net.mcreator.tccar.client.model;

import net.minecraft.world.entity.Entity;
import net.minecraft.util.Mth;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.EntityModel;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

// Made with Blockbench 5.0.7
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports
public class Modelasdasdads<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in
	// the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("tccar", "modelasdasdads"), "main");
	public final ModelPart Herey;
	public final ModelPart sabacak;
	public final ModelPart solbacak;

	public Modelasdasdads(ModelPart root) {
		this.Herey = root.getChild("Herey");
		this.sabacak = this.Herey.getChild("sabacak");
		this.solbacak = this.Herey.getChild("solbacak");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();
		PartDefinition Herey = partdefinition.addOrReplaceChild("Herey", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 24.0F, 0.0F, 0.0F, 3.1416F, 0.0F));
		PartDefinition cube_r1 = Herey.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(-1, 17).addBox(-4.0F, -9.0F, 0.0F, 8.0F, 9.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -24.0F, 0.0F, 0.3927F, 0.0F, 0.0F));
		PartDefinition cube_r2 = Herey.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 30).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 16.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-4.0F, -40.0F, 6.0F, -0.6906F, 0.1119F, 0.1343F));
		PartDefinition cube_r3 = Herey.addOrReplaceChild("cube_r3",
				CubeListBuilder.create().texOffs(22, 0).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 26.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(22, 27).addBox(-13.0F, -2.0F, -1.0F, 2.0F, 26.0F, 1.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(6.0F, -29.0F, -2.0F, 0.4363F, 0.0F, 0.0F));
		PartDefinition cube_r4 = Herey.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(28, 12).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 16.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(4.0F, -40.0F, 6.0F, -0.6906F, -0.1119F, -0.1343F));
		PartDefinition cube_r5 = Herey.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(26, -2).addBox(-3.0F, -10.0F, -3.0F, 6.0F, 10.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -42.0F, 8.0F, -0.2618F, 0.0F, 0.0F));
		PartDefinition cube_r6 = Herey.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(-1, -1).addBox(-4.0F, -15.0F, 0.0F, 8.0F, 15.0F, 4.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(0.0F, -33.0F, -4.0F, -0.7418F, 0.0F, 0.0F));
		PartDefinition cube_r7 = Herey.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(8, 30).addBox(-1.0F, -14.0F, -1.0F, 2.0F, 14.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.0F, 0.0F, 2.0F, 0.3491F, 0.0F, 0.0F));
		PartDefinition sabacak = Herey.addOrReplaceChild("sabacak", CubeListBuilder.create(), PartPose.offset(0.0F, -24.0F, 0.0F));
		PartDefinition cube_r8 = sabacak.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(36, 28).addBox(-1.0F, -14.0F, -1.0F, 2.0F, 14.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(3.0F, 11.0F, -2.0F, -0.3054F, 0.0F, 0.0F));
		PartDefinition solbacak = Herey.addOrReplaceChild("solbacak", CubeListBuilder.create(), PartPose.offset(0.0F, -24.0F, 0.0F));
		PartDefinition cube_r9 = solbacak.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(28, 30).addBox(-1.0F, -14.0F, -1.0F, 2.0F, 14.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.0F, 24.0F, 2.0F, 0.3491F, 0.0F, 0.0F));
		PartDefinition cube_r10 = solbacak.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(36, 12).addBox(-1.0F, -14.0F, -1.0F, 2.0F, 14.0F, 2.0F, new CubeDeformation(0.0F)),
				PartPose.offsetAndRotation(-3.0F, 11.0F, -2.0F, -0.3054F, 0.0F, 0.0F));
		return LayerDefinition.create(meshdefinition, 64, 64);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		Herey.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.sabacak.xRot = Mth.cos(limbSwing * 1.0F) * 1.0F * limbSwingAmount;
		this.solbacak.xRot = Mth.cos(limbSwing * 1.0F) * -1.0F * limbSwingAmount;
	}
}
