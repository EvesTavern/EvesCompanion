package dev.evestavern.evescompanion.compat.lootr.delight;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.Vec3i;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ContainerOpenersCounter;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootTable;
import noobanidus.mods.lootr.common.api.ILootrType;
import noobanidus.mods.lootr.common.api.data.LootrBlockType;
import noobanidus.mods.lootr.common.api.data.SimpleLootrInstance;
import noobanidus.mods.lootr.common.api.data.blockentity.ILootrBlockEntity;
import noobanidus.mods.lootr.common.data.LootrInventory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vectorwing.farmersdelight.common.block.CabinetBlock;
import vectorwing.farmersdelight.common.registry.ModSounds;
import vectorwing.farmersdelight.common.utility.TextUtils;

import java.util.Set;
import java.util.UUID;

// ? This is not extending the base of CabinetBlockEntity because we need some more constructor control
// ? The Farmer's Delight original version can be found at https://github.com/vectorwing/FarmersDelight/blob/1.21/src/main/java/vectorwing/farmersdelight/common/block/entity/CabinetBlockEntity.java
// ? The original is provided under MIT license.

// ? Lootrmon was used a lot for reference (and copy!) of this implementation, under the MIT license: https://github.com/LootrMinecraft/Lootrmon/tree/mdg-1.21.1
public class LootRCabinetEntity extends RandomizableContainerBlockEntity implements ILootrBlockEntity {
    private final SimpleLootrInstance lootrInstance = new SimpleLootrInstance(this::getVisualOpeners, getContainerSize());
    private final ContainerOpenersCounter openersCounter = new ContainerOpenersCounter() {
        @Override
        protected void onOpen(Level level, BlockPos blockPos, BlockState blockState) {
            if (!hasBeenOpened()) {
                lootrInstance.setHasBeenOpened();
                markChanged();
            }
            
            playSound(blockState, ModSounds.BLOCK_CABINET_OPEN.get());
            updateBlockState(blockState, true);
        }

        @Override
        protected void onClose(Level level, BlockPos blockPos, BlockState blockState) {
            playSound(blockState, ModSounds.BLOCK_CABINET_CLOSE.get());
            updateBlockState(blockState, false);
        }

        @Override
        protected void openerCountChanged(Level level, BlockPos blockPos, BlockState blockState, int i, int i1) {
            //! dunno signalOpenCount(level, blockPos, blockState, i, i1);
        }

        @Override
        protected boolean isOwnContainer(Player player) {
            if ((player.containerMenu instanceof ChestMenu menu)) {
                if (menu.getContainer() instanceof LootrInventory data) {
                    return getInfoUUID().equals(data.getInfo().getInfoUUID());
                }
            }
            
            return false;
        }
    };

    public LootRCabinetEntity(BlockPos pos, BlockState state) {
        super(LootRDelight.OAK_CABINET_ENTITY.get(), pos, state);
    }

    @Override
    protected Component getDefaultName() {
        return TextUtils.container("cabinet");
    }

    @Override
    protected @NotNull NonNullList<ItemStack> getItems() {
        return lootrInstance.getEmptyItemList();
    }

    @Override
    protected void setItems(NonNullList<ItemStack> nonNullList) {
        
    }

    @Override
    public void setInfoReferenceInventory(NonNullList<ItemStack> reference) {
        lootrInstance.setCustomInventory(reference);
    }

    @Override
    protected AbstractContainerMenu createMenu(int id, Inventory inventory) {
        return null; // CABINET: ChestMenu.threeRows(id, inventory, this);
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
    public int getPhysicalOpenerCount() {
        return this.openersCounter.getOpenerCount();
    }

    public static int getOpenCount(BlockGetter level, BlockPos pos) {
        BlockEntity be = level.getBlockEntity(pos);
        if (be instanceof LootRCabinetEntity cabinet) {
            return cabinet.openersCounter.getOpenerCount();
        }
        return 0;
    }

    @Override
    public void startOpen(Player pPlayer) {
        if (!this.remove && !pPlayer.isSpectator()) {
            this.openersCounter.incrementOpeners(pPlayer, this.getLevel(), this.getBlockPos(), this.getBlockState());
        }
    }

    @Override
    public void stopOpen(Player pPlayer) {
        if (!this.remove && !pPlayer.isSpectator()) {
            this.openersCounter.decrementOpeners(pPlayer, this.getLevel(), this.getBlockPos(), this.getBlockState());
        }
    }

    public void recheckOpen() {
        if (!this.remove) {
            this.openersCounter.recheckOpeners(this.getLevel(), this.getBlockPos(), this.getBlockState());
        }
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
    public int getContainerSize() {
        return 27;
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

    @Override
    protected void saveAdditional(CompoundTag compoundTag, HolderLookup.Provider provider) {
        super.saveAdditional(compoundTag, provider);
        trySaveLootTable(compoundTag);
        lootrInstance.saveAdditional(compoundTag, provider, level != null && level.isClientSide());
    }

    @Override
    protected void loadAdditional(CompoundTag compoundTag, HolderLookup.Provider provider) {
        super.loadAdditional(compoundTag, provider);
        tryLoadLootTable(compoundTag);
        lootrInstance.loadAdditional(compoundTag, provider);
    }

    @Override
    public void saveToItem(ItemStack itemstack, HolderLookup.Provider provider) {
        this.lootrInstance.setSavingToItem(true);
        try {
            super.saveToItem(itemstack, provider);
        } finally {
            this.lootrInstance.setSavingToItem(false);
        }
    }

    private void updateBlockState(BlockState state, boolean open) {
        if (level != null) {
            this.level.setBlock(this.getBlockPos(), state.setValue(CabinetBlock.OPEN, open), 3);
        }
    }

    private void playSound(BlockState state, SoundEvent sound) {
        if (level == null) return;

        Vec3i cabinetFacingVector = state.getValue(CabinetBlock.FACING).getNormal();
        double x = (double) worldPosition.getX() + 0.5D + (double) cabinetFacingVector.getX() / 2.0D;
        double y = (double) worldPosition.getY() + 0.5D + (double) cabinetFacingVector.getY() / 2.0D;
        double z = (double) worldPosition.getZ() + 0.5D + (double) cabinetFacingVector.getZ() / 2.0D;
        level.playSound(null, x, y, z, sound, SoundSource.BLOCKS, 0.5F, level.random.nextFloat() * 0.1F + 0.9F);
    }
}
