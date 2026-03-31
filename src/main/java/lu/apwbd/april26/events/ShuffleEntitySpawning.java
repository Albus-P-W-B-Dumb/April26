package lu.apwbd.april26.events;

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
        RandomEntityManager.updateEntityMap();
        Bukkit.broadcastMessage(Message.CUSTOM_PREFIX + "Random Entity Spawning wurde neu gemischt!");
        return true;
    }
}
