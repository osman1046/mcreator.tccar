
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.tccar.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.effect.MobEffect;

import net.mcreator.tccar.potion.GodModeMobEffect;
import net.mcreator.tccar.potion.BleedMobEffect;
import net.mcreator.tccar.TccarMod;

public class TccarModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, TccarMod.MODID);
	public static final RegistryObject<MobEffect> BLEED = REGISTRY.register("bleed", () -> new BleedMobEffect());
	public static final RegistryObject<MobEffect> GOD_MODE = REGISTRY.register("god_mode", () -> new GodModeMobEffect());
}
