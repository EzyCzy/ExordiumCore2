package com.ezyczy.exordiumCore2.inventories;

import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;

public class MenuManager {
	private final HashMap<Inventory, InventoryHandler> activeInventories = new HashMap<>();
	private final HashMap<Player, HashMap<Integer, ItemStack>> savedInventories = new HashMap<>();

	public void openMenu(InventoryMenu menu, Player player) {
		this.registerHandledInventory(menu.getInventory(), menu);
		player.openInventory(menu.getInventory());
	}

	public void registerHandledInventory(Inventory inventory, InventoryHandler handler) {
		this.activeInventories.put(inventory, handler);
	}

	public void unregisterHandledInventory(Inventory inventory) {
		this.activeInventories.remove(inventory);
	}

	public void saveInventory(Player player, Inventory inventory) {
		HashMap<Integer, ItemStack> stack = new HashMap<>();
		for (int i = 0; i < 9 * 4; i++) {
			if (inventory.getItem(i) != null) {
				ItemStack theItem = inventory.getItem(i);
				ItemStack newItem = new ItemStack(theItem.getType());
				newItem.add(theItem.getAmount()-1);
				newItem.setItemMeta(theItem.getItemMeta());
				stack.put(i, newItem);
			}
		}
		this.savedInventories.put(player, stack);
	}

	public void removeInventory(Player player) {
		this.savedInventories.remove(player);
	}

	public HashMap<Integer, ItemStack> findInventory(Player player) {
		return this.savedInventories.get(player);
	}

	public void handleClick(InventoryClickEvent event) {
		InventoryHandler handler = this.activeInventories.get(event.getInventory());
		if (handler != null) {
			handler.onClick(event);
		}
	}

	public void handleOpen (InventoryOpenEvent event) {
		InventoryHandler handler = this.activeInventories.get(event.getInventory());
		if (handler != null) {
			handler.onOpen(event);
		}
	}

	public void handleClose(InventoryCloseEvent event) {
		Inventory inventory = event.getInventory();
		InventoryHandler handler = this.activeInventories.get(inventory);
		if (handler != null) {
			handler.onClose(event);
			this.unregisterHandledInventory(inventory);
		}
	}

	public void handleDrag(InventoryDragEvent event) {
		InventoryHandler handler = this.activeInventories.get(event.getInventory());
		if (handler != null) {
			handler.onDrag(event);
		}
	}
}
