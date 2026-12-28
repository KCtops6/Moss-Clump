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
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "mossclump")
public class ModEvents {

    @SubscribeEvent
    public static void onBlockRightClick(PlayerInteractEvent.RightClickBlock event) {
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        BlockState state = level.getBlockState(pos);
        ItemStack stack = event.getItemStack();
        Player player = event.getEntity();
        if (stack.is(Items.SHEARS)) {
            Block targetBlock = getCleanVariant(state.getBlock());
            if (targetBlock != null) {
                if (!level.isClientSide) {
                    BlockState newState = targetBlock.defaultBlockState();
                    if (state.hasProperty(BlockStateProperties.HORIZONTAL_FACING)) {
                        newState = newState.setValue(BlockStateProperties.HORIZONTAL_FACING, state.getValue(BlockStateProperties.HORIZONTAL_FACING));
                    }
                    if (state.hasProperty(BlockStateProperties.HALF)) {
                        newState = newState.setValue(BlockStateProperties.HALF, state.getValue(BlockStateProperties.HALF));
                    }
                    if (state.hasProperty(BlockStateProperties.SLAB_TYPE)) {
                        newState = newState.setValue(BlockStateProperties.SLAB_TYPE, state.getValue(BlockStateProperties.SLAB_TYPE));
                    }
                    if (state.hasProperty(BlockStateProperties.WATERLOGGED)) {
                        newState = newState.setValue(BlockStateProperties.WATERLOGGED, state.getValue(BlockStateProperties.WATERLOGGED));
                    }
                    level.setBlockAndUpdate(pos, newState);
                    int count = level.random.nextInt(4) + 1;
                    Block.popResource(level, pos, new ItemStack(ModItems.MOSS_CLUMP.get(), count));
                    level.playSound(null, pos, SoundEvents.SHEEP_SHEAR, SoundSource.BLOCKS, 1.0F, 1.0F);
                    stack.hurtAndBreak(1, player, (p) -> p.broadcastBreakEvent(event.getHand()));
                }
                event.setCanceled(true);
                event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide));
            }
        }
    }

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