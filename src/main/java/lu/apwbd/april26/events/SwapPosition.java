package lu.apwbd.april26.events;

import lu.apwbd.april26.datatypes.AprilEvent;
import lu.apwbd.april26.utils.Message;
import lu.apwbd.april26.utils.Util;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SwapPosition extends AprilEvent {
    public SwapPosition() {
        super("swapPositions");
    }

    @Override
    public boolean trigger() {
        List<Player> players = Util.getOnlinePlayers();
        if (players.size() < 2) return false;

        List<Location> locations = new ArrayList<>(players.stream().map(Player::getLocation).toList());
        Collections.shuffle(locations);

        for (int i = 0; i < players.size(); i++) {
            Player target = players.get(i);

            Location location = locations.get(i);
            while (location.equals(target.getLocation())) {
                Collections.shuffle(locations);
                location = locations.get(0);
            }

            target.teleport(location, PlayerTeleportEvent.TeleportCause.PLUGIN);
        }

        Bukkit.broadcastMessage(Message.CUSTOM_PREFIX + "Die Position von Spielern wurde getaucht!");
        return true;
    }
}
