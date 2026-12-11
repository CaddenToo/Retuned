package cd.arnett.retuned.frequency;

import cd.arnett.caddamands.cattamands.arguments.ArgumentHelper;
import cd.arnett.caddamands.cattamands.arguments.Cattarameter;
import cd.arnett.caddamands.cattamands.cattamand.Cattamand;
import cd.arnett.retuned.items.ListenerInteractorLibrary;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Team;

import java.util.List;

public class FrequencyDebugCommand extends Cattamand {
    @Override
    public int execute(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        Player player = ArgumentHelper.getPlayerSender(context);

        player.sendMessage(MiniMessage.miniMessage().deserialize(
                "<bold><color:#ff0a4b>Direct Frequencies:"
        ));

        FrequencyManager.directFrequencyListeners.forEach((frequency, list) -> {
            player.sendMessage(MiniMessage.miniMessage().deserialize(
                    "    <color:#38ff7e>Frequency " + frequency + ": <color:#ffe25e>" + list.size()
            ));
        });

        player.sendMessage(MiniMessage.miniMessage().deserialize(
                "<bold><color:#ff0a4b>Release Frequencies:"
        ));

        FrequencyManager.releaseFrequencyListeners.forEach((frequency, list) -> {
            player.sendMessage(MiniMessage.miniMessage().deserialize(
                    "    <color:#38ff7e>Frequency \"" + frequency + "\": <color:#ffe25e>" + list.size()
            ));
        });

        player.sendMessage(MiniMessage.miniMessage().deserialize(
                "<bold><color:#ff0a4b>Listeners Total: <reset><color:#ffe25e>" + FrequencyManager.frequencyListeners.size()
        ));

        FrequencyManager.frequencyListeners.forEach((frequency, list) -> {
            player.sendMessage(MiniMessage.miniMessage().deserialize(
                    "    <color:#38ff7e>Frequency " + frequency + ": <color:#ffe25e>" + list.connections
            ));
        });

        player.sendMessage(MiniMessage.miniMessage().deserialize(
                "<bold><color:#ff0a4b>MICROPHONES: <reset><color:#ffe25e>" + ListenerInteractorLibrary.placedListenerInfo.size()
        ));

        ListenerInteractorLibrary.placedListenerInfo.forEach((frequency, list) -> {
            player.sendMessage(MiniMessage.miniMessage().deserialize(
                    "    <color:#38ff7e>Frequency " + list.frequency + ": <color:#ffe25e>" + list.location.getX() + " " + list.location.getY() + " " + list.location.getZ()
            ));
        });

        return 0;
    }

    @Override
    public List<? extends Cattarameter> getArguments() {
        return List.of(
                new Cattarameter(
                        "team",
                        StringArgumentType.string(),
                        (ctx) -> Bukkit.getScoreboardManager().getMainScoreboard().getTeams().stream().map(Team::getName).toList()
                )
        );
    }

    @Override
    public String getName() {
        return "debug";
    }

    @Override
    public String getPermission() {
        return "";
    }

    @Override
    public List<String> getAliases() {
        return List.of();
    }
}
