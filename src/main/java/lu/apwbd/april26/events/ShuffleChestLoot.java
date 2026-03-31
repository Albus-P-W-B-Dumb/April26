package lu.apwbd.april26.events;

import lu.apwbd.april26.datatypes.AprilEvent;
import lu.apwbd.april26.manager.RandomMaterialManager;
import lu.apwbd.april26.utils.Message;

import org.bukkit.Bukkit;

public class ShuffleChestLoot extends AprilEvent {
    public ShuffleChestLoot() {
        super("shuffleChestLoot");
    }

    @Override
    public boolean trigger() {
        RandomMaterialManager.updateMaterialMap(RandomMaterialManager.chestLoot);
        Bukkit.broadcastMessage(Message.CUSTOM_PREFIX + "Random Chest Loot wurde neu gemischt!");
        return true;
    }
}
