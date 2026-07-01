package com.xen.joinmessages.listener;

import com.xen.joinmessages.manager.MessageManager;
import com.xen.joinmessages.manager.StatsManager;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class PlayerConnectionListener implements Listener {

    private final JavaPlugin plugin;
    private final MessageManager messageManager;
    private final StatsManager statsManager;

    public PlayerConnectionListener(JavaPlugin plugin, MessageManager messageManager, StatsManager statsManager) {
        this.plugin = plugin;
        this.messageManager = messageManager;
        this.statsManager = statsManager;
    }

    @EventHandler(priority = EventPriority.NORMAL)
    public void onJoin(PlayerJoinEvent event) {

        statsManager.incrementJoinCount(event.getPlayer());
        event.setJoinMessage(messageManager.buildJoinMessage(event.getPlayer()));
    }

    @EventHandler(priority = EventPriority.NORMAL)
    public void onQuit(PlayerQuitEvent event) {
        event.setQuitMessage(messageManager.buildQuitMessage(event.getPlayer()));
    }
}
