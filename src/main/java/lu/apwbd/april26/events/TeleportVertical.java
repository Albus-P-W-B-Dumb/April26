package lu.apwbd.april26.events;

import lu.apwbd.april26.datatypes.AprilEvent;
import lu.apwbd.april26.manager.RandomizerManager;
import lu.apwbd.april26.utils.Message;
import lu.apwbd.april26.utils.Util;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.jetbrains.annotations.NotNull;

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

    private static Double getHighestBlockAt(@NotNull Location location) {
        Location loc = location.clone();
        World world = loc.getWorld();
        if (world == null) return null;

        int maxHeight = world.getMaxHeight();
        if (world.getEnvironment() == World.Environment.NETHER) maxHeight = 127;

        for (int i = maxHeight; i >= world.getMinHeight(); i--) {
            Double y = getY(location, i, maxHeight);
            if (y != null) return y;
        }
        return null;
    }

    private static Double getLowestBlockAt(@NotNull Location loc) {
        Location location = loc.clone();
        World world = location.getWorld();
        if (world == null) return null;

        int maxHeight = world.getMaxHeight();
        if (world.getEnvironment() == World.Environment.NETHER) maxHeight = 127;

        for (int i = world.getMinHeight(); i <= maxHeight; i++) {
            Double y = getY(location, i, maxHeight);
            if (y != null) return y;
        }
        return null;
    }

    private static Double getY(@NotNull Location location, int y, int maxHeight) {
        location.setY(y);
        Block block = location.getBlock();
        Block above = location.clone().add(0, 1, 0).getBlock();
        Block below = location.clone().add(0, -1, 0).getBlock();

        if (below.getType() == Material.MAGMA_BLOCK) return null;
        if (below.getType() == Material.CACTUS) return null;
        if (below.getType() == Material.CAMPFIRE) return null;

        if (below.getType().isSolid() && block.isPassable() && above.isPassable()) {
            if (!below.isLiquid() && !block.isLiquid() && !above.isLiquid()) {
                return location.getY();
            }
        }

        return null;
    }
}