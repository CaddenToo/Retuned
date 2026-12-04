package cd.arnett.retuned.items.box;

import arnett.customItemsAPI.items.Directionality;
import arnett.customItemsAPI.items.ItemLibrary;
import arnett.customItemsAPI.items.modules.placeable.attachable.AttachmentPlacementModule;
import arnett.customItemsAPI.items.modules.placeable.blockState.BlockStatePlaceableItemLibrary;
import cd.arnett.retuned.Retuned;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.block.PistonMoveReaction;
import org.bukkit.block.data.BlockData;
import org.bukkit.inventory.ItemStack;

import java.util.List;

public class FrequencyBoxLibrary extends BlockStatePlaceableItemLibrary implements AttachmentPlacementModule {

    @Override
    public String name() {
        return "frequency_box";
    }

    @Override
    public String displayName() {
        return "Frequency Box";
    }

    @Override
    public NamespacedKey identifier() {
        return new NamespacedKey(Retuned.singleton, "frequency_box");
    }

    @Override
    public NamespacedKey itemModelKey() {
        return new NamespacedKey("radio", "frequency_box");
    }

    @Override
    public Material baseMaterial() {
        return Material.IRON_INGOT;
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
    public List<ItemStack> basicDroppedItems(Block fromBlock) {
        return List.of();
    }

    @Override
    public BlockData overridedBlockData() {
        return Bukkit.createBlockData(Material.DIAMOND_BLOCK);
    }
}
