package dev.evestavern.evescompanion.compat.lootr.delight;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.block.Block;
import noobanidus.mods.lootr.common.api.ILootrType;
import org.jetbrains.annotations.Nullable;

public class OakCabinetType implements ILootrType {
    public static OakCabinetType type;
    
    @Override
    public String getName() {
        return "oak_cabinet";
    }

    @Override
    public @Nullable Block getReplacementBlock() {
        return vectorwing.farmersdelight.common.registry.ModBlocks.OAK_CABINET.get();
    }

    @Override
    public @Nullable EntityType<?> getReplacementEntity() {
        return null;
    }

    @Override
    public void callback() {
        type = this;
    }
}
