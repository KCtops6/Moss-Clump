
package me.kctops6.mossclump;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MossClump.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ModEvents {
    @SubscribeEvent
    public static void onBlockRightClick(PlayerInteractEvent.RightClickBlock event) {
        if (event.isCanceled()) return;
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        BlockState state = level.getBlockState(pos);
        ItemStack stack = event.getItemStack();
        Player player = event.getEntity();
        if (!stack.is(Items.SHEARS) || player.isSpectator()) return;
        Block targetBlock = getCleanVariant(state.getBlock());
        if (targetBlock == null) return;
        if (level.isClientSide) {
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.SUCCESS);
            return;
        }
        BlockState newState = copySharedProperties(state, targetBlock.defaultBlockState());
        if (!level.setBlock(pos, newState, Block.UPDATE_ALL)) return;
        int count = level.random.nextInt(4) + 1;
        Block.popResource(level, pos, new ItemStack(ModItems.MOSS_CLUMP.get(), count));
        level.playSound(null, pos, SoundEvents.SHEEP_SHEAR, SoundSource.BLOCKS, 1.0F, 1.0F);
        stack.hurtAndBreak(1, player, brokenPlayer -> brokenPlayer.broadcastBreakEvent(event.getHand()));
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.CONSUME);
    }

    /**
     * Copies all properties shared between two block states.
     */
    private static BlockState copySharedProperties(BlockState original, BlockState replacement) {
        BlockState result = replacement;
        for (Property<?> property : original.getProperties()) {
            result = copyProperty(original, result, property);
        }
        return result;
    }

    /**
     * Copies an individual compatible property.
     */
    private static <T extends Comparable<T>> BlockState copyProperty(BlockState original, BlockState replacement, Property<T> property) {
        if (original.hasProperty(property) && replacement.hasProperty(property)) return replacement.setValue(property, original.getValue(property));
        return replacement;
    }

    /**
     * Returns the clean equivalent of a supported mossy block.
     */
    private static Block getCleanVariant(Block block) {
        if (block == Blocks.MOSSY_COBBLESTONE) return Blocks.COBBLESTONE;
        if (block == Blocks.MOSSY_STONE_BRICKS) return Blocks.STONE_BRICKS;
        if (block == Blocks.MOSSY_COBBLESTONE_STAIRS) return Blocks.COBBLESTONE_STAIRS;
        if (block == Blocks.MOSSY_STONE_BRICK_STAIRS) return Blocks.STONE_BRICK_STAIRS;
        if (block == Blocks.MOSSY_COBBLESTONE_SLAB) return Blocks.COBBLESTONE_SLAB;
        if (block == Blocks.MOSSY_STONE_BRICK_SLAB) return Blocks.STONE_BRICK_SLAB;
        if (block == Blocks.MOSSY_COBBLESTONE_WALL) return Blocks.COBBLESTONE_WALL;
        if (block == Blocks.MOSSY_STONE_BRICK_WALL) return Blocks.STONE_BRICK_WALL;
        return null;
    }
}
