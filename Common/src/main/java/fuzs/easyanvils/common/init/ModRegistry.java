package fuzs.easyanvils.common.init;

import com.mojang.serialization.MapCodec;
import fuzs.easyanvils.common.EasyAnvils;
import fuzs.easyanvils.common.core.dispenser.RepairAnvilDispenseBehavior;
import fuzs.easyanvils.common.world.inventory.ModAnvilMenu;
import fuzs.easyanvils.common.world.level.block.entity.AnvilBlockEntity;
import fuzs.puzzleslib.common.api.init.v4.registrar.RegistryManager;
import net.minecraft.core.Holder;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.Collections;

public class ModRegistry {
    static final RegistryManager REGISTRIES = RegistryManager.from(EasyAnvils.MOD_ID);
    public static final Holder.Reference<BlockEntityType<AnvilBlockEntity>> ANVIL_BLOCK_ENTITY_TYPE = REGISTRIES.registerBlockEntityType(
            "anvil",
            AnvilBlockEntity::new,
            Collections::emptySet);
    public static final Holder.Reference<MenuType<ModAnvilMenu>> ANVIL_MENU_TYPE = REGISTRIES.registerLazily(Registries.MENU,
            "repair");
    public static final Holder.Reference<MapCodec<? extends DispenseBehavior>> REPAIR_ANVIL_DISPENSE_BEHAVIOR_TYPE = REGISTRIES.register(
            Registries.DISPENSE_BEHAVIOR_TYPE,
            "repair_anvil",
            () -> RepairAnvilDispenseBehavior.MAP_CODEC);

    public static void bootstrap() {
        // NO-OP
    }
}
