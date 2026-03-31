package lu.apwbd.april26.events;

import lu.apwbd.april26.datatypes.AprilEvent;
import lu.apwbd.april26.manager.RandomizerManager;
import lu.apwbd.april26.utils.Message;
import lu.apwbd.april26.utils.Util;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class DamagePlayers extends AprilEvent {
    public DamagePlayers() {
        super("damagePlayers");
    }

    @Override
    public boolean trigger() {
        if (Util.getOnlinePlayers().isEmpty()) return false;

        for (Player player : Util.getOnlinePlayers()) {
            double damage = RandomizerManager.RANDOM.nextDouble(1.0, 14.0);
            player.damage(damage);
        }

        Bukkit.broadcastMessage(Message.CUSTOM_PREFIX + "Schaden wurde verteilt!");
        return true;
    }
}
