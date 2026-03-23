
package net.mcreator.tccar.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class SjItem extends Item {
	public SjItem() {
		super(new Item.Properties().tab(null).stacksTo(64).fireResistant().rarity(Rarity.EPIC));
	}
}
