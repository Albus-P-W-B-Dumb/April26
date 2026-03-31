package lu.apwbd.april26.manager;

import java.util.*;

public class RandomizerManager {
    public static final Random RANDOM = new Random();
    public static boolean active = false;

    public static <T> void updateMap(Map<T, T> map, List<T> validList, Set<T> blacklist) {
        List<T> list = validList.stream().filter(m -> !blacklist.contains(m)).toList();
        List<T> shuffledList = new ArrayList<>(list);
        Collections.shuffle(shuffledList);

        map.clear();
        for (int i = 0; i < list.size(); i++) map.put(list.get(i), shuffledList.get(i));
        for (T value : blacklist) {
            Collections.shuffle(shuffledList);
            map.put(value, shuffledList.get(0));
        }
    }

    public static void resetRandomizer() {
        for (var map : List.of(RandomMaterialManager.blockDrops, RandomMaterialManager.entityDrops, RandomMaterialManager.chestLoot, RandomEntityManager.entitySpawns)) {
            map.clear();
        }
    }
}