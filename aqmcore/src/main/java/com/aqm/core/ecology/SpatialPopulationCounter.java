package com.aqm.core.ecology;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.phys.AABB;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;

final class SpatialPopulationCounter {
    record PopulationMember(UUID id, BlockPos position) {}

    boolean chunkAtLimit(ServerLevel level, BlockPos position, UUID pendingSpawn) {
        ChunkPos chunk = new ChunkPos(position);
        BoundingBox bounds = new BoundingBox(chunk.getMinBlockX(), level.getMinBuildHeight(), chunk.getMinBlockZ(),
                chunk.getMaxBlockX(), level.getMaxBuildHeight() - 1, chunk.getMaxBlockZ());
        return areaAtLimit(level, List.of(bounds), pendingSpawn, EcologyConfig.SMALL);
    }

    boolean areaAtLimit(ServerLevel level, List<BoundingBox> boxes, UUID pendingSpawn, int limit) {
        return reachesLimit(boxes, pendingSpawn, limit, box -> level.getEntitiesOfClass(Mob.class, queryBox(box),
                        mob -> mob.isAlive() && ZombieSpawnController.inPool(mob.getType()))
                .stream().map(mob -> new PopulationMember(mob.getUUID(), mob.blockPosition())).toList());
    }

    static boolean reachesLimit(List<BoundingBox> boxes, UUID pendingSpawn, int limit,
                                Function<BoundingBox, List<PopulationMember>> query) {
        Set<UUID> counted = new HashSet<>();
        for (BoundingBox box : boxes) {
            for (PopulationMember member : query.apply(box)) {
                if (!pendingSpawn.equals(member.id()) && box.isInside(member.position()) && counted.add(member.id())
                        && counted.size() >= limit) {
                    return true;
                }
            }
        }
        return false;
    }

    private static AABB queryBox(BoundingBox box) {
        return new AABB(box.minX(), box.minY(), box.minZ(),
                box.maxX() + 1.0, box.maxY() + 1.0, box.maxZ() + 1.0);
    }
}
