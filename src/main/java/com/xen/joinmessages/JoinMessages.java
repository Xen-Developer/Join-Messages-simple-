package com.xen.joinmessages;

import com.xen.joinmessages.expansion.JoinMessagesExpansion;
import com.xen.joinmessages.listener.PlayerConnectionListener;
import com.xen.joinmessages.manager.MessageManager;
import com.xen.joinmessages.manager.StatsManager;
import org.bukkit.plugin.java.JavaPlugin;

/*
Made By Xen_
 */
public final class JoinMessages extends JavaPlugin {

    private MessageManager messageManager;
    private StatsManager statsManager;
    private boolean placeholderApiHooked = false;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        this.statsManager = new StatsManager(this);
        this.messageManager = new MessageManager(this, statsManager);

        getServer().getPluginManager().registerEvents(
                new PlayerConnectionListener(this, messageManager, statsManager), this
        );

        if (getServer().getPluginManager().getPlugin("PlaceholderAPI") != null) {
            new JoinMessagesExpansion(this, statsManager).register();
            this.placeholderApiHooked = true;
            getLogger().info("Hooked into PlaceholderAPI.");
        } else {
            getLogger().warning("PlaceholderAPI not found - placeholders will not be available.");
        }

        getLogger().info("JoinMessages enabled.");
    }

    @Override
    public void onDisable() {
        if (statsManager != null) {
            statsManager.saveAll();
        }
        getLogger().info("JoinMessages disabled.");
    }

    public MessageManager getMessageManager() {
        return messageManager;
    }

    public StatsManager getStatsManager() {
        return statsManager;
    }

    public boolean isPlaceholderApiHooked() {
        return placeholderApiHooked;
    }
}
