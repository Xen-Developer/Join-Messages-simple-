package com.xen.joinmessages.expansion;

import com.xen.joinmessages.manager.StatsManager;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.OfflinePlayer;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

public class JoinMessagesExpansion extends PlaceholderExpansion {

    private final JavaPlugin plugin;
    private final StatsManager statsManager;

    public JoinMessagesExpansion(JavaPlugin plugin, StatsManager statsManager) {
        this.plugin = plugin;
        this.statsManager = statsManager;
    }

    @Override
    public @NotNull String getIdentifier() {
        return "joinmessages";
    }

    @Override
    public @NotNull String getAuthor() {
        return "xen";
    }

    @Override
    public @NotNull String getVersion() {
        return plugin.getDescription().getVersion();
    }

    @Override
    public boolean persist() {
        return true; 
    }

    @Override
    public String onRequest(OfflinePlayer player, @NotNull String params) {
        if (player == null) {
            return "";
        }

        switch (params.toLowerCase()) {
            case "joins":
                return String.valueOf(statsManager.getJoinCount(player));
            case "firstjoin":
                return String.valueOf(statsManager.isFirstJoin(player));
            default:
                return null; 
        }
    }
}
