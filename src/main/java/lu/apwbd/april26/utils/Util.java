package lu.apwbd.april26.utils;

import lu.apwbd.april26.April;

import org.bukkit.*;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;

import java.util.*;
import java.util.logging.Level;
import java.util.stream.Collectors;

public class Util {
    public static List<Player> getOnlinePlayers() {
        return Bukkit.getOnlinePlayers().stream()
                .filter(p -> !p.hasPermission("april26.ignore-events"))
                .collect(Collectors.toList());
    }

    public static boolean isMinecraftVanilla(NamespacedKey key) {
        return key.getNamespace().equals("minecraft");
    }

    public static boolean isSameBlock(Location loc1, Location loc2) {
        if (loc1 == null || loc2 == null) return false;
        return loc1.getWorld().equals(loc2.getWorld())
                && loc1.getBlockX() == loc2.getBlockX()
                && loc1.getBlockY() == loc2.getBlockY()
                && loc1.getBlockZ() == loc2.getBlockZ();
    }

    public static Material getMaterialFromStringKey(String stringKey) {
        if (JavaUtil.isNullOrEmpty(stringKey)) return null;

        Material material = Material.matchMaterial(stringKey);
        if (material != null && isMinecraftVanilla(material.getKey())) {
            return material;
        }
        return null;
    }

    public static EntityType getEntityFromStringKey(String stringKey) {
        if (JavaUtil.isNullOrEmpty(stringKey)) return null;

        NamespacedKey key = NamespacedKey.fromString(stringKey);
        if (key == null) return null;

        EntityType entity = Registry.ENTITY_TYPE.get(key);
        if (entity != null && isMinecraftVanilla(entity.getKey())) {
            return entity;
        }
        return null;
    }

    public static int getValidConfigInt(String path, int minimum, int defaultInt) {
        if (defaultInt < minimum) throw new IllegalArgumentException("Default integer %d has to be bigger or equal to the minimum integer %d.");
        int configInt = April.config.getInt(path, defaultInt);
        if (configInt >= minimum) return configInt;

        logWarning("Invalid config value for '%s': '%d'. Using default: '%d'".formatted(path, configInt, defaultInt));
        return defaultInt;
    }

    public static void logWarning(String message) {
        April.plugin.getLogger().warning(Message.CONSOLE_YELLOW + message + Message.CONSOLE_WHITE);
        Bukkit.broadcast(Message.PREFIX + ChatColor.YELLOW + "WARNING: " + message, "april26.admin");
    }

    public static void logWarning(String message, Exception exception) {
        logWarning(message);
        April.plugin.getLogger().log(Level.WARNING, Message.CONSOLE_YELLOW + "(DEBUG) HANDLED EXCEPTION:" + Message.CONSOLE_WHITE, exception);
    }

    public static boolean hasWrongArgumentCount(CommandSender sender, String[] args, int minimumCount, int maximumCount) {
        if (args.length < minimumCount) {
            sender.sendMessage(Message.NOT_ENOUGH_ARGUMENTS);
            return true;
        }
        if (args.length > maximumCount) {
            sender.sendMessage(Message.TOO_MANY_ARGUMENTS);
            return true;
        }
        return false;
    }

    public static boolean hasWrongArgumentCount(CommandSender sender, String[] args, int expectedCount) {
        return hasWrongArgumentCount(sender, args, expectedCount, expectedCount);
    }
}