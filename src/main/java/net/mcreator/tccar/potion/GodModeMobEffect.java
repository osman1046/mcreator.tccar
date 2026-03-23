
package net.mcreator.tccar.potion;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.tccar.procedures.GodModeOnEffectActiveTickProcedure;

public class GodModeMobEffect extends MobEffect {
	public GodModeMobEffect() {
		super(MobEffectCategory.BENEFICIAL, -1);
	}

	@Override
	public String getDescriptionId() {
		return "effect.tccar.god_mode";
	}

	@Override
	public void applyEffectTick(LivingEntity entity, int amplifier) {
		GodModeOnEffectActiveTickProcedure.execute(entity);
	}

	@Override
	public boolean isDurationEffectTick(int duration, int amplifier) {
		return true;
	}
}
