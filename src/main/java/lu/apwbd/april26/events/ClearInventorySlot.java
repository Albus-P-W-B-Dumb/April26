package lu.apwbd.april26.events;

import lu.apwbd.april26.datatypes.AprilEvent;
import lu.apwbd.april26.utils.Message;
import lu.apwbd.april26.utils.Util;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ClearInventorySlot extends AprilEvent {
    public ClearInventorySlot() {
        super("clearInventorySlot");
    }

    @Override
    public boolean trigger() {
        if (Util.getOnlinePlayers().isEmpty()) return false;
        int processedPlayer = 0;

        for (Player player : Util.getOnlinePlayers()) {
            Inventory inventory = player.getInventory();

            List<Integer> validSlots = IntStream.range(0, inventory.getSize())
                    .filter(i -> inventory.getItem(i) != null)
                    .boxed().collect(Collectors.toCollection(ArrayList::new));
            Collections.shuffle(validSlots);

            if (validSlots.isEmpty()) continue;
            inventory.setItem(validSlots.get(0), new ItemStack(Material.AIR));
            processedPlayer++;
        }

        if (processedPlayer == 0) return false;
        Bukkit.broadcastMessage(Message.CUSTOM_PREFIX + "Ein Slot wurde aus dem Inventar geleert!");
        return true;
    }
}