package com.orbitiz.cobraRankChat;

import net.md_5.bungee.api.plugin.Plugin;

public class CobraRankChat extends Plugin {

    @Override
    public void onEnable() {
        // Register /rc and /rankchat
        getProxy().getPluginManager().registerCommand(this, new RankChatCommand(this));
        getLogger().info("CobraRankChat (Bungee) enabled.");
    }

    @Override
    public void onDisable() {
        getLogger().info("CobraRankChat (Bungee) disabled.");
    }
}
