package com.aqm.core.ecology;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.levelgen.structure.BoundingBox;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public final class EcologyChecks {
    private static final ResourceLocation STRUCTURE = ResourceLocation.tryParse("minecraft:test_structure");

    public static void main(String[] args) throws IOException {
        checkScope();
        checkClassification();
        checkConfig();
        checkCounting();
        checkOverlap();
        checkIncompleteStructure();
        System.out.println("AQM Ecology: 6 technical checks passed.");
    }

    private static void checkScope() {
        var excluded = EnumSet.of(MobSpawnType.SPAWNER, MobSpawnType.COMMAND, MobSpawnType.EVENT,
                MobSpawnType.SPAWN_EGG, MobSpawnType.MOB_SUMMONED, MobSpawnType.CONVERSION, MobSpawnType.CHUNK_GENERATION);
        for (MobSpawnType type : MobSpawnType.values()) {
            require(ZombieSpawnController.isApplicable(type) != excluded.contains(type), "Spawn reason " + type);
        }
    }

    private static void checkClassification() {
        EcologyConfig config = EcologyConfig.DEFAULT;
        var tiny = new BoundingBox(0, 0, 0, 1, 1, 1);
        require(limit(config, tiny, 4) == 2, "Four small pieces");
        require(limit(config, tiny, 5) == 4 && limit(config, tiny, 15) == 4, "Medium piece range");
        require(limit(config, tiny, 16) == 6, "Sixteen pieces");
        require(limit(config, new BoundingBox(0, 0, 0, 19, 19, 9), 1) == 4, "Volume 4000");
        require(limit(config, new BoundingBox(0, 0, 0, 47, 0, 0), 1) == 2, "Extent 48");
        require(limit(config, new BoundingBox(0, 0, 0, 48, 0, 0), 1) == 6, "Extent 49");
        require(limit(new EcologyConfig(4, 4000, 16, 48, Map.of(STRUCTURE, 4)), tiny, 16) == 4,
                "Explicit override takes precedence");
    }

    private static int limit(EcologyConfig config, BoundingBox piece, int count) {
        return StructureClassifier.limit(config, STRUCTURE, java.util.Collections.nCopies(count, piece), piece);
    }

    private static void checkConfig() throws IOException {
        Path path = Files.createTempFile("aqm-ecology-checks-", ".json");
        try {
            Files.writeString(path, """
                    {"classification": {"smallMaxPieces": 2, "largeMinPieces": 12, "largeExtentExclusive": 36},
                     "overrides": {"minecraft:test_structure": {"limit": 8, "reason": "Fixture"}}}
                    """);
            EcologyConfig config = EcologyConfig.read(path);
            require(config.smallMaxPieces() == 2 && config.largeMinPieces() == 12 && config.largeExtentExclusive() == 36,
                    "Configured classification thresholds");
            require(config.smallVolumeExclusive() == 4000 && config.overrides().get(STRUCTURE) == 8,
                    "Default threshold and documented exceptional override");
            for (String invalid : List.of(
                    "{\"overrides\":{\"minecraft:test_structure\":{\"limit\":8}}}",
                    "{\"overrides\":{\"minecraft:test_structure\":{\"limit\":8,\"reason\":\"  \"}}}",
                    "{\"overrides\":{\"test_structure\":{\"limit\":6}}}",
                    "{\"overrides\":{\"minecraft:test_structure\":{\"limit\":3}}}",
                    "{\"classification\":{\"smallMaxPieces\":2.5}}",
                    "{\"classification\":{\"smallMaxPieces\":16}}",
                    "{} {}")) {
                Files.writeString(path, invalid);
                try {
                    EcologyConfig.read(path);
                    throw new AssertionError("Accepted malformed configuration: " + invalid);
                } catch (IOException | IllegalArgumentException expected) {
                    // Rejected before the configuration can be installed.
                }
            }
        } finally {
            Files.deleteIfExists(path);
        }
    }

    private static void checkCounting() {
        var first = new BoundingBox(-16, 0, 0, -1, 20, 15);
        var second = new BoundingBox(-2, 0, 0, -1, 10, 10);
        var pending = new UUID(0, 1);
        var existing = new SpatialPopulationCounter.PopulationMember(new UUID(0, 2), new BlockPos(-1, 1, 0));
        var adjacent = new SpatialPopulationCounter.PopulationMember(new UUID(0, 3), new BlockPos(0, 1, 0));
        var sameAsPending = new SpatialPopulationCounter.PopulationMember(pending, new BlockPos(-16, 1, 4));
        var boundary = new SpatialPopulationCounter.PopulationMember(new UUID(0, 4), new BlockPos(-16, 20, 15));
        require(!SpatialPopulationCounter.reachesLimit(List.of(first, second), pending, 2,
                box -> List.of(existing, adjacent, sameAsPending)), "Deduplication, current spawn, and adjacent chunk");
        require(SpatialPopulationCounter.reachesLimit(List.of(first, second), pending, 2,
                box -> List.of(existing, adjacent, sameAsPending, boundary)), "Inclusive upper and lower bounds");
    }

    private static void checkOverlap() {
        var large = new StructureClassifier.Area(6, List.of());
        var small = new StructureClassifier.Area(2, List.of());
        require(ZombieSpawnController.anyAreaAtLimit(List.of(large, small),
                (area, limit) -> area == large && limit == 2), "Restrictive limit even when the first area is large");
        require(!ZombieSpawnController.anyAreaAtLimit(List.of(small, large),
                (area, limit) -> limit > 2), "Restrictive limit independent of order");
    }

    private static void checkIncompleteStructure() {
        var known = new BoundingBox(0, 0, 0, 1, 1, 1);
        var bounds = new BoundingBox(0, 0, 0, 10, 10, 10);
        var position = new BlockPos(8, 8, 8);
        require(StructureClassifier.incompleteArea(bounds, List.of(known), position).limit() == 4,
                "Reliable aggregate permits medium fallback");
        require(StructureClassifier.incompleteArea(bounds, List.of(known), new BlockPos(12, 0, 0)) == null,
                "Reliable aggregate excludes points outside it");
        try {
            StructureClassifier.incompleteArea(known, List.of(bounds), position);
            throw new AssertionError("Accepted an aggregate that excludes a known piece");
        } catch (IllegalStateException expected) {
            // Indeterminate context.
        }
    }

    private static void require(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
