
package net.mcreator.tccar.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

import net.mcreator.tccar.init.TccarModTabs;

public class KutsalTasItem extends Item {
	public KutsalTasItem() {
		super(new Item.Properties().tab(TccarModTabs.TAB_GODSTRADE).stacksTo(1).fireResistant().rarity(Rarity.UNCOMMON));
	}
}
