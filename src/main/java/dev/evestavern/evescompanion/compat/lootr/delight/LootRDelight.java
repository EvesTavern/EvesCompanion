package dev.evestavern.evescompanion.compat.lootr.delight;

import dev.evestavern.evescompanion.compat.lootr.LootRCompat;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import vectorwing.farmersdelight.common.registry.ModBlockEntityTypes;

import static dev.evestavern.evescompanion.CompanionMod.MODID;

public class LootRDelight {
    public static final TagKey<Block> CONVERT_OAK_CABINET = TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(MODID, "convert/oak_cabinet"));
    public static final DeferredBlock<Block> OAK_CABINET_BLOCK = LootRCompat.BLOCKS.register("oak_cabinet", () -> new LootRCabinet(Block.Properties.ofFullCopy(Blocks.BARREL)));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<LootRCabinetEntity>> OAK_CABINET_ENTITY = LootRCompat.BLOCK_ENTITIES.register("oak_cabinet", () -> BlockEntityType.Builder.of(LootRCabinetEntity::new, OAK_CABINET_BLOCK.get()).build(null));

    public static void register(IEventBus bus) {
        bus.addListener(LootRDelight::addCabinets);
    }
    
    public static void addCabinets(BlockEntityTypeAddBlocksEvent event) {
        // event.modify(ModBlockEntityTypes.CABINET.get(), OAK_CABINET_BLOCK.get());
    }
}
