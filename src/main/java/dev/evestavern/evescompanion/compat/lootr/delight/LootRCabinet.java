package dev.evestavern.evescompanion.compat.lootr.delight;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import vectorwing.farmersdelight.common.block.CabinetBlock;

public class LootRCabinet extends CabinetBlock {
    public LootRCabinet(Properties properties) {
        super(properties);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return LootRDelight.OAK_CABINET_ENTITY.get().create(pos, state);
    }
}
