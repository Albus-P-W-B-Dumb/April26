package lu.apwbd.april26;

import lu.apwbd.april26.commands.AprilCommand;
import lu.apwbd.april26.listener.MiscListener;
import lu.apwbd.april26.listener.RandomizerListener;
import lu.apwbd.april26.manager.DynamicEventManager;
import lu.apwbd.april26.manager.EventManager;
import lu.apwbd.april26.manager.RandomMaterialManager;
import lu.apwbd.april26.manager.RandomEntityManager;
import lu.apwbd.april26.utils.JsonFunctions;
import lu.apwbd.april26.utils.JsonUtil;
import lu.apwbd.april26.utils.Util;

import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;

public final class April extends JavaPlugin {
    private final File DATA_FILE = new File("plugins/April26/data.json");
    public static FileConfiguration config;
    public static April plugin;

    @Override
    public void onEnable() {
        plugin = this;
        saveDefaultConfig();
        config = getConfig();

        loadData();

        registerCommands();
        registerListener();

        getLogger().info("Plugin started successfully.");
    }

    private void loadData() {
        updateConfigData();

        try {
            JsonUtil ju = new JsonUtil(DATA_FILE).loadFile();

            RandomMaterialManager.blockDrops = ju.loadStringKeyMap("blockDrops", JsonFunctions.deserializeMaterialFromString, JsonFunctions.deserializeMaterial);
            RandomMaterialManager.entityDrops = ju.loadStringKeyMap("entityDrops", JsonFunctions.deserializeMaterialFromString, JsonFunctions.deserializeMaterial);
            RandomMaterialManager.chestLoot = ju.loadStringKeyMap("chestLoot", JsonFunctions.deserializeMaterialFromString, JsonFunctions.deserializeMaterial);
            RandomMaterialManager.validateMaps();

            RandomEntityManager.entitySpawns = ju.loadStringKeyMap("entitySpawns", JsonFunctions.deserializeEntityTypeFromString, JsonFunctions.deserializeEntityType);
            RandomEntityManager.validateMap();

        } catch (IOException e) {
            Util.logWarning("Failed to load '%s'".formatted(DATA_FILE.getName()), e);
        }
    }

    public static void updateConfigData() {
        RandomMaterialManager.updateMaterialBlacklist();
        RandomEntityManager.updateEntityBlacklist();
        EventManager.updateEnabledEvents();
    }

    private void registerCommands() {
        getCommand("april").setExecutor(new AprilCommand());
        getCommand("april").setTabCompleter(new AprilCommand());
    }

    private void registerListener() {
        PluginManager pm = Bukkit.getPluginManager();
        pm.registerEvents(new RandomizerListener(), this);
        pm.registerEvents(new MiscListener(), this);
    }

    @Override
    public void onDisable() {
        saveData();

        DynamicEventManager.deleteTimer();

        getLogger().info("Plugin stopped successfully.");
    }

    private void saveData() {
        try {
            new JsonUtil(DATA_FILE)
                    .saveStringKeyMap("blockDrops", RandomMaterialManager.blockDrops, JsonFunctions.serializeMaterialToString, JsonFunctions.serializeMaterial)
                    .saveStringKeyMap("entityDrops", RandomMaterialManager.entityDrops, JsonFunctions.serializeMaterialToString, JsonFunctions.serializeMaterial)
                    .saveStringKeyMap("chestLoot", RandomMaterialManager.chestLoot, JsonFunctions.serializeMaterialToString, JsonFunctions.serializeMaterial)
                    .saveStringKeyMap("entitySpawns", RandomEntityManager.entitySpawns, JsonFunctions.serializeEntityTypeToString, JsonFunctions.serializeEntityType)
                    .saveFile();
        } catch (IOException e) {
            Util.logWarning("Failed to edit '%s'".formatted(DATA_FILE.getName()), e);
        }
    }
}