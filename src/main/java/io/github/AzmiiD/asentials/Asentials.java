package io.github.AzmiiD.asentials;

import org.bukkit.plugin.java.JavaPlugin;

public final class Asentials extends JavaPlugin {

    @Override
    public void onEnable() {
        getCommand("feed").setExecutor(new FeedCMD());
        getCommand("heal").setExecutor(new HealCMD());
        getLogger().info("Assentials Plugin Enabled");

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
