package lu.apwbd.april26.events;

import lu.apwbd.april26.April;
import lu.apwbd.april26.datatypes.AprilEvent;
import lu.apwbd.april26.manager.RandomEntityManager;
import lu.apwbd.april26.utils.Message;

import org.bukkit.Bukkit;

public class ShuffleEntitySpawning extends AprilEvent {
    public ShuffleEntitySpawning() {
        super("shuffleEntitySpawning");
    }

    @Override
    public boolean trigger() {
        if (!April.config.getBoolean("randomEntities.enabled", false)) return false;
        RandomEntityManager.updateEntityMap();
        Bukkit.broadcastMessage(Message.CUSTOM_PREFIX + "Random Entity Spawning wurde neu gemischt!");
        return true;
    }
}
