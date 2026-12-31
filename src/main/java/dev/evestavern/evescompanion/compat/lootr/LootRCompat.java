package dev.evestavern.evescompanion.compat.lootr;

import dev.evestavern.evescompanion.compat.lootr.delight.LootRDelight;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.registries.DeferredRegister;

import static dev.evestavern.evescompanion.CompanionMod.MODID;

public class LootRCompat {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.createItems(MODID);
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, MODID);
    
    public static void initialize(IEventBus bus) {
        if (ModList.get().isLoaded("farmersdelight")) {
            LootRDelight.register(bus);
        }
        
        BLOCKS.register(bus);
        BLOCK_ENTITIES.register(bus);
    }
}
