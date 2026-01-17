package com.ezyczy.exordiumCore2.player;

import com.destroystokyo.paper.event.player.PlayerPostRespawnEvent;
import com.ezyczy.exordiumCore2.ExordiumCore2;
import com.ezyczy.exordiumCore2.api.ExordiumAPI;
import com.ezyczy.exordiumCore2.inventories.MenuManager;
import org.bukkit.NamespacedKey;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;

public class PlayerMenuItemListener implements Listener {
	private final static ExordiumCore2 plugin = ExordiumCore2.getPlugin();
	private final static MenuManager menuManager = ExordiumCore2.getMenuManager();
	@EventHandler
	public void onFirstJoin(PlayerJoinEvent event) {
		boolean haveStar = false;
		for (ItemStack itemStack : event.getPlayer().getInventory().getContents()) {
			if (itemStack == null) continue;
			if (itemStack.getItemMeta().getPersistentDataContainer().has(new NamespacedKey(plugin, "persistenceStar"), PersistentDataType.STRING)) {
				haveStar = true;
			}
		}
		if (!haveStar) {
			event.getPlayer().getInventory().setItem(8, new PlayerMenuModel().getItemStack());
		}
	}

	@EventHandler
	public void onStarClick(PlayerInteractEvent event) {
		if (event.getAction() != Action.RIGHT_CLICK_AIR && event.getAction() != Action.RIGHT_CLICK_BLOCK) return;
		if (event.getPlayer().getInventory().getItemInMainHand().getPersistentDataContainer().has(new NamespacedKey(plugin, "persistenceStar"), PersistentDataType.STRING)) {
			PlayerMenu playerMenu = new PlayerMenu((event.getPlayer()));
			ExordiumAPI.getAPI().applyPlayerMenuButtons(playerMenu, event.getPlayer());
			menuManager.openMenu(playerMenu, event.getPlayer());
		}
	}

	@EventHandler
	public void onInventoryMove(InventoryClickEvent event) {
		if (event.getCurrentItem() != null && event.getCurrentItem().getItemMeta() != null && event.getCurrentItem().getItemMeta().getPersistentDataContainer().has(new NamespacedKey(plugin, "persistenceStar"), PersistentDataType.STRING)) {
			event.setCancelled(true);
		}
	}

	@EventHandler
	public void onStarDrop(PlayerDropItemEvent event) {
		if (event.getItemDrop().getItemStack().getItemMeta().getPersistentDataContainer().has(new NamespacedKey(plugin, "persistenceStar"), PersistentDataType.STRING)) {
			event.setCancelled(true);
		}
	}

	@EventHandler
	public void onPlayerDeath(PlayerDeathEvent event) {
		for (ItemStack itemStack : event.getDrops()) {
			if (itemStack.getPersistentDataContainer().has(new NamespacedKey(plugin, "persistenceStar"), PersistentDataType.STRING)) {
				event.getDrops().remove(itemStack);
				return;
			}
		}
	}

	@EventHandler
	public void onPlayerSpawn(PlayerPostRespawnEvent event) {
		event.getPlayer().getInventory().setItem(8, new PlayerMenuModel().getItemStack());
	}
}
