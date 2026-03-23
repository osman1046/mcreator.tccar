
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.tccar.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;

import net.mcreator.tccar.block.VoidsandBlock;
import net.mcreator.tccar.block.TheVoidPortalBlock;
import net.mcreator.tccar.TccarMod;

public class TccarModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, TccarMod.MODID);
	public static final RegistryObject<Block> VOIDSAND = REGISTRY.register("voidsand", () -> new VoidsandBlock());
	public static final RegistryObject<Block> THE_VOID_PORTAL = REGISTRY.register("the_void_portal", () -> new TheVoidPortalBlock());
}
