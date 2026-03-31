package lu.apwbd.april26.events;

import lu.apwbd.april26.datatypes.AprilEvent;
import lu.apwbd.april26.manager.RandomizerManager;
import lu.apwbd.april26.utils.Message;
import lu.apwbd.april26.utils.Util;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public class LightningStrike extends AprilEvent {
    public LightningStrike() {
        super("lightningStrike");
    }

    @Override
    public boolean trigger() {
        if (Util.getOnlinePlayers().isEmpty()) return false;

        for (Player player : Util.getOnlinePlayers()) {
            int xChange = RandomizerManager.RANDOM.nextInt(-1, 2);
            int zChange = RandomizerManager.RANDOM.nextInt(-1, 2);
            Location location = player.getLocation().clone().add(xChange, 0, zChange);
            location.getWorld().strikeLightning(location);
        }

        Bukkit.broadcastMessage(Message.CUSTOM_PREFIX + "Blitze sind eingeschlagen!");
        return true;
    }
}