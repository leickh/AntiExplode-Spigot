package com.ickhorn.antiexplode;

import org.bukkit.plugin.java.JavaPlugin;

public class Plugin extends JavaPlugin {

    private ExplosionListener explosionListener;

    public void onEnable() {
        this.explosionListener = new ExplosionListener();
        this.getServer().getPluginManager().registerEvents(
            this.explosionListener,
            this
        );
    }
}
