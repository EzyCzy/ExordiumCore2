package com.ezyczy.exordiumCore2;

import com.ezyczy.exordiumCore2.inventories.MenuManager;
import com.ezyczy.exordiumCore2.player.PlayerMenuItemListener;
import org.bukkit.plugin.java.JavaPlugin;

public final class ExordiumCore2 extends JavaPlugin {

	private static ExordiumCore2 pl;
	private static MenuManager menuManager;
	@Override
	public void onEnable() {
		pl = this;
		menuManager = new MenuManager();
		getServer().getPluginManager().registerEvents(new PlayerMenuItemListener(), this);
		// Plugin startup logic

	}

	@Override
	public void onDisable() {
		// Plugin shutdown logic
	}

	public static ExordiumCore2 getPlugin() {
		return pl;
	}

	public static MenuManager getMenuManager() {
		return menuManager;
	}

}
