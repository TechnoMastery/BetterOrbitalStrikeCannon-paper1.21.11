package net.minheur.betterosc;

import org.bukkit.plugin.java.JavaPlugin;

public final class Betterosc extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();

        getServer().getPluginManager().registerEvents(new ExecutorHandler(this), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
