package com.ezyczy.exordiumCore2.inventories;

import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.inventory.Inventory;

import java.util.HashMap;

public abstract class InventoryMenu implements InventoryHandler {

		private final Player owner;
		private final Inventory inventory;
		private final HashMap<Integer, InventoryButton> buttonMap = new HashMap<>();
		private boolean allowDrag = false;
		private boolean allowClick = false;

		public InventoryMenu (Player owner) {
			this.inventory = createInventory();
			this.owner = owner;
		}

		public Player getPlayer() {
			return this.owner;
		}

		public Inventory getInventory() {
			return this.inventory;
		}

		public void setAllowDrag(boolean allow) {
			this.allowDrag = allow;
		}

		public void setAllowClick(boolean allow) {
			this.allowClick = allow;
		}

		public void addButton(int slot, InventoryButton button) {
			this.buttonMap.put(slot, button);
		}

		public boolean hasButton(int slot) {
			return this.buttonMap.containsKey(slot);
		}

		public void decorate() {
			this.buttonMap.forEach((slot, button) -> this.inventory.setItem(slot, button.getIcon()));
		}

		@Override
		public void onClick(InventoryClickEvent event) {
			event.setCancelled(!allowClick);
			int slot = event.getRawSlot();
			InventoryButton button = this.buttonMap.get(slot);
			if (button != null) {
				button.onClick(event);
			}
		}

		@Override
		public void onOpen(InventoryOpenEvent event) {
			this.decorate();
		}

		@Override
		public void onClose(InventoryCloseEvent event) {
		}

		@Override
		public void onDrag(InventoryDragEvent event) {
			event.setCancelled(!allowDrag);
		}

		protected abstract Inventory createInventory();

}
