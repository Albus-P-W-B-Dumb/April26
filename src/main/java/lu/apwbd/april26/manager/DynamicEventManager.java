package lu.apwbd.april26.manager;

import lu.apwbd.april26.April;
import lu.apwbd.april26.utils.JavaUtil;
import lu.apwbd.april26.utils.Util;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;

public class DynamicEventManager {
    public static BossBar bossBar = null;
    public static int[] elapsed = null;

    public static void handleDynamicEvents() {
        if (!April.config.getBoolean("dynamicEvents.enabled", true)) return;
        int interval = Util.getValidConfigInt("dynamicEvents.interval", 1, 10) * 60;

        String title = ChatColor.BOLD + "%s bis zum nächsten Event";
        bossBar = Bukkit.createBossBar(title.formatted(JavaUtil.getSimpleFormattedTime(interval)), BarColor.PINK, BarStyle.SOLID);
        bossBar.setProgress(0.0);
        Bukkit.getOnlinePlayers().forEach(bossBar::addPlayer);
        bossBar.setVisible(true);
        elapsed = new int[]{0};

        Bukkit.getScheduler().runTaskTimer(April.plugin, () -> {
            if (++elapsed[0] >= interval) {
                EventManager.activateRandomEvent();
                elapsed[0] = 0;
            }

            bossBar.setTitle(title.formatted(JavaUtil.getSimpleFormattedTime(interval - elapsed[0])));
            bossBar.setProgress((double) elapsed[0] / interval);
        }, 20, 20);
    }

    public static void deleteTimer() {
        if (DynamicEventManager.bossBar != null) {
            Bukkit.getScheduler().cancelTasks(April.plugin);
            DynamicEventManager.bossBar.removeAll();
            DynamicEventManager.bossBar = null;
            DynamicEventManager.elapsed = null;
        }
    }
}