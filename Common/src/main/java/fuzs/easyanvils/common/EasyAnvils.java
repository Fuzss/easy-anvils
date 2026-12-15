package fuzs.easyanvils.common;

import fuzs.easyanvils.common.config.ClientConfig;
import fuzs.easyanvils.common.config.ServerConfig;
import fuzs.easyanvils.common.handler.BlockConversionHandler;
import fuzs.easyanvils.common.handler.ItemInteractionHandler;
import fuzs.easyanvils.common.core.dispenser.RepairAnvilDispenseBehavior;
import fuzs.easyanvils.common.init.ModRegistry;
import fuzs.easyanvils.common.init.ModTags;
import fuzs.easyanvils.common.network.ClientboundAnvilRepairMessage;
import fuzs.easyanvils.common.network.client.ServerboundRenameItemMessage;
import fuzs.easyanvils.common.world.level.block.AnvilWithInventoryBlock;
import fuzs.puzzleslib.common.api.config.v3.ConfigHolder;
import fuzs.puzzleslib.common.api.core.v1.ModConstructor;
import fuzs.puzzleslib.common.api.core.v1.context.ItemComponentsContext;
import fuzs.puzzleslib.common.api.core.v1.context.PayloadTypesContext;
import fuzs.puzzleslib.common.api.event.v1.AddBlockEntityTypeBlocksCallback;
import fuzs.puzzleslib.common.api.event.v1.RegistryEntryAddedCallback;
import fuzs.puzzleslib.common.api.event.v1.core.EventPhase;
import fuzs.puzzleslib.common.api.event.v1.entity.player.PlayerInteractEvents;
import fuzs.puzzleslib.common.api.event.v1.server.ServerResourcesLoadCallback;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.Block;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.function.Predicate;

public class EasyAnvils implements ModConstructor {
    public static final String MOD_ID = "easyanvils";
    public static final String MOD_NAME = "Easy Anvils";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_NAME);

    public static final ConfigHolder CONFIG = ConfigHolder.builder(MOD_ID)
            .client(ClientConfig.class)
            .server(ServerConfig.class);
    public static final Predicate<Block> BLOCK_PREDICATE = (Block block) -> {
        return block instanceof AnvilBlock && !(block instanceof AnvilWithInventoryBlock);
    };

    @Override
    public void onConstructMod() {
        ModRegistry.bootstrap();
        registerEventHandlers();
    }

    private static void registerEventHandlers() {
        RegistryEntryAddedCallback.registryEntryAdded(Registries.BLOCK)
                .register(BlockConversionHandler.onRegistryEntryAdded(BLOCK_PREDICATE,
                        AnvilWithInventoryBlock::new,
                        MOD_ID));
        AddBlockEntityTypeBlocksCallback.EVENT.register(BlockConversionHandler.onAddBlockEntityTypeBlocks(ModRegistry.ANVIL_BLOCK_ENTITY_TYPE));
        PlayerInteractEvents.USE_BLOCK.register(BlockConversionHandler.onUseBlock(ModTags.Blocks.UNALTERED_ANVILS_BLOCK_TAG,
                SoundEvents.ANVIL_USE,
                () -> CONFIG.get(ServerConfig.class).convertVanillaAnvilWhenInteracting));
        ServerResourcesLoadCallback.EVENT.register(EventPhase.FIRST,
                BlockConversionHandler.onServerResourcesLoad(ModTags.Blocks.UNALTERED_ANVILS_BLOCK_TAG,
                        BLOCK_PREDICATE)::accept);
        PlayerInteractEvents.USE_BLOCK.register(ItemInteractionHandler::onUseBlock);
    }

    @Override
    public void onRegisterItemComponentPatches(ItemComponentsContext context) {
        context.registerItemComponentsPatch(Items.IRON_BLOCK,
                (DataComponentGetter components, DataComponentMap.Builder builder, HolderLookup.Provider registries, Item item) -> {
                    builder.set(DataComponents.DISPENSE_BEHAVIOR,
                            Holder.direct(List.<DispenseBehavior>of(RepairAnvilDispenseBehavior.INSTANCE)));
                });
    }

    @Override
    public void onRegisterPayloadTypes(PayloadTypesContext context) {
        context.playToClient(ClientboundAnvilRepairMessage.class, ClientboundAnvilRepairMessage.STREAM_CODEC);
        context.playToServer(ServerboundRenameItemMessage.class, ServerboundRenameItemMessage.STREAM_CODEC);
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
