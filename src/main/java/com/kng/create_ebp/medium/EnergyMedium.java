package com.kng.create_ebp.medium;

import com.simibubi.create.foundation.fluid.SmartFluidTank;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.neoforged.neoforge.energy.EnergyStorage;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;

import java.util.function.Consumer;
import java.util.function.Predicate;

public class EnergyMedium implements ICatalystMedium {


    private final EnergyStorage energyStorage;
    private Consumer<Boolean> listener = consumed -> {};
    private float pending;

    public EnergyMedium(int capacityFE) {
        this.energyStorage = new EnergyStorage(capacityFE) {
            @Override
            public int receiveEnergy(int maxReceive, boolean simulate) {
                int received = super.receiveEnergy(maxReceive, simulate);
                return received;
            }
        };
    }

    public boolean hasMedium() {
        return energyStorage.getEnergyStored() > 0;
    }

    public boolean hasAtLeast(float amount) { return energyStorage.getEnergyStored() >= (int)amount; }

    public void write(CompoundTag compound, HolderLookup.Provider registries, boolean clientPacket) {
        compound.put("Energy", energyStorage.serializeNBT(registries));
    }

    public void read(CompoundTag compound, HolderLookup.Provider registries, boolean clientPacket) {
        if (compound.contains("Energy")) {
            energyStorage.deserializeNBT(registries, compound.get("Energy"));
        }
    }

    public boolean consume(float amount) {
        pending += amount;
        int whole = (int) pending;
        boolean ok = true;

        if (whole > 0) {
            int drained = energyStorage.extractEnergy(whole, false);
            pending -= drained;
            if (drained < whole) {
                pending = 0;
                ok = false;
            }
        }
        return ok;
    }

    private void notifyIfChanged(boolean consumed) {
        listener.accept(consumed);
    }

    public void setChangeListener(Consumer<Boolean> listener) {
        this.listener = listener;
    }

    public Object getHandler() {
        return energyStorage;
    }

    @Override
    public String getUnit() {
        return "FE/t";
    }
}
