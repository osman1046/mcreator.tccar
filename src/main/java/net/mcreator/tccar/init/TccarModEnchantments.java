
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.tccar.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.item.enchantment.Enchantment;

import net.mcreator.tccar.enchantment.BleedingEnchantment;
import net.mcreator.tccar.TccarMod;

public class TccarModEnchantments {
	public static final DeferredRegister<Enchantment> REGISTRY = DeferredRegister.create(ForgeRegistries.ENCHANTMENTS, TccarMod.MODID);
	public static final RegistryObject<Enchantment> STRONG_ARM = REGISTRY.register("strong_arm", () -> new BleedingEnchantment());
}
