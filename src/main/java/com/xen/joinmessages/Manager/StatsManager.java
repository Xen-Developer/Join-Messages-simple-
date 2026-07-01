package com.xen.joinmessages.manager;

import org.bukkit.OfflinePlayer;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;


public class StatsManager {

    private final JavaPlugin plugin;
    private final File statsFile;
    private final FileConfiguration statsConfig;
    private final Map<UUID, Integer> joinCountCache = new HashMap<>();

    public StatsManager(JavaPlugin plugin) {
        this.plugin = plugin;
        this.statsFile = new File(plugin.getDataFolder(), "stats.yml");
        if (!statsFile.exists()) {
            plugin.getDataFolder().mkdirs();
            try {
                statsFile.createNewFile();
            } catch (IOException e) {
                plugin.getLogger().severe("Could not create stats.yml: " + e.getMessage());
            }
        }
        this.statsConfig = YamlConfiguration.loadConfiguration(statsFile);
    }


    public int incrementJoinCount(OfflinePlayer player) {
        UUID uuid = player.getUniqueId();
        int current = getJoinCount(player);
        int updated = current + 1;
        joinCountCache.put(uuid, updated);
        statsConfig.set(uuid.toString() + ".joins", updated);
        statsConfig.set(uuid.toString() + ".lastName", player.getName());
        return updated;
    }

    public int getJoinCount(OfflinePlayer player) {
        UUID uuid = player.getUniqueId();
        if (joinCountCache.containsKey(uuid)) {
            return joinCountCache.get(uuid);
        }
        int fromFile = statsConfig.getInt(uuid.toString() + ".joins", 0);
        joinCountCache.put(uuid, fromFile);
        return fromFile;
    }

    public boolean isFirstJoin(OfflinePlayer player) {
        return getJoinCount(player) <= 1;
    }

    public void saveAll() {
        try {
            statsConfig.save(statsFile);
        } catch (IOException e) {
            plugin.getLogger().severe("Failed to save stats.yml: " + e.getMessage());
        }
    }
}
