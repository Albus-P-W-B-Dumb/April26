package lu.apwbd.april26.listener;

import lu.apwbd.april26.April;
import lu.apwbd.april26.datatypes.AprilInventory;
import lu.apwbd.april26.manager.DynamicEventManager;
import lu.apwbd.april26.manager.ItemsInventoryManager;
import lu.apwbd.april26.manager.RandomizerManager;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;

public class MiscListener implements Listener {
    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        ItemStack item = event.getCurrentItem();
        if (!(event.getInventory().getHolder() instanceof AprilInventory) || item == null) return;

        event.setCancelled(true);
        PersistentDataContainer pdc = item.getItemMeta().getPersistentDataContainer();

        if (pdc.has(ItemsInventoryManager.MATERIAL_KEY, PersistentDataType.INTEGER)) {
            List<String> blacklist = April.config.getStringList("itemBlacklist");
            String itemKey = item.getType().getKey().toString();

            if (blacklist.contains(itemKey)) blacklist.remove(itemKey);
            else blacklist.add(itemKey);
            April.config.set("itemBlacklist", blacklist);
            April.plugin.saveConfig();

            April.updateConfigData();
            RandomizerManager.resetRandomizer();

            ItemStack[] contents = ItemsInventoryManager.getContent(pdc.get(ItemsInventoryManager.MATERIAL_KEY, PersistentDataType.INTEGER));
            event.getInventory().setContents(contents);
            return;
        }

        if (pdc.has(ItemsInventoryManager.NAVIGATOR_KEY, PersistentDataType.INTEGER)) {
            ItemStack[] contents = ItemsInventoryManager.getContent(pdc.get(ItemsInventoryManager.NAVIGATOR_KEY, PersistentDataType.INTEGER));
            event.getInventory().setContents(contents);
        }
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        if (DynamicEventManager.bossBar != null) {
            DynamicEventManager.bossBar.addPlayer(event.getPlayer());
        }
    }
}