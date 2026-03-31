package lu.apwbd.april26.listener;

import lu.apwbd.april26.April;
import lu.apwbd.april26.manager.RandomMaterialManager;
import lu.apwbd.april26.manager.RandomEntityManager;
import lu.apwbd.april26.manager.RandomizerManager;
import lu.apwbd.april26.utils.Util;

import org.bukkit.Location;
import org.bukkit.block.*;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Item;
import org.bukkit.entity.Mob;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockDispenseEvent;
import org.bukkit.event.entity.*;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.world.LootGenerateEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;

import java.util.Arrays;

public class RandomizerListener implements Listener {
    private static boolean itemDispensed = false;

    @EventHandler
    public void onCreatureSpawn(CreatureSpawnEvent event) {
        if (!RandomizerManager.active || !(event.getEntity() instanceof Mob) || !April.config.getBoolean("randomEntities.enabled", false)) {
            return;
        }

        CreatureSpawnEvent.SpawnReason spawnReason = event.getSpawnReason();
        if (spawnReason == CreatureSpawnEvent.SpawnReason.CUSTOM || spawnReason == CreatureSpawnEvent.SpawnReason.COMMAND
                || spawnReason == CreatureSpawnEvent.SpawnReason.SPAWNER || spawnReason == CreatureSpawnEvent.SpawnReason.SPAWNER_EGG) {
            return;
        }
        event.setCancelled(true);

        Location location = event.getLocation();
        long entitiesInChunk = Arrays.stream(location.getChunk().getEntities())
                .filter(e -> e.getType().isAlive() && e.getType() != EntityType.PLAYER)
                .count();
        if (entitiesInChunk < April.config.getInt("randomEntities.chunkLimit", 3)) {
            location.getWorld().spawnEntity(location, RandomEntityManager.getRandomEntity(event.getEntityType()));
        }
    }

    @EventHandler
    public void onLootGenerate(LootGenerateEvent event) {
        if (!RandomizerManager.active) return;
        event.getLoot().replaceAll(i -> RandomMaterialManager.getRandomItem(i.getType(), RandomMaterialManager.chestLoot));
    }

    @EventHandler
    public void onEntityDropItem(EntityDropItemEvent event) {
        if (!RandomizerManager.active && !(event.getEntity() instanceof Player)) return;
        Item item = event.getItemDrop();

        item.setItemStack(RandomMaterialManager.getRandomItem(event.getItemDrop().getItemStack().getType(), RandomMaterialManager.entityDrops));
        RandomMaterialManager.addValidItemTag.accept(item);
    }

    @EventHandler
    public void onEntityDeath(EntityDeathEvent event) {
        if (!RandomizerManager.active) return;
        boolean isPlayer = event.getEntity() instanceof Player;
        Location location = event.getEntity().getLocation();

        for (ItemStack i : event.getDrops()) {
            if (isPlayer) {
                RandomMaterialManager.dropValidItem(location, i);
                continue;
            }

            ItemStack randomItem = RandomMaterialManager.getRandomItem(i.getType(), RandomMaterialManager.entityDrops);
            RandomMaterialManager.dropValidItem(location, randomItem);
        }
        event.getDrops().clear();
    }

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        if (!RandomizerManager.active) return;
        Block block = event.getBlock();
        if (!Util.isMinecraftVanilla(block.getType().getKey())) return;

        if (block.getState() instanceof Container container) {
            for (ItemStack item : container.getInventory().getContents()) {
                if (item == null) continue;
                RandomMaterialManager.dropValidItem(block.getLocation(), item);
            }
            container.getInventory().clear();
        }

        event.setDropItems(false);
        if (!block.getType().isItem()) {
            ItemStack randomItem = RandomMaterialManager.getRandomItemFromIndex(RandomMaterialManager.blockDrops, 0);
            RandomMaterialManager.dropValidItem(block.getLocation(), randomItem);
            return;
        }

        Location location = block.getLocation();
        location.getWorld().dropItemNaturally(location, new ItemStack(block.getType()));
    }

    @EventHandler
    public void onItemSpawn(ItemSpawnEvent event) {
        if (!RandomizerManager.active) return;
        Item item = event.getEntity();

        if (!Util.isMinecraftVanilla(item.getType().getKey())) return;
        if (item.getPersistentDataContainer().has(RandomMaterialManager.VALID_ITEM_KEY, PersistentDataType.BYTE)) return;
        if (itemDispensed) {
            itemDispensed = false;
            return;
        }

        item.setItemStack(RandomMaterialManager.getRandomItem(item.getItemStack().getType(), RandomMaterialManager.blockDrops));
        RandomMaterialManager.addValidItemTag.accept(item);
    }

    @EventHandler
    public void onBlockDispense(BlockDispenseEvent event) {
        if (RandomizerManager.active) {
            itemDispensed = true;
        }
    }

    @EventHandler
    public void onPlayerDropItem(PlayerDropItemEvent event) {
        RandomMaterialManager.addValidItemTag.accept(event.getItemDrop());
    }
}