package com.xen.joinmessages.manager;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public class MessageManager {

    private final JavaPlugin plugin;
    private final StatsManager statsManager;

    public MessageManager(JavaPlugin plugin, StatsManager statsManager) {
        this.plugin = plugin;
        this.statsManager = statsManager;
    }

    public String buildJoinMessage(Player player) {
        boolean firstJoin = statsManager.isFirstJoin(player);
        String path = firstJoin ? "messages.first-join" : "messages.join";
        String raw = plugin.getConfig().getString(path, "&a%player% joined the game.");
        return format(raw, player);
    }

    public String buildQuitMessage(Player player) {
        String raw = plugin.getConfig().getString("messages.quit", "&c%player% left the game.");
        return format(raw, player);
    }

    private String format(String raw, Player player) {
        String replaced = raw
                .replace("%player%", player.getName())
                .replace("%displayname%", player.getDisplayName())
                .replace("%joins%", String.valueOf(statsManager.getJoinCount(player)))
                .replace("%world%", player.getWorld().getName());


        replaced = tryResolvePapiPlaceholders(player, replaced);

        return ChatColor.translateAlternateColorCodes('&', replaced);
    }

    private String tryResolvePapiPlaceholders(Player player, String text) {
        if (plugin.getServer().getPluginManager().getPlugin("PlaceholderAPI") == null) {
            return text;
        }
        try {
            Class<?> papiClass = Class.forName("me.clip.placeholderapi.PlaceholderAPI");
            return (String) papiClass
                    .getMethod("setPlaceholders", org.bukkit.OfflinePlayer.class, String.class)
                    .invoke(null, player, text);
        } catch (Exception ex) {

            return text;
        }
    }
}
