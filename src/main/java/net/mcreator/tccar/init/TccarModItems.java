
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.tccar.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.common.ForgeSpawnEggItem;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.BlockItem;

import net.mcreator.tccar.item.VampiricSwordItem;
import net.mcreator.tccar.item.TheVoidItem;
import net.mcreator.tccar.item.SjItem;
import net.mcreator.tccar.item.SariKristalItem;
import net.mcreator.tccar.item.SItem;
import net.mcreator.tccar.item.NetherStarArmorItem;
import net.mcreator.tccar.item.KutsalTasItem;
import net.mcreator.tccar.item.IronStickItem;
import net.mcreator.tccar.item.IconItem;
import net.mcreator.tccar.item.GladiusItem;
import net.mcreator.tccar.item.CrystalSwordItem;
import net.mcreator.tccar.item.ClubItem;
import net.mcreator.tccar.item.BloodBottleItem;
import net.mcreator.tccar.item.BedrockSwordItem;
import net.mcreator.tccar.TccarMod;

public class TccarModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, TccarMod.MODID);
	public static final RegistryObject<Item> SARI_KRISTAL = REGISTRY.register("sari_kristal", () -> new SariKristalItem());
	public static final RegistryObject<Item> IRON_STICK = REGISTRY.register("iron_stick", () -> new IronStickItem());
	public static final RegistryObject<Item> KUTSAL_TAS = REGISTRY.register("kutsal_tas", () -> new KutsalTasItem());
	public static final RegistryObject<Item> BLOOD_BOTTLE = REGISTRY.register("blood_bottle", () -> new BloodBottleItem());
	public static final RegistryObject<Item> GLADIUS = REGISTRY.register("gladius", () -> new GladiusItem());
	public static final RegistryObject<Item> VAMPIRIC_SWORD = REGISTRY.register("vampiric_sword", () -> new VampiricSwordItem());
	public static final RegistryObject<Item> BEDROCK_SWORD = REGISTRY.register("bedrock_sword", () -> new BedrockSwordItem());
	public static final RegistryObject<Item> CLUB = REGISTRY.register("club", () -> new ClubItem());
	public static final RegistryObject<Item> CRYSTAL_SWORD = REGISTRY.register("crystal_sword", () -> new CrystalSwordItem());
	public static final RegistryObject<Item> PLAIN_DWELLER_SPAWN_EGG = REGISTRY.register("plain_dweller_spawn_egg",
			() -> new ForgeSpawnEggItem(TccarModEntities.PLAIN_DWELLER, -8684677, -10936031, new Item.Properties().tab(TccarModTabs.TAB_GODSTRADE)));
	public static final RegistryObject<Item> ICON = REGISTRY.register("icon", () -> new IconItem());
	public static final RegistryObject<Item> VOIDSAND = block(TccarModBlocks.VOIDSAND, TccarModTabs.TAB_GODSTRADE);
	public static final RegistryObject<Item> THE_VOID = REGISTRY.register("the_void", () -> new TheVoidItem());
	public static final RegistryObject<Item> SJ = REGISTRY.register("sj", () -> new SjItem());
	public static final RegistryObject<Item> S = REGISTRY.register("s", () -> new SItem());
	public static final RegistryObject<Item> NETHER_STAR_ARMOR_HELMET = REGISTRY.register("nether_star_armor_helmet", () -> new NetherStarArmorItem.Helmet());
	public static final RegistryObject<Item> NETHER_STAR_ARMOR_CHESTPLATE = REGISTRY.register("nether_star_armor_chestplate", () -> new NetherStarArmorItem.Chestplate());
	public static final RegistryObject<Item> NETHER_STAR_ARMOR_LEGGINGS = REGISTRY.register("nether_star_armor_leggings", () -> new NetherStarArmorItem.Leggings());
	public static final RegistryObject<Item> NETHER_STAR_ARMOR_BOOTS = REGISTRY.register("nether_star_armor_boots", () -> new NetherStarArmorItem.Boots());

	private static RegistryObject<Item> block(RegistryObject<Block> block, CreativeModeTab tab) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), new Item.Properties().tab(tab)));
	}
}
