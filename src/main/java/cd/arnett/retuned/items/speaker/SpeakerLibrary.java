package cd.arnett.retuned.items.speaker;

import arnett.customItemsAPI.items.Directionality;
import arnett.customItemsAPI.items.ItemLibrary;
import arnett.customItemsAPI.items.modules.placeable.attachable.AttachmentPlacementModule;
import arnett.customItemsAPI.items.modules.placeable.interactor.InteractorPlaceableItemLibrary;
import cd.arnett.caddamands.cattamands.arguments.ArgumentHelper;
import cd.arnett.caddamands.cattamands.arguments.Cattarameter;
import cd.arnett.caddamands.cattamands.cattamand.Cattamand;
import cd.arnett.caddamands.cattamands.cattamand.LiteralCattamand;
import cd.arnett.nettachment.items.interaction.AttachableInteractionPlacementModule;
import cd.arnett.nettachment.network.value.NetworkValue;
import cd.arnett.retuned.Retuned;
import cd.arnett.retuned.items.FrequencyInteractionModule;
import cd.arnett.retuned.items.FrequencyStrategy;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.block.PistonMoveReaction;
import org.bukkit.entity.Interaction;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SpeakerLibrary extends InteractorPlaceableItemLibrary implements AttachmentPlacementModule, FrequencyInteractionModule, AttachableInteractionPlacementModule {

    @Override
    public String name() {
        return "speaker";
    }

    @Override
    public String displayName() {
        return "Speaker";
    }

    @Override
    public NamespacedKey identifier() {
        return new NamespacedKey(Retuned.singleton, "speaker");
    }

    @Override
    public NamespacedKey itemModelKey() {
        return new NamespacedKey("radio", "speaker");
    }

    @Override
    public Material baseMaterial() {
        return Material.IRON_INGOT;
    }

    @Override
    public NamespacedKey displayModelKey() {
        return new NamespacedKey("radio", "speaker_display");
    }

    @Override
    public NamespacedKey wallDisplayModelKey() {
        return new NamespacedKey("radio", "speaker_wall_display");
    }
    @Override
    public PistonMoveReaction pistonPushable() {
        return PistonMoveReaction.BREAK;
    }

    @Override
    public Directionality directionality() {
        return Directionality.WallUD;
    }

    @Override
    public Material placementMaterial() {
        return Material.ANVIL;
    }

    @Override
    public Sound breakSound() {
        return Sound.BLOCK_AMETHYST_BLOCK_BREAK;
    }

    @Override
    public Sound placementSound() {
        return Sound.BLOCK_AMETHYST_BLOCK_PLACE;
    }

    @Override
    public float hitboxHeight() {
        return 1;
    }

    @Override
    public List<ItemStack> basicDroppedItems(Interaction interaction) {
        return List.of();
    }

    @Override
    public float hitboxWidth() {
        return 1;
    }

    @Override
    public FrequencyStrategy frequencyStrategy() {
        return FrequencyStrategy.Released;
    }

    @Override
    public Cattamand giveItemCommand() {
        return new LiteralCattamand(
                name(),
                "op",
                List.of(
                        new Cattarameter(
                                "frequency",
                                StringArgumentType.string(),
                                (ctx) -> List.of(
                                        "\"Test Frequency\""
                                ),
                                (ctx) -> {
                                    String fq = ctx.getArgument("frequency", String.class);

                                    //get the player(s) to give to
                                    ArgumentHelper.getPlayersFromArgs("receiver", ctx).forEach(player -> {
                                        player.give(getFrequencyTaggedItem(fq));
                                    });

                                    //successful execution
                                    return Command.SINGLE_SUCCESS;
                                }
                        ),
                        new Cattarameter(
                                "count",
                                IntegerArgumentType.integer(
                                        0,
                                        baseMaterial().getMaxStackSize()
                                ),
                                null,
                                (ctx) -> {
                                    String fq = ctx.getArgument("frequency", String.class);
                                    int count = ctx.getArgument("count", int.class);

                                    //get the player(s) to give to
                                    ArgumentHelper.getPlayersFromArgs("receiver", ctx).forEach(player -> {
                                        player.give(getFrequencyTaggedItem(fq, count));
                                    });

                                    //successful execution
                                    return Command.SINGLE_SUCCESS;
                                }
                        )
                ),
                context -> {

                    //get the player(s) to give to
                    ArgumentHelper.getPlayersFromArgs("receiver", context).forEach(player -> {
                        player.give(getItem());
                    });

                    //successful execution
                    return Command.SINGLE_SUCCESS;
                }
        ).setAliases(List.of(identifier().toString()));
    }

    @Override
    public HashMap<NamespacedKey, NetworkValue<?>> networkValues() {
        return new HashMap<>();
    }
}
