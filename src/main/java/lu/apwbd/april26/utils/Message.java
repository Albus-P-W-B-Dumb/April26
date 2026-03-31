package lu.apwbd.april26.utils;

import org.bukkit.ChatColor;

public class Message {
    public static final String PREFIX = ChatColor.DARK_AQUA + "[" + ChatColor.LIGHT_PURPLE + "April26" + ChatColor.DARK_AQUA + "] ";
    public static final String RED_PREFIX = PREFIX + ChatColor.RED;
    public static final String CUSTOM_PREFIX = PREFIX + net.md_5.bungee.api.ChatColor.of("#FF5500");

    public static final String NO_PLAYER = RED_PREFIX + "Dieser Befehl ist nur von Spielern ausführbar.";
    public static final String NOT_ENOUGH_ARGUMENTS = RED_PREFIX + "Nicht genug Argumente.";
    public static final String TOO_MANY_ARGUMENTS = RED_PREFIX + "Zu viele Argumente.";
    public static final String WRONG_ARGUMENTS = RED_PREFIX + "Ungültige Argumente.";

    public static final String CONSOLE_WHITE = "\u001B[0m";
    public static final String CONSOLE_YELLOW = "\u001B[33m";
}