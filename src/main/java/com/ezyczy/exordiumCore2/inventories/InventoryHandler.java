package com.ezyczy.exordiumCore2.inventories;

import org.bukkit.event.inventory.*;

public interface InventoryHandler {

	void onClick(InventoryClickEvent event);

	void onOpen(InventoryOpenEvent event);

	void onClose(InventoryCloseEvent event);

	void onDrag(InventoryDragEvent event);

}
