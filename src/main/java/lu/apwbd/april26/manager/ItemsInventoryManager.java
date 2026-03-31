package lu.apwbd.april26.manager;

import lu.apwbd.april26.April;
import lu.apwbd.april26.datatypes.AprilInventory;
import lu.apwbd.april26.utils.Paginator;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.Arrays;
import java.util.List;

public class ItemsInventoryManager {
    public static final NamespacedKey MATERIAL_KEY = new NamespacedKey(April.plugin, "MaterialItem");
    public static final NamespacedKey NAVIGATOR_KEY = new NamespacedKey(April.plugin, "NavigatorItem");
    private static final Paginator<Material> PAGINATOR = new Paginator<>(RandomMaterialManager.VALID_MATERIAL, 9*5);

    public static Inventory getInventory() {
        Inventory inventory = Bukkit.createInventory(new AprilInventory(), 9 * 6, "Items verwalten");
        inventory.setContents(getContent(1));
        return inventory;
    }

    public static ItemStack[] getContent(int page) {
        ItemStack[] contents = new ItemStack[9*6];

        ItemStack blackGlassPane = new ItemStack(Material.BLACK_STAINED_GLASS_PANE);
        Arrays.fill(contents, blackGlassPane);

        List<Material> itemsPage = PAGINATOR.getPage(page-1);
        for (int i = 0; i < itemsPage.size(); i++) {
            Material material = itemsPage.get(i);
            ChatColor color = RandomMaterialManager.materialBlacklist.contains(material) ? ChatColor.RED : ChatColor.GREEN;

            ItemStack item = new ItemStack(material);
            ItemMeta meta = item.getItemMeta();
            meta.setDisplayName(color + material.name());
            meta.getPersistentDataContainer().set(MATERIAL_KEY, PersistentDataType.INTEGER, page);
            item.setItemMeta(meta);

            contents[i] = item;
        }

        if (page != 1) contents[45] = getNavigatorArrow("Vorherige Seite", page-1);
        if (page < PAGINATOR.getMaxPages()) contents[53] = getNavigatorArrow("Nächste Seite", page+1);

        return contents;
    }

    private static ItemStack getNavigatorArrow(String name, int nextPage) {
        ItemStack item = new ItemStack(Material.ARROW);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(name);
        meta.getPersistentDataContainer().set(NAVIGATOR_KEY, PersistentDataType.INTEGER, nextPage);

        item.setItemMeta(meta);
        return item;
    }
}