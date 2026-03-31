package lu.apwbd.april26.events;

import lu.apwbd.april26.datatypes.AprilEvent;
import lu.apwbd.april26.manager.RandomizerManager;
import lu.apwbd.april26.utils.Message;
import lu.apwbd.april26.utils.Util;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent;

public class TeleportVertical extends AprilEvent {
    public TeleportVertical() {
        super("teleportVertical");
    }

    @Override
    public boolean trigger() {
        if (Util.getOnlinePlayers().isEmpty()) return false;

        for (Player player : Util.getOnlinePlayers()) {
            boolean bool = RandomizerManager.RANDOM.nextBoolean();
            if (!teleportPlayer(player, bool)) teleportPlayer(player, !bool);
        }

        Bukkit.broadcastMessage(Message.CUSTOM_PREFIX + "Alle Spieler wurden Vertikal teleportiert!");
        return true;
    }

    private boolean teleportPlayer(Player player, boolean bool) {
        Location location = player.getLocation();
        Double newY = bool ? getHighestBlockAt(location) : getLowestBlockAt(location);
        if (newY == null) return false;

        Location newLocation = location.clone();
        newLocation.setX(location.getBlockX() + 0.5);
        newLocation.setY(newY);
        newLocation.setZ(location.getBlockZ() + 0.5);

        if (Util.isSameBlock(location, newLocation)) return false;
        player.teleport(newLocation, PlayerTeleportEvent.TeleportCause.PLUGIN);
        return true;
    }

    private static Double getHighestBlockAt(Location location) {
        Location loc = location.clone();
        World world = loc.getWorld();

        for (int i = world.getMaxHeight(); i >= world.getMinHeight(); i--) {
            loc.setY(i);
            Block block = loc.getBlock();
            Block above = loc.clone().add(0, 1, 0).getBlock();
            Block below = loc.clone().add(0, -1, 0).getBlock();

            if (below.getType().isSolid() && block.isPassable() && above.isPassable()) {
                return (double) i;
            }
        }
        return null;
    }

    private static Double getLowestBlockAt(Location loc) {
        Location location = loc.clone();
        World world = location.getWorld();

        for (int i = world.getMinHeight(); i <= world.getMaxHeight(); i++) {
            location.setY(i);
            Block mainBlock = location.getBlock();
            Block blockAbove = location.clone().add(0, 1, 0).getBlock();
            Block blockBelow = location.clone().add(0, -1, 0).getBlock();

            if (blockBelow.getType().isSolid() && mainBlock.isPassable() && blockAbove.isPassable()) {
                return location.getY();
            }
        }
        return null;
    }
}