package fuzs.easyanvils.common.core.dispenser;

import com.mojang.serialization.MapCodec;
import fuzs.easyanvils.common.EasyAnvils;
import fuzs.easyanvils.common.config.ServerConfig;
import fuzs.easyanvils.common.handler.ItemInteractionHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.dispenser.DropItemDispenseBehavior;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.state.BlockState;

public class RepairAnvilDispenseBehavior implements DispenseBehavior {
    public static final RepairAnvilDispenseBehavior INSTANCE = new RepairAnvilDispenseBehavior();
    public static final MapCodec<RepairAnvilDispenseBehavior> MAP_CODEC = MapCodec.unit(INSTANCE);

    private RepairAnvilDispenseBehavior() {
        // NO-OP
    }

    @Override
    public DispenseBehavior.DispenseResult execute(BlockSource source, ItemStack itemStack) {
        if (!EasyAnvils.CONFIG.get(ServerConfig.class).miscellaneous.anvilRepairing) {
            return DropItemDispenseBehavior.INSTANCE.execute(source, itemStack);
        } else {
            Direction direction = source.state().getValue(DispenserBlock.FACING);
            BlockPos blockPos = source.pos().relative(direction);
            Level levelled = source.level();
            BlockState blockState = levelled.getBlockState(blockPos);
            if (blockState.is(BlockTags.ANVIL)) {
                if (ItemInteractionHandler.tryRepairAnvil(levelled, blockPos, blockState)) {
                    itemStack.shrink(1);
                    return DispenseBehavior.DispenseResult.success(itemStack);
                } else {
                    return DispenseBehavior.DispenseResult.stoppingFailure();
                }
            } else {
                return DropItemDispenseBehavior.INSTANCE.execute(source, itemStack);
            }
        }
    }

    @Override
    public MapCodec<RepairAnvilDispenseBehavior> codec() {
        return MAP_CODEC;
    }
}
