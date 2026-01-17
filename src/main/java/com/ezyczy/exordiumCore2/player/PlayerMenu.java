package com.ezyczy.exordiumCore2.player;

import com.ezyczy.exordiumCore2.inventories.InventoryButton;
import com.ezyczy.exordiumCore2.inventories.InventoryMenu;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class PlayerMenu extends InventoryMenu {
	private List<SlotButton> customButtons;

	public PlayerMenu(Player owner) {
		super(owner);
		this.customButtons = new ArrayList<>();
	}

	@Override
	protected Inventory createInventory() {
		return Bukkit.createInventory(null, 6 * 9, "Server Menu");
	}

	/**
	 * Add a custom button to the menu
	 * @param slot The inventory slot (0-53)
	 * @param button The InventoryButton to add
	 */
	public void addCustomButton(int slot, InventoryButton button) {
		if (slot < 0 || slot >= 54) {
			throw new IllegalArgumentException("Slot must be between 0 and 53");
		}
		customButtons.add(new SlotButton(slot, button));
	}

	/**
	 * Remove a button at the specified slot
	 * @param slot The slot to remove the button from
	 */
	public void removeCustomButton(int slot) {
		customButtons.removeIf(b -> b.slot == slot);
	}

	public void decorate() {

		// Create filler for borders
		ItemStack filler = new ItemStack(Material.GRAY_STAINED_GLASS_PANE);
		ItemMeta fillerMeta = filler.getItemMeta();
		fillerMeta.setDisplayName("");
		filler.setItemMeta(fillerMeta);

		InventoryButton fillerButton = new InventoryButton(filler) {
			@Override
			public void onClick(InventoryClickEvent event) {
				event.setCancelled(true);
			}
		};

		// Add borders
		int row = 6;
		int col = 9;
		for (int i = 0; i < row; i++) {
			for (int j = 0; j < col; j++) {
				if (i == 0 || j == 0 || i == row - 1 || j == col - 1) {
					this.addButton(9 * i + j, fillerButton);
				}
			}
		}

		// Add all custom buttons
		for (SlotButton slotButton : customButtons) {
			this.addCustomButton(slotButton.slot, slotButton.button);
		}

		super.decorate();
	}

	// Inner class to store button with its slot
	private static class SlotButton {
		int slot;
		InventoryButton button;

		SlotButton(int slot, InventoryButton button) {
			this.slot = slot;
			this.button = button;
		}
	}
}