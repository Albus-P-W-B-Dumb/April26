package lu.apwbd.april26.events;

import lu.apwbd.april26.datatypes.AprilEvent;
import lu.apwbd.april26.utils.Message;
import lu.apwbd.april26.utils.Util;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ShuffleInventory extends AprilEvent {
    public ShuffleInventory() {
        super("shuffleInventory");
    }

    @Override
    public boolean trigger() {
        if (Util.getOnlinePlayers().isEmpty()) return false;

        for (Player player : Util.getOnlinePlayers()) {
            Inventory inventory = player.getInventory();
            List<ItemStack> contents = new ArrayList<>(Arrays.asList(inventory.getContents()));
            Collections.shuffle(contents);

            inventory.setContents(contents.toArray(new ItemStack[0]));
        }

        Bukkit.broadcastMessage(Message.CUSTOM_PREFIX + "Inventare wurden neu angeordnet!");
        return true;
    }
}