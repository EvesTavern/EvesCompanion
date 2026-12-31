package dev.evestavern.evescompanion.compat.lootr.delight;

import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import noobanidus.mods.lootr.common.api.replacement.ILootrBlockReplacementProvider;

public class OakCabinetReplacementProvider implements ILootrBlockReplacementProvider {
    @Override
    public TagKey<Block> getApplicableTag() {
        return LootRDelight.CONVERT_OAK_CABINET;
    }

    @Override
    public Block getBlock() {
        return LootRDelight.OAK_CABINET_BLOCK.get();
    }
}
