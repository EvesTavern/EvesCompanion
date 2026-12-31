package dev.evestavern.evescompanion.compat.lootr.delight;

import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootTable;
import noobanidus.mods.lootr.common.api.ILootrType;
import noobanidus.mods.lootr.common.api.data.LootrBlockType;
import noobanidus.mods.lootr.common.api.data.SimpleLootrInstance;
import noobanidus.mods.lootr.common.api.data.blockentity.ILootrBlockEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vectorwing.farmersdelight.common.block.CabinetBlock;
import vectorwing.farmersdelight.common.block.entity.CabinetBlockEntity;

import java.util.Set;
import java.util.UUID;

public class LootRCabinetEntity extends CabinetBlockEntity implements ILootrBlockEntity {
    private final SimpleLootrInstance lootrInstance = new SimpleLootrInstance(this::getVisualOpeners, getContainerSize());
    public LootRCabinetEntity(BlockPos pos, BlockState state) {
        super(pos, state);
    }

    @Override
    protected Component getDefaultName() {
        return super.getDefaultName();
    }

    @Override
    protected @NotNull NonNullList<ItemStack> getItems() {
        return lootrInstance.getEmptyItemList();
    }

    @Override
    public @Nullable ILootrType getInfoNewType() {
        return OakCabinetType.type;
    }

    @Override
    @Deprecated
    public @Nullable LootrBlockType getInfoBlockType() {
        return LootrBlockType.CHEST;
    }

    @Override
    public void setHasBeenOpened(boolean value) {
        lootrInstance.setHasBeenOpened(value);
    }

    @Override
    public boolean hasBeenOpened() {
        return lootrInstance.hasBeenOpened();
    }

    @Override
    public boolean isPhysicallyOpen() {
        return level != null && level.isClientSide() && getBlockState().getValue(CabinetBlock.OPEN);
    }

    @Override
    public @NotNull BlockPos getInfoPos() {
        return getBlockPos();
    }

    @Override
    public @Nullable Component getInfoDisplayName() {
        return getDefaultName();
    }

    @Override
    public @NotNull ResourceKey<Level> getInfoDimension() {
        return level.dimension();
    }

    @Override
    public int getInfoContainerSize() {
        return getContainerSize();
    }

    @Override
    public @Nullable NonNullList<ItemStack> getInfoReferenceInventory() {
        return lootrInstance.getCustomInventory();
    }

    @Override
    public boolean isInfoReferenceInventory() {
        return isInfoReferenceInventoryInternal(lootrInstance.isCustomInventory());
    }

    @Override
    public @Nullable ResourceKey<LootTable> getInfoLootTable() {
        return lootTable;
    }

    @Override
    public long getInfoLootSeed() {
        return lootTableSeed;
    }

    @Override
    public @NotNull UUID getInfoUUID() {
        return lootrInstance.getInfoUUID();
    }

    @Override
    public String getInfoKey() {
        return lootrInstance.getInfoKey();
    }

    @Override
    public @Nullable Set<UUID> getClientOpeners() {
        return lootrInstance.getClientOpeners();
    }

    @Override
    public boolean isClientOpened() {
        return lootrInstance.isClientOpened();
    }

    @Override
    public void setClientOpened(boolean b) {
        lootrInstance.setClientOpened(b);
    }

    @Override
    public void markChanged() {
        super.setChanged();
        markDataChanged();
    }
}
