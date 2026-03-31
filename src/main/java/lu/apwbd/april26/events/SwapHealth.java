package lu.apwbd.april26.events;

import lu.apwbd.april26.datatypes.AprilEvent;
import lu.apwbd.april26.utils.Message;
import lu.apwbd.april26.utils.Util;

import org.bukkit.Bukkit;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SwapHealth extends AprilEvent {
    public SwapHealth() {
        super("swapHealth");
    }

    @Override
    public boolean trigger() {
        List<Player> players = Util.getOnlinePlayers();
        if (players.size() < 2) return false;

        List<Double> healthValues = new ArrayList<>(players.stream().map(Player::getHealth).toList());
        Collections.shuffle(healthValues);

        for (int i = 0; i < players.size(); i++) {
            Player target = players.get(i);
            double maxHealth = target.getAttribute(Attribute.GENERIC_MAX_HEALTH).getBaseValue();
            target.setHealth(Math.min(Math.max(1, healthValues.get(i)), maxHealth));
        }

        Bukkit.broadcastMessage(Message.CUSTOM_PREFIX + "Die Herz-Anzahl von Spielern wurde getauscht!");
        return true;
    }
}