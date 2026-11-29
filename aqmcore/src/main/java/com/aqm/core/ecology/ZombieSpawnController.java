package com.aqm.core.ecology;

import com.mojang.logging.LogUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.MobSpawnEvent;
import net.minecraftforge.event.server.ServerAboutToStartEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.fml.loading.FMLPaths;
import org.slf4j.Logger;

import java.io.IOException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.function.BiPredicate;

public final class ZombieSpawnController {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final long REPORT_INTERVAL = TimeUnit.MINUTES.toNanos(1);
    private static final Set<MobSpawnType> EXCLUDED = EnumSet.of(MobSpawnType.SPAWNER, MobSpawnType.COMMAND,
            MobSpawnType.EVENT, MobSpawnType.SPAWN_EGG, MobSpawnType.MOB_SUMMONED, MobSpawnType.CONVERSION,
            MobSpawnType.CHUNK_GENERATION);

    private final StructureClassifier classifier = new StructureClassifier();
    private final SpatialPopulationCounter population = new SpatialPopulationCounter();
    private EcologyConfig config = EcologyConfig.DEFAULT;
    private long lastReport = System.nanoTime() - REPORT_INTERVAL;

    public static void register() {
        ZombieSpawnController controller = new ZombieSpawnController();
        MinecraftForge.EVENT_BUS.addListener(controller::loadConfig);
        MinecraftForge.EVENT_BUS.addListener(EventPriority.LOW, controller::onFinalizeSpawn);
        LOGGER.info("AQM Ecology registered the population controller.");
    }

    private void loadConfig(ServerAboutToStartEvent event) {
        Path path = FMLPaths.CONFIGDIR.get().resolve("aqm_ecology/structure_population.json");
        config = EcologyConfig.DEFAULT;
        try {
            config = EcologyConfig.read(path);
            LOGGER.info("AQM Ecology loaded {} structure overrides from {}", config.overrides().size(), path);
        } catch (NoSuchFileException ignored) {
            LOGGER.info("AQM Ecology is using default population settings.");
        } catch (IOException | RuntimeException error) {
            LOGGER.warn("AQM Ecology rejected {}; using default population settings.", path, error);
        }
    }

    private void onFinalizeSpawn(MobSpawnEvent.FinalizeSpawn event) {
        if (event.isSpawnCancelled() || !inPool(event.getEntity().getType()) || !isApplicable(event.getSpawnType())) {
            return;
        }
        try {
            ServerLevel level = event.getLevel().getLevel();
            if (!Level.OVERWORLD.equals(level.dimension())) {
                return;
            }
            if (!level.getServer().isSameThread()) {
                throw new IllegalStateException("Spawn event was fired outside the server thread");
            }
            BlockPos position = BlockPos.containing(event.getX(), event.getY(), event.getZ());
            UUID pendingSpawn = event.getEntity().getUUID();
            List<StructureClassifier.Area> areas = classifier.areasAt(level, position, config);
            boolean atLimit = areas.isEmpty() ? population.chunkAtLimit(level, position, pendingSpawn)
                    : anyAreaAtLimit(areas, (area, limit) -> population.areaAtLimit(level, area.boxes(), pendingSpawn, limit));
            if (atLimit) {
                event.setSpawnCancelled(true);
            }
        } catch (RuntimeException error) {
            event.setSpawnCancelled(true);
            reportFailure(event.getEntity().blockPosition(), error);
        }
    }

    static boolean inPool(EntityType<?> type) {
        return type == EntityType.ZOMBIE || type == EntityType.DROWNED;
    }

    static boolean isApplicable(MobSpawnType type) {
        return !EXCLUDED.contains(type);
    }

    static boolean anyAreaAtLimit(List<StructureClassifier.Area> areas,
                                  BiPredicate<StructureClassifier.Area, Integer> atLimit) {
        int limit = areas.stream().mapToInt(StructureClassifier.Area::limit).min().orElseThrow();
        return areas.stream().anyMatch(area -> atLimit.test(area, limit));
    }

    private synchronized void reportFailure(BlockPos position, RuntimeException error) {
        long now = System.nanoTime();
        if (now - lastReport >= REPORT_INTERVAL) {
            lastReport = now;
            LOGGER.warn("AQM Ecology denied a spawn at {} because the population context could not be resolved.",
                    position, error);
        }
    }
}
