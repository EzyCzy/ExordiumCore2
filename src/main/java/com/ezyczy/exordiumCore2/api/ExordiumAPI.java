package com.ezyczy.exordiumCore2.api;

import com.ezyczy.exordiumCore2.inventories.InventoryButton;
import com.ezyczy.exordiumCore2.player.PlayerMenu;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

public class ExordiumAPI {

	private static ExordiumAPI instance;
	private final Map<Integer, InventoryButton> registeredButtons;

	private ExordiumAPI() {
		this.registeredButtons = new HashMap<>();
	}

	public static synchronized ExordiumAPI getAPI() {
		if (instance == null) {
			instance = new ExordiumAPI();
		}
		return instance;
	}

	/**
	 * Register a button to be added to all player menus
	 * @param slot The inventory slot (0-53)
	 * @param button The InventoryButton to add
	 */
	public void registerPlayerMenuButton(int slot, InventoryButton button) {
		if (slot < 0 || slot >= 54) {
			throw new IllegalArgumentException("Slot must be between 0 and 53");
		}
		registeredButtons.put(slot, button);
	}

	/**
	 * Remove a registered button at the specified slot
	 * @param slot The slot to remove the button from
	 */
	public void unregisterPlayerMenuButton(int slot) {
		registeredButtons.remove(slot);
	}

	/**
	 * Apply all registered buttons to a player menu
	 */
	public void applyPlayerMenuButtons(PlayerMenu menu, Player player) {
		for (Map.Entry<Integer, InventoryButton> entry : registeredButtons.entrySet()) {
			menu.addCustomButton(entry.getKey(), entry.getValue());
		}
	}
}
