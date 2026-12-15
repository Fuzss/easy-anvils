package fuzs.easyanvils.neoforge.init;

import fuzs.easyanvils.common.EasyAnvils;
import fuzs.easyanvils.neoforge.world.inventory.NeoForgeAnvilMenu;
import fuzs.easyanvils.common.world.inventory.ModAnvilMenu;
import fuzs.puzzleslib.common.api.init.v4.registrar.RegistryManager;
import net.minecraft.core.Holder;
import net.minecraft.world.inventory.MenuType;

public class NeoForgeModRegistry {
    static final RegistryManager REGISTRIES = RegistryManager.from(EasyAnvils.MOD_ID);
    public static final Holder.Reference<MenuType<ModAnvilMenu>> ANVIL_MENU_TYPE = REGISTRIES.registerMenuType("repair",
            NeoForgeAnvilMenu::new);

    public static void bootstrap() {
        // NO-OP
    }
}
