package lu.apwbd.april26.events;

import lu.apwbd.april26.datatypes.AprilEvent;
import lu.apwbd.april26.manager.RandomEntityManager;
import lu.apwbd.april26.utils.Message;
import lu.apwbd.april26.utils.Util;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SpawnEntity extends AprilEvent {
    public SpawnEntity() {
        super("spawnEntity");
    }

    @Override
    public boolean trigger() {
        if (Util.getOnlinePlayers().isEmpty()) return false;
        if (RandomEntityManager.entitySpawns.isEmpty()) RandomEntityManager.updateEntityMap();
        List<EntityType> entities = new ArrayList<>(RandomEntityManager.entitySpawns.values().stream().toList());

        for (Player player : Util.getOnlinePlayers()) {
            Collections.shuffle(entities);
            EntityType entity = entities.get(0);

            Location location = player.getLocation();
            location.getWorld().spawnEntity(location, entity);
        }

        Bukkit.broadcastMessage(Message.CUSTOM_PREFIX + "Entities wurden gespawnt!");
        return true;
    }
}
