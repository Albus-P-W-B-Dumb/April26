package lu.apwbd.april26.commands;

import lu.apwbd.april26.April;
import lu.apwbd.april26.datatypes.AprilEvent;
import lu.apwbd.april26.manager.*;
import lu.apwbd.april26.utils.JavaUtil;
import lu.apwbd.april26.utils.Message;
import lu.apwbd.april26.utils.Util;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.*;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.Locale;

public class AprilCommand implements TabExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            sender.sendMessage(Message.NOT_ENOUGH_ARGUMENTS);
            return true;
        }

        if (!args[0].equalsIgnoreCase("trigger") && args.length > 1) {
            sender.sendMessage(Message.TOO_MANY_ARGUMENTS);
            return true;
        }

        switch (args[0].toLowerCase(Locale.ROOT)) {
            case "start" -> start(sender);
            case "next" -> next(sender);
            case "trigger" -> trigger(sender, args);
            case "stop" -> stop(sender);
            case "items" -> items(sender);
            case "reload" -> reload(sender);
            default -> sender.sendMessage(Message.WRONG_ARGUMENTS);
        }
        return true;
    }

    private static void start(CommandSender sender) {
        if (RandomizerManager.active) {
            sender.sendMessage(Message.RED_PREFIX + "Die April Randomizer sind bereits aktiviert.");
            return;
        }

        RandomizerManager.active = true;
        DynamicEventManager.handleDynamicEvents();
        Bukkit.broadcastMessage(Message.PREFIX + ChatColor.WHITE + ChatColor.BOLD + "Die Randomizer wurden " + ChatColor.GREEN + ChatColor.BOLD + "aktiviert" + ChatColor.WHITE + ChatColor.BOLD + "!");
    }

    private static void next(CommandSender sender) {
        if (!RandomizerManager.active) {
            sender.sendMessage(Message.RED_PREFIX + "Die April Randomizer sind nicht aktiviert.");
            return;
        }

        if (DynamicEventManager.elapsed == null) {
            sender.sendMessage(Message.RED_PREFIX + "Dynamische Events sind nicht aktiviert.");
            return;
        }

        Bukkit.broadcastMessage(Message.PREFIX + ChatColor.WHITE + ChatColor.BOLD + "Die Wartezeit wurde " + ChatColor.GOLD + ChatColor.BOLD + "übersprungen" + ChatColor.WHITE + ChatColor.BOLD + "!");
        EventManager.activateRandomEvent();
        DynamicEventManager.elapsed[0] = 0;
    }

    private static void trigger(CommandSender sender, String[] args) {
        if (Util.hasWrongArgumentCount(sender, args, 2)) return;

        if (!RandomizerManager.active) {
            sender.sendMessage(Message.RED_PREFIX + "Die April Randomizer sind nicht aktiviert.");
            return;
        }

        AprilEvent event = EventManager.EVENTS.stream()
                .filter(e -> e.getName().equalsIgnoreCase(args[1]))
                .findFirst().orElse(null);
        if (event == null) {
            sender.sendMessage(Message.RED_PREFIX + "Es wurde kein Event " + ChatColor.DARK_RED + args[1] + ChatColor.RED + " gefunden.");
            return;
        }

        if (!event.isEnabled()) {
            sender.sendMessage(Message.RED_PREFIX + "Das Event " + ChatColor.DARK_RED + event.getName() + ChatColor.RED + " ist nicht freigeben.");
            return;
        }

        if (!event.trigger()) {
            sender.sendMessage(Message.RED_PREFIX + "Das Event konnte nicht ausgeführt werden.");
        }
    }

    private static void stop(CommandSender sender) {
        if (!RandomizerManager.active) {
            sender.sendMessage(Message.RED_PREFIX + "Die April Randomizer sind nicht aktiviert.");
            return;
        }

        RandomizerManager.active = false;
        DynamicEventManager.deleteTimer();
        Bukkit.broadcastMessage(Message.PREFIX + ChatColor.WHITE + ChatColor.BOLD + "Die Randomizer wurden " + ChatColor.RED + ChatColor.BOLD + "deaktiviert" + ChatColor.WHITE + ChatColor.BOLD + "!");
    }

    private static void items(CommandSender sender) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(Message.NO_PLAYER);
            return;
        }

        player.openInventory(ItemsInventoryManager.getInventory());
    }

    private static void reload(CommandSender sender) {
        DynamicEventManager.deleteTimer();
        RandomizerManager.resetRandomizer();

        April.plugin.saveDefaultConfig();
        April.plugin.reloadConfig();
        April.config = April.plugin.getConfig();

        April.updateConfigData();
        if (RandomizerManager.active) DynamicEventManager.handleDynamicEvents();
        sender.sendMessage(Message.PREFIX + ChatColor.GREEN + "Konfiguration neu geladen.");
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String label, String[] args){
        if (args.length == 1) {
            return JavaUtil.filter(args, List.of("start", "next", "trigger", "stop", "items", "reload"));
        }

        if (args.length == 2 && args[0].equalsIgnoreCase("trigger")) {
            return JavaUtil.filter(args, EventManager.enabledEvents.stream().map(AprilEvent::getName).toList());
        }

        return List.of();
    }
}