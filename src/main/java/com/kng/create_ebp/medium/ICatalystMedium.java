package com.kng.create_ebp.medium;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;

import java.util.function.Consumer;

public interface ICatalystMedium {
    boolean hasMedium();
    /** @param amount ile "jednostek" zużyć w tym ticku (może być ułamkowe) */
    boolean consume(float amount);
    public boolean hasAtLeast(float amount);
    void setChangeListener(Consumer<Boolean> listener);

    void write(CompoundTag compound, HolderLookup.Provider registries, boolean clientPacket);
    void read(CompoundTag compound, HolderLookup.Provider registries, boolean clientPacket);

    String getUnit();

    /** Obiekt do rejestracji jako capability (IFluidHandler, IItemHandler albo IEnergyStorage). */
    Object getHandler();
}
