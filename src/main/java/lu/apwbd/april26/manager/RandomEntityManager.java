package lu.apwbd.april26.manager;

import lu.apwbd.april26.April;
import lu.apwbd.april26.utils.Util;

import org.bukkit.entity.EntityType;

import java.util.*;

public class RandomEntityManager {
    public static final List<EntityType> VALID_ENTITIES = Arrays.stream(EntityType.values())
            .filter(e -> e.isAlive() && e != EntityType.PLAYER && Util.isMinecraftVanilla(e.getKey()))
            .toList();

    public static Set<EntityType> entityBlacklist = null;
    public static Map<EntityType, EntityType> entitySpawns = new HashMap<>();

    public static EntityType getRandomEntity(EntityType entity) {
        if (entitySpawns.isEmpty()) updateEntityMap();
        return entitySpawns.get(entity);
    }

    public static void updateEntityMap() {
        RandomizerManager.updateMap(entitySpawns, VALID_ENTITIES, entityBlacklist);
    }

    public static void validateMap() {
        if (entitySpawns.values().stream().anyMatch(entityBlacklist::contains)) {
            updateEntityMap();
        }
    }

    public static void updateEntityBlacklist() {
        Set<EntityType> entitySet = new HashSet<>();
        for (String string : April.config.getStringList("randomEntities.blacklist")) {
            EntityType entity = Util.getEntityFromStringKey(string);
            if (entity != null && entity.isAlive() && entity != EntityType.PLAYER) {
                entitySet.add(entity);
            }
        }

        entityBlacklist = entitySet;
    }
}