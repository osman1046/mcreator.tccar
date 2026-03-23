
package net.mcreator.tccar.client.renderer;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

import net.mcreator.tccar.entity.PlainDwellerEntity;
import net.mcreator.tccar.client.model.Modelasdasdads;

public class PlainDwellerRenderer extends MobRenderer<PlainDwellerEntity, Modelasdasdads<PlainDwellerEntity>> {
	public PlainDwellerRenderer(EntityRendererProvider.Context context) {
		super(context, new Modelasdasdads(context.bakeLayer(Modelasdasdads.LAYER_LOCATION)), 0.5f);
	}

	@Override
	public ResourceLocation getTextureLocation(PlainDwellerEntity entity) {
		return new ResourceLocation("tccar:textures/entities/texture_1.png");
	}
}
