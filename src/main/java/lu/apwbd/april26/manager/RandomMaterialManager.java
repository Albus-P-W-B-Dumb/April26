package lu.apwbd.april26.manager;

import lu.apwbd.april26.April;
import lu.apwbd.april26.utils.Util;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Item;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.util.Consumer;

import java.util.*;

public class RandomMaterialManager {
    public static final NamespacedKey VALID_ITEM_KEY = new NamespacedKey(April.plugin, "ValidItem");
    public static final List<Material> VALID_MATERIAL = Arrays.stream(Material.values())
            .filter(m -> m.isItem() && !m.isAir() && Util.isMinecraftVanilla(m.getKey()))
            .toList();

    public static Set<Material> materialBlacklist = null;
    public static Map<Material, Material> blockDrops = new HashMap<>(); //Original, Edited
    public static Map<Material, Material> entityDrops = new HashMap<>(); //Original, Edited
    public static Map<Material, Material> chestLoot = new HashMap<>(); //Original, Edited

    public static ItemStack getRandomItem(Material material, Map<Material, Material> map) {
        if (map.isEmpty()) updateMaterialMap(map);
        return new ItemStack(map.get(material));
    }

    public static ItemStack getRandomItemFromIndex(Map<Material, Material> map, int index) {
        return new ItemStack(map.values().toArray(new Material[0])[index]);
    }

    public static void updateMaterialMap(Map<Material, Material> map) {
        RandomizerManager.updateMap(map, VALID_MATERIAL, materialBlacklist);
    }

    public static void validateMaterialMaps() {
        for (var map : List.of(blockDrops, entityDrops, chestLoot)) {
            if (map.values().stream().anyMatch(materialBlacklist::contains)) {
                updateMaterialMap(map);
            }
        }
    }

    public static void updateMaterialBlacklist() {
        Set<Material> materialSet = new HashSet<>();
        for (String string : April.config.getStringList("itemBlacklist")) {
            Material material = Util.getMaterialFromStringKey(string);
            if (material != null) materialSet.add(material);
        }

        materialBlacklist = materialSet;
    }

    public static void dropValidItem(Location location, ItemStack item) {
        location.getWorld().dropItemNaturally(location, item, addValidItemTag);
    }

    public static final Consumer<Item> addValidItemTag = item ->
            item.getPersistentDataContainer().set(VALID_ITEM_KEY, PersistentDataType.BYTE, (byte) 1);
}