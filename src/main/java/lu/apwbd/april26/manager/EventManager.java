package lu.apwbd.april26.manager;

import lu.apwbd.april26.datatypes.AprilEvent;
import lu.apwbd.april26.events.*;
import lu.apwbd.april26.utils.Message;

import org.bukkit.Bukkit;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EventManager {
    public static List<AprilEvent> enabledEvents = null;
    public static List<String> enabledEventNames = null;
    public static final List<AprilEvent> EVENTS = List.of(
            new ClearInventorySlot(),
            new DamagePlayers(),
            new LightningStrike(),
            new ShuffleBlockDrops(),
            new ShuffleChestLoot(),
            new ShuffleEntityDrops(),
            new ShuffleEntitySpawning(),
            new ShuffleInventory(),
            new SpawnEffect(),
            new SpawnEntity(),
            new SwapHealth(),
            new SwapPosition(),
            new TeleportVertical());

    public static void updateEnabledEvents() {
        enabledEvents = EventManager.EVENTS.stream()
                .filter(AprilEvent::isEnabled)
                .toList();
        enabledEventNames = enabledEvents.stream()
                .map(AprilEvent::getName)
                .toList();
    }

    public static void activateRandomEvent() {
        List<AprilEvent> enabled = new ArrayList<>(enabledEvents);
        if (hasNoValidEvent(enabled)) return;
        Collections.shuffle(enabled);

        AprilEvent event = enabled.get(0);
        while (!event.trigger()) {
            enabled.remove(0);
            if (hasNoValidEvent(enabled)) return;
            event = enabled.get(0);
        }
    }

    private static boolean hasNoValidEvent(List<AprilEvent> enabledEvents) {
        if (enabledEvents.isEmpty()) {
            Bukkit.broadcast(Message.RED_PREFIX + "Es wurde kein verfügbares Event gefunden.", "april26.admin");
            return true;
        }
        return false;
    }
}