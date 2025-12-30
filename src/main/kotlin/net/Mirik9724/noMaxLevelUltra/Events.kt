package net.Mirik9724.noMaxLevelUltra

import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.inventory.PrepareAnvilEvent
import org.bukkit.inventory.AnvilInventory
import org.bukkit.inventory.ItemStack


class Events: Listener {
    @EventHandler
    fun onPrepareAnvilEvent(event: PrepareAnvilEvent){
        val inv: AnvilInventory = event.getInventory()
        val result: ItemStack? = event.getResult()

        if (result == null) return


        // 🔥 Убираем "Too Expensive"
        inv.setRepairCost(1)


        // 🔥 Убираем хардкап (Paper / Spigot)
        try {
            inv.setMaximumRepairCost(Int.Companion.MAX_VALUE)
        } catch (ignored: NoSuchMethodError) {
            // на старых версиях Spigot метода может не быть
        }

        event.setResult(result)
    }
}