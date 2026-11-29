package com.aqm.core.ecology;

import it.unimi.dsi.fastutil.longs.LongIterator;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureStart;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

final class StructureClassifier {
    record StartId(ResourceKey<Level> dimension, ResourceLocation structure, ChunkPos startChunk) {}
    record Area(int limit, List<BoundingBox> boxes) {}

    List<Area> areasAt(ServerLevel level, BlockPos position, EcologyConfig config) {
        LevelChunk candidate = loadedChunk(level, new ChunkPos(position));
        if (candidate.getAllReferences().isEmpty()) {
            return List.of();
        }

        Registry<Structure> registry = level.registryAccess().registryOrThrow(Registries.STRUCTURE);
        Map<StartId, Area> areas = new LinkedHashMap<>();
        for (var entry : candidate.getAllReferences().entrySet()) {
            Structure structure = entry.getKey();
            ResourceLocation id = registry.getKey(structure);
            if (id == null || entry.getValue().isEmpty()) {
                throw new IllegalStateException("Unresolved structure reference: " + id);
            }
            for (LongIterator it = entry.getValue().iterator(); it.hasNext();) {
                ChunkPos startPos = new ChunkPos(it.nextLong());
                StructureStart start = startPos.equals(candidate.getPos())
                        ? candidate.getStartForStructure(structure)
                        : loadedChunk(level, startPos).getStartForStructure(structure);
                if (start == null || start.getStructure() != structure || !startPos.equals(start.getChunkPos())) {
                    throw new IllegalStateException("Missing structure start " + id + " at " + startPos);
                }

                Area area = areaAt(start, id, position, config);
                if (area != null) {
                    areas.put(new StartId(level.dimension(), id, startPos), area);
                }
            }
        }
        return List.copyOf(areas.values());
    }

    private static LevelChunk loadedChunk(ServerLevel level, ChunkPos chunk) {
        // StructureManager's position queries can call getChunk with creation enabled.
        LevelChunk loaded = level.getChunkSource().getChunkNow(chunk.x, chunk.z);
        if (loaded == null) {
            throw new IllegalStateException("Structure context requires unloaded chunk " + chunk);
        }
        return loaded;
    }

    private static Area areaAt(StructureStart start, ResourceLocation id, BlockPos position, EcologyConfig config) {
        List<BoundingBox> boxes = new ArrayList<>(start.getPieces().size());
        for (StructurePiece piece : start.getPieces()) {
            if (piece != null && valid(piece.getBoundingBox())) {
                boxes.add(piece.getBoundingBox());
            }
        }

        if (!start.isValid() || boxes.size() != start.getPieces().size()) {
            // If vanilla cannot supply aggregate bounds, its exception makes the context indeterminate.
            return incompleteArea(start.getBoundingBox(), boxes, position);
        }

        if (boxes.stream().noneMatch(box -> box.isInside(position))) {
            return null;
        }
        return new Area(limit(config, id, boxes, BoundingBox.encapsulatingBoxes(boxes).orElseThrow()), List.copyOf(boxes));
    }

    static Area incompleteArea(BoundingBox bounds, List<BoundingBox> knownPieces, BlockPos position) {
        if (!valid(bounds) || knownPieces.stream().anyMatch(box -> !encloses(bounds, box))) {
            throw new IllegalStateException("Unreliable bounding box for incomplete structure");
        }
        return bounds.isInside(position) ? new Area(EcologyConfig.MEDIUM, List.of(bounds)) : null;
    }

    static int limit(EcologyConfig config, ResourceLocation id, List<BoundingBox> pieces, BoundingBox bounds) {
        Integer override = config.overrides().get(id);
        if (override != null) {
            return override;
        }
        if (pieces.size() >= config.largeMinPieces()
                || Math.max(xSize(bounds), Math.max(ySize(bounds), zSize(bounds))) > config.largeExtentExclusive()) {
            return EcologyConfig.LARGE;
        }
        if (pieces.size() <= config.smallMaxPieces()) {
            double volume = 0;
            for (BoundingBox piece : pieces) {
                volume += (double) xSize(piece) * ySize(piece) * zSize(piece);
            }
            if (volume < config.smallVolumeExclusive()) {
                return EcologyConfig.SMALL;
            }
        }
        return EcologyConfig.MEDIUM;
    }

    private static boolean valid(BoundingBox box) {
        return box != null && xSize(box) > 0 && ySize(box) > 0 && zSize(box) > 0;
    }

    private static boolean encloses(BoundingBox outer, BoundingBox inner) {
        return outer.isInside(inner.minX(), inner.minY(), inner.minZ())
                && outer.isInside(inner.maxX(), inner.maxY(), inner.maxZ());
    }

    private static long xSize(BoundingBox box) {
        return (long) box.maxX() - box.minX() + 1;
    }

    private static long ySize(BoundingBox box) {
        return (long) box.maxY() - box.minY() + 1;
    }

    private static long zSize(BoundingBox box) {
        return (long) box.maxZ() - box.minZ() + 1;
    }
}
