package com.kng.create_ebp.medium;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.ItemStackHandler;

import javax.swing.plaf.basic.BasicComboBoxUI;
import java.util.function.Consumer;
import java.util.function.Predicate;


public class ItemMedium implements ICatalystMedium {

    private final FuelItemHandler fuelItemHandler;

    private final float unitsPerItem;
    private float fuelLeft;

    private Consumer<Boolean> listener = consumed -> {};

    public ItemMedium(int size, float unitsPerItem, Predicate<ItemStack> validator) {
        this.unitsPerItem = unitsPerItem;
        this.fuelItemHandler = new FuelItemHandler(size, validator);
    }

    public boolean hasMedium() {
        return fuelLeft > 0 || hasFuelItem();
    }

    public boolean hasAtLeast(float amount) { return fuelLeft >= amount; }

    public void write(CompoundTag compound, HolderLookup.Provider registries, boolean clientPacket) {
        compound.putFloat("Fuel", fuelLeft);
        compound.put("Items", fuelItemHandler.serializeNBT(registries));
    }

    public void read(CompoundTag compound, HolderLookup.Provider registries, boolean clientPacket) {
        fuelLeft = compound.getFloat("Fuel");
        fuelItemHandler.deserializeNBT(registries, compound.getCompound("Items"));
    }


    public boolean consume(float amount) {
        boolean consumed = false;
        if (amount <= fuelLeft) {
            fuelLeft -= amount;
            consumed = true;
        } else {
            boolean itemTaken = takeOneItem();
            if (itemTaken) {
                fuelLeft -= amount;
                consumed = true;
            } else {
                fuelLeft = 0.0f;
            }
        }
        notifyIfChanged(consumed);
        return consumed;
    }

    private boolean takeOneItem() {
        for (int i = 0; i < fuelItemHandler.getSlots(); i++) {
            ItemStack stack = fuelItemHandler.getStackInSlot(i);
            if (!stack.isEmpty()) {
                stack.shrink(1);          // bezpośrednio, bo extractItem jest zablokowany dla rur
                fuelItemHandler.onContentsChanged(i);
                fuelLeft += unitsPerItem;
                return true;
            }
        }
        return false;
    }

    public void setChangeListener(Consumer<Boolean> listener) {
        this.listener = listener;
    }

    public Object getHandler() {
        return fuelItemHandler;
    }

    private void notifyIfChanged(boolean consumed) {
       listener.accept(consumed);
    }

    private boolean hasFuelItem() {
        for (int i = 0; i < fuelItemHandler.getSlots(); i++)
            if (!fuelItemHandler.getStackInSlot(i).isEmpty()) return true;
        return false;
    }

    private class FuelItemHandler extends ItemStackHandler
    {
        private final Predicate<ItemStack> validator;
        private final int slotLimit;


        FuelItemHandler(int size, Predicate<ItemStack> validator) {
            super(1);
            this.validator = validator;
            this.slotLimit = size;
        }

        @Override public boolean isItemValid(int slot, ItemStack stack) { return validator.test(stack); }

        @Override public ItemStack extractItem(int slot, int amount, boolean simulate) {
            return ItemStack.EMPTY;
        }

        @Override protected void onContentsChanged(int slot) {
            //notifyIfChanged();
        }

        @Override
        public int getSlotLimit(int slot) {
            return slotLimit;
        }
    }
}
