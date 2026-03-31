package lu.apwbd.april26.events;

import lu.apwbd.april26.datatypes.AprilEvent;
import lu.apwbd.april26.manager.RandomMaterialManager;
import lu.apwbd.april26.utils.Message;

import org.bukkit.Bukkit;

public class ShuffleEntityDrops extends AprilEvent {
    public ShuffleEntityDrops() {
        super("shuffleEntityDrops");
    }

    @Override
    public boolean trigger() {
        RandomMaterialManager.updateMaterialMap(RandomMaterialManager.entityDrops);
        Bukkit.broadcastMessage(Message.CUSTOM_PREFIX + "Random Entity Drops wurden neu gemischt!");
        return true;
    }
}
