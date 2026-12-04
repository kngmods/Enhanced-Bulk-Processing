package com.kng.create_ebp.medium;

import com.simibubi.create.foundation.fluid.SmartFluidTank;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;

import java.util.function.Consumer;
import java.util.function.Predicate;

public class FluidMedium implements ICatalystMedium {
    private final SmartFluidTank tank;
    private Consumer<Boolean> listener = consumed -> {};

    private float pending;

    public FluidMedium(int capacityMb, Predicate<FluidStack> validator) {
        tank = new SmartFluidTank(capacityMb, fs -> {});
        tank.setValidator(validator);
        pending = 0;
    }

    public boolean hasMedium() {
        return tank.getFluidAmount() > 0;
    }

    public boolean hasAtLeast(float amount) { return tank.getFluidAmount() >= amount; }

    public void write(CompoundTag compound, HolderLookup.Provider registries, boolean clientPacket) {
        compound.put("Tank", tank.writeToNBT(registries, new CompoundTag()));
    }

    public void read(CompoundTag compound, HolderLookup.Provider registries, boolean clientPacket) {
        tank.readFromNBT(registries, compound.getCompound("Tank"));
    }


    public boolean consume(float amount) {
        pending += amount;
        int whole = (int) pending;
        if (whole == 0) return true;
        int drained = tank.drain(whole, IFluidHandler.FluidAction.EXECUTE).getAmount();
        pending -= drained;
        if (drained < whole) { pending = 0; return false; }   // zbiornik wyschnął w tym ticku
        return true;
    }

    private void notifyIfChanged(boolean consumed) {
            listener.accept(consumed);
    }

    public void setChangeListener(Consumer<Boolean> listener) {
        this.listener = listener;
    }

    public Object getHandler() {
        return tank;
    }

    @Override
    public String getUnit() {
        return "mB/t";
    }
}
