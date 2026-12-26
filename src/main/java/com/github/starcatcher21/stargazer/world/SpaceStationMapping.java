package com.github.starcatcher21.stargazer.world;

import com.github.starcatcher21.stargazer.Stargazer;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.HolderLookup;

//? if >= 26.2 {
/*import net.minecraft.world.level.saveddata.SavedDataType;
import net.minecraft.util.datafix.DataFixTypes;
*///? }

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SpaceStationMapping extends SavedData {
    private static final String DATA_NAME = "stargazer_space_station_mapping";

    private record MappingEntry(long coord, int index) {
        static final Codec<MappingEntry> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.LONG.fieldOf("coord").forGetter(MappingEntry::coord),
                Codec.INT.fieldOf("index").forGetter(MappingEntry::index)
        ).apply(instance, MappingEntry::new));
    }

    // ---- Codec：两个版本共用 ----
    public static final Codec<SpaceStationMapping> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            MappingEntry.CODEC.listOf().optionalFieldOf("mappings", List.of()).forGetter(SpaceStationMapping::toEntries),
            Codec.INT.optionalFieldOf("nextIndex", 0).forGetter(data -> data.nextIndex)
    ).apply(instance, SpaceStationMapping::fromEntries));

    //? if >= 26.2 {
    /*public static final SavedDataType<SpaceStationMapping> TYPE = new SavedDataType<>(
            ResourceLocation.fromNamespaceAndPath(Stargazer.MOD_ID, DATA_NAME),
            SpaceStationMapping::new,
            CODEC,
            DataFixTypes.LEVEL
    );

    public static SpaceStationMapping get(ServerLevel level) {
        return level.getServer().overworld().getDataStorage().computeIfAbsent(TYPE);
    }
    *///? }

    //? if < 26.2 {
    public static final SavedData.Factory<SpaceStationMapping> FACTORY = new SavedData.Factory<>(
            SpaceStationMapping::new,
            SpaceStationMapping::load,
            null // NeoForge 1.21.1 不支持 DataFixer，传 null
    );

    public static SpaceStationMapping get(ServerLevel level) {
        return level.getServer().overworld().getDataStorage().computeIfAbsent(FACTORY, DATA_NAME);
    }

    public static SpaceStationMapping load(CompoundTag tag, HolderLookup.Provider provider) {
        return CODEC.parse(net.minecraft.nbt.NbtOps.INSTANCE, tag)
                .resultOrPartial(err -> Stargazer.LOGGER.error("Failed to load SpaceStationMapping: {}", err))
                .orElseGet(SpaceStationMapping::new);
    }

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider provider) {
        CODEC.encodeStart(net.minecraft.nbt.NbtOps.INSTANCE, this)
                .resultOrPartial(err -> Stargazer.LOGGER.error("Failed to save SpaceStationMapping: {}", err))
                .ifPresent(nbt -> {
                    if (nbt instanceof CompoundTag compound) {
                        tag.merge(compound);
                      // ============================================================
    //  1.21.1：使用 SavedData.Factory + 手动 save/load
    // ============================================================
  }
                });
        return tag;
    }
    //? }

    private final Map<Long, Integer> mappings;
    private int nextIndex;

    public SpaceStationMapping() {
        this.mappings = new HashMap<>();
        this.nextIndex = 0;
    }

    private SpaceStationMapping(Map<Long, Integer> mappings, int nextIndex) {
        this.mappings = mappings;
        this.nextIndex = nextIndex;
    }

    private static SpaceStationMapping fromEntries(List<MappingEntry> entries, int nextIndex) {
        Map<Long, Integer> map = new HashMap<>(entries.size());
        for (MappingEntry entry : entries) {
            map.put(entry.coord(), entry.index());
        }
        return new SpaceStationMapping(map, nextIndex);
    }

    private List<MappingEntry> toEntries() {
        return mappings.entrySet().stream()
                .map(e -> new MappingEntry(e.getKey(), e.getValue()))
                .toList();
    }

    public int getOrAllocate(BlockPos pos) {
        long key = coordinateKey(pos);
        Integer existing = mappings.get(key);
        if (existing != null) {
            return existing;
        }

        int index = nextIndex++;
        mappings.put(key, index);
        setDirty();
        return index;
    }

    private static long coordinateKey(BlockPos pos) {
        return ((long) pos.getX() << 32) | (pos.getZ() & 0xFFFFFFFFL);
    }
}
