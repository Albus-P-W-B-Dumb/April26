package lu.apwbd.april26.utils;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonPrimitive;
import org.bukkit.Material;
import org.bukkit.entity.EntityType;

import java.util.function.Function;

public class JsonFunctions {
    public static final Function<Material, JsonElement> serializeMaterial = material -> {
        if (material == null) return JsonNull.INSTANCE;
        return new JsonPrimitive(material.getKey().toString());
    };

    public static final Function<JsonElement, Material> deserializeMaterial = element ->
            Util.getMaterialFromStringKey(element.getAsString());

    public static final Function<Material, String> serializeMaterialToString = material -> {
        if (material == null) return null;
        return material.getKey().toString();
    };

    public static final Function<String, Material> deserializeMaterialFromString = Util::getMaterialFromStringKey;

    public static final Function<EntityType, JsonElement> serializeEntityType = entity -> {
        if (entity == null) return JsonNull.INSTANCE;
        return new JsonPrimitive(entity.getKey().toString());
    };

    public static final Function<JsonElement, EntityType> deserializeEntityType = element ->
            Util.getEntityFromStringKey(element.getAsString());

    public static final Function<EntityType, String> serializeEntityTypeToString = entity -> {
        if (entity == null) return null;
        return entity.getKey().toString();
    };

    public static final Function<String, EntityType> deserializeEntityTypeFromString = Util::getEntityFromStringKey;
}