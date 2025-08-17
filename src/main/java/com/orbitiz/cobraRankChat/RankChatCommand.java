package com.orbitiz.cobraRankChat;

import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.Command;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RankChatCommand extends Command {

    private final CobraRankChat plugin; // main Bungee plugin
    private static final String PERM = "cobrarankchat.use";
    private static final Pattern HEX_PATTERN = Pattern.compile("&#([A-Fa-f0-9]{6})");

    public RankChatCommand(CobraRankChat plugin) {
        super("rc", null, "rankchat");
        this.plugin = plugin;
    }

    @Override
    public void execute(CommandSender sender, String[] args) {
        if (!(sender instanceof ProxiedPlayer player)) {
            sender.sendMessage(new TextComponent(ChatColor.RED + "Only players can use this command."));
            return;
        }

        if (!player.hasPermission(PERM)) {
            player.sendMessage(new TextComponent(colorize("&7[&b&lRC&7] &7You need to have a rank to access this command!")));
            return;
        }

        if (args.length == 0) {
            player.sendMessage(new TextComponent(colorize("&7[&b&lRC&7] &7Usage: /rc <message>")));
            return;
        }

        String message = String.join(" ", args);
        sendRankChatMessage(player, message);
    }

    private void sendRankChatMessage(ProxiedPlayer sender, String message) {
        String fmt = "&7[&b&lRC&7] " + sender.getName() + " &f> " + message;
        String colored = colorize(fmt);

        plugin.getProxy().getPlayers().forEach(p -> {
            if (p.hasPermission(PERM)) {
                p.sendMessage(new TextComponent(colored));
            }
        });
    }

    /** Supports & codes and hex codes written as &#RRGGBB */
    private String colorize(String input) {
        Matcher matcher = HEX_PATTERN.matcher(input);
        StringBuffer sb = new StringBuffer();
        while (matcher.find()) {
            String hex = matcher.group(1);
            String rep = ChatColor.of("#" + hex).toString();
            matcher.appendReplacement(sb, Matcher.quoteReplacement(rep));
        }
        matcher.appendTail(sb);
        return ChatColor.translateAlternateColorCodes('&', sb.toString());
    }
}
