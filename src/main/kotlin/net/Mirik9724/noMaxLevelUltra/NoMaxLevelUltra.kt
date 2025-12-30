package net.Mirik9724.noMaxLevelUltra

import org.bukkit.Bukkit
import org.bukkit.plugin.java.JavaPlugin

class NoMaxLevelUltra : JavaPlugin() {

    override fun onEnable() {
        Bukkit.getPluginManager().registerEvents(Events(), this)
        logger.info("Plugin ON")
    }

    override fun onDisable() {
        logger.info("Plugin OFF")
    }
}
