package com.aqm.core.ecology;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import net.minecraft.resources.ResourceLocation;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.Set;
import java.util.HashMap;

record EcologyConfig(int smallMaxPieces, int smallVolumeExclusive, int largeMinPieces,
                     int largeExtentExclusive, Map<ResourceLocation, Integer> overrides) {
    static final int SMALL = 2;
    static final int MEDIUM = 4;
    static final int LARGE = 6;
    static final int EXCEPTIONAL = 8;
    static final EcologyConfig DEFAULT = new EcologyConfig(4, 4000, 16, 48, Map.of());
    private static final Set<String> ROOT_KEYS = Set.of("classification", "overrides");
    private static final Set<String> CLASSIFICATION_KEYS = Set.of(
            "smallMaxPieces", "smallVolumeExclusive", "largeMinPieces", "largeExtentExclusive");
    private static final Set<String> OVERRIDE_KEYS = Set.of("limit", "reason");

    static EcologyConfig read(Path path) throws IOException {
        try (JsonReader reader = new JsonReader(Files.newBufferedReader(path))) {
            JsonElement element = new Gson().getAdapter(JsonElement.class).read(reader);
            if (reader.peek() != JsonToken.END_DOCUMENT) {
                throw new IllegalArgumentException("Trailing content after Ecology config");
            }
            return parse(object(element, ROOT_KEYS, "Ecology config"));
        }
    }

    private static EcologyConfig parse(JsonObject root) {
        JsonObject classification = root.has("classification")
                ? object(root.get("classification"), CLASSIFICATION_KEYS, "classification") : new JsonObject();
        int smallPieces = positiveInt(classification, "smallMaxPieces", DEFAULT.smallMaxPieces);
        int largePieces = positiveInt(classification, "largeMinPieces", DEFAULT.largeMinPieces);
        if (largePieces <= smallPieces) {
            throw new IllegalArgumentException("largeMinPieces must exceed smallMaxPieces");
        }

        Map<ResourceLocation, Integer> limits = new HashMap<>();
        if (root.has("overrides")) {
            JsonObject overrides = object(root.get("overrides"), null, "overrides");
            for (var entry : overrides.entrySet()) {
                ResourceLocation id = ResourceLocation.tryParse(entry.getKey());
                if (id == null || !id.toString().equals(entry.getKey())) {
                    throw new IllegalArgumentException("Override requires a namespaced structure ID: " + entry.getKey());
                }
                JsonObject override = object(entry.getValue(), OVERRIDE_KEYS, entry.getKey());
                int limit = positiveInt(override, "limit", -1);
                if (limit != SMALL && limit != MEDIUM && limit != LARGE && limit != EXCEPTIONAL) {
                    throw new IllegalArgumentException(id + " requires limit 2, 4, 6 or 8");
                }
                JsonElement reason = override.get("reason");
                if ((limit == EXCEPTIONAL || reason != null) &&
                        (reason == null || !reason.isJsonPrimitive() || !reason.getAsJsonPrimitive().isString()
                                || reason.getAsString().isBlank())) {
                    throw new IllegalArgumentException(id + " requires a nonblank reason");
                }
                limits.put(id, limit);
            }
        }
        return new EcologyConfig(smallPieces,
                positiveInt(classification, "smallVolumeExclusive", DEFAULT.smallVolumeExclusive),
                largePieces, positiveInt(classification, "largeExtentExclusive", DEFAULT.largeExtentExclusive),
                Map.copyOf(limits));
    }

    private static JsonObject object(JsonElement value, Set<String> keys, String name) {
        if (value == null || !value.isJsonObject()) {
            throw new IllegalArgumentException(name + " must be an object");
        }
        JsonObject result = value.getAsJsonObject();
        if (keys != null && !keys.containsAll(result.keySet())) {
            throw new IllegalArgumentException("Unknown field in " + name + ": " + result.keySet());
        }
        return result;
    }

    private static int positiveInt(JsonObject object, String key, int fallback) {
        if (!object.has(key)) {
            return fallback;
        }
        JsonElement value = object.get(key);
        if (value.isJsonPrimitive() && value.getAsJsonPrimitive().isNumber()) {
            try {
                int number = value.getAsBigDecimal().intValueExact();
                if (number > 0) {
                    return number;
                }
            } catch (ArithmeticException ignored) {
                // Values must fit in a positive Java int.
            }
        }
        throw new IllegalArgumentException(key + " must be a positive integer");
    }
}
