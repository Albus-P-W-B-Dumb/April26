package lu.apwbd.april26.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class JsonUtil {
    private final File file;
    private JsonObject dataCollection = new JsonObject();
    public static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public JsonUtil(File file) throws IOException {
        JavaUtil.loadFile(file);
        this.file = file;
    }

    // SAVE DATA

    public <K, V> JsonUtil saveStringKeyMap(String key, Map<K, V> map, Function<K, String> keySerializer, Function<V, JsonElement> valueSerializer) {
        if (map.isEmpty()) return this;
        JsonObject jsonObject = new JsonObject();

        for (var entry : map.entrySet()) {
            K rawKey = entry.getKey();
            V rawValue = entry.getValue();
            if (rawKey == null || rawValue == null) {
                sendSavingErrorWarning(key);
                return this;
            }

            String keyString = keySerializer.apply(rawKey);
            JsonElement valueElement = valueSerializer.apply(rawValue);
            if (keyString == null || valueElement.isJsonNull()) {
                sendSavingErrorWarning(key);
                return this;
            }

            jsonObject.add(keyString, valueElement);
        }

        dataCollection.add(key, jsonObject);
        return this;
    }

    public void saveFile() {
        try (Writer writer = new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8)) {
            GSON.toJson(dataCollection, writer);
        } catch (Exception e) {
            Util.logWarning("Failed to save '%s'".formatted(file.getName()), e);
        }
    }

    // LOAD DATA

    public JsonUtil loadFile() throws IOException{
        if (!file.exists()) JavaUtil.loadFile(file);

        try (FileReader reader = new FileReader(file, StandardCharsets.UTF_8)) {
            JsonObject jsonObject = GSON.fromJson(reader, JsonObject.class);
            if (jsonObject != null && !jsonObject.isJsonNull()) dataCollection = jsonObject;
        } catch (IOException e) {
            Util.logWarning("Failed to load '%s'".formatted(file.getName()), e);
        }
        return this;
    }

    public <K, V> Map<K, V> loadStringKeyMap(String key, Function<String, K> keyDeserializer, Function<JsonElement, V> valueDeserializer) {
        Map<K, V> map = new HashMap<>();
        if (!dataCollection.has(key)) return map;

        JsonObject jsonObject = dataCollection.getAsJsonObject(key);
        if (jsonObject.isJsonNull()) {
            sendLoadingErrorWarning(key);
            return map;
        }

        for (var entry : jsonObject.entrySet()) {
            JsonElement rawValue = entry.getValue();
            if (rawValue.isJsonNull()) {
                sendLoadingErrorWarning(key);
                return map;
            }

            try {
                K keyObject = keyDeserializer.apply(entry.getKey());
                V valueObject = valueDeserializer.apply(rawValue);
                if (keyObject == null || valueObject == null) {
                    sendLoadingErrorWarning(key);
                    return map;
                }
                map.put(keyObject, valueObject);

            } catch (Exception e) {
                sendLoadingErrorWarning(key, e);
                return map;
            }
        }

        return map;
    }

    // DATA UTILS

    private void sendSavingErrorWarning(String key) {
        Util.logWarning("Failed to save '%s' to '%s'".formatted(key, file.getName()));
    }

    private void sendLoadingErrorWarning(String key) {
        Util.logWarning("Failed to load '%s' from '%s'".formatted(key, file.getName()));
    }

    private void sendLoadingErrorWarning(String key, Exception exception) {
        Util.logWarning("Failed to load '%s' from '%s'".formatted(key, file.getName()), exception);
    }
}