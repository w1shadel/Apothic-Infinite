package com.maxwell.apothic_infinite.events;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;

public class DoomedData extends SavedData {
    private static final String DATA_NAME = "apoth_infinite_doomed";
    private static final String KEY_DOOMED = "ApothInfiniteDoomed";
    private boolean isDoomed = false;

    public boolean isDoomed() {
        return this.isDoomed;
    }

    public void setDoomed(boolean doomed) {
        this.isDoomed = doomed;
        this.setDirty();
    }

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
        tag.putBoolean(KEY_DOOMED, this.isDoomed);
        return tag;
    }

    public static DoomedData load(CompoundTag tag, HolderLookup.Provider registries) {
        DoomedData data = new DoomedData();
        data.isDoomed = tag.getBoolean(KEY_DOOMED);
        return data;
    }

    public static DoomedData get(ServerLevel level) {
        return level.getDataStorage().computeIfAbsent(
                new SavedData.Factory<>(DoomedData::new, DoomedData::load),
                DATA_NAME
        );
    }
}