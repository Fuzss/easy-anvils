package fuzs.easyanvils.common.init;

import fuzs.easyanvils.common.EasyAnvils;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> UNALTERED_ANVILS_BLOCK_TAG = register("unaltered_anvils");

        private static TagKey<Block> register(String name) {
            return TagKey.create(Registries.BLOCK, EasyAnvils.id(name));
        }
    }
}
