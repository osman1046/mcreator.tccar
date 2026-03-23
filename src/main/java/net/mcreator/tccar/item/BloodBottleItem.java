
package net.mcreator.tccar.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

import net.mcreator.tccar.init.TccarModTabs;

public class BloodBottleItem extends Item {
	public BloodBottleItem() {
		super(new Item.Properties().tab(TccarModTabs.TAB_GODSTRADE).stacksTo(8).rarity(Rarity.RARE));
	}
}
