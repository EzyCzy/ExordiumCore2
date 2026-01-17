package com.ezyczy.exordiumCore2.player;

import com.ezyczy.exordiumCore2.ExordiumCore2;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;
import java.util.UUID;

public class PlayerMenuModel {
	private final static ExordiumCore2 plugin = ExordiumCore2.getPlugin();
	public ItemStack getItemStack() {
		ItemStack item = new ItemStack(Material.NETHER_STAR);
		ItemMeta itemMeta = item.getItemMeta();
		itemMeta.setDisplayName("&d&lMenu");
		itemMeta.setLore(List.of("&7All you need in the server"));
		itemMeta.getPersistentDataContainer().set(new NamespacedKey(plugin, "persistenceStar"), PersistentDataType.STRING, UUID.randomUUID().toString());
		item.setItemMeta(itemMeta);
		return item;
	}
}
