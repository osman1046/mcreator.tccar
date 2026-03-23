
package net.mcreator.tccar.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

import net.mcreator.tccar.init.TccarModTabs;

public class IronStickItem extends Item {
	public IronStickItem() {
		super(new Item.Properties().tab(TccarModTabs.TAB_GODSTRADE).stacksTo(64).rarity(Rarity.COMMON));
	}
}
