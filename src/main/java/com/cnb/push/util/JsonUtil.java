package com.cnb.push.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.Map;
import java.util.TreeMap;

/**
 * JSON utility class using Gson
 */
public class JsonUtil {
    
    private static final Gson GSON = new GsonBuilder()
            .disableHtmlEscaping()
            .create();
    
    private static final Gson PRETTY_GSON = new GsonBuilder()
            .disableHtmlEscaping()
            .setPrettyPrinting()
            .create();
    
    private JsonUtil() {
        // Utility class
    }
    
    /**
     * Convert object to JSON string
     */
    public static String toJson(Object obj) {
        if (obj == null) {
            return null;
        }
        return GSON.toJson(obj);
    }
    
    /**
     * Convert object to pretty JSON string
     */
    public static String toPrettyJson(Object obj) {
        if (obj == null) {
            return null;
        }
        return PRETTY_GSON.toJson(obj);
    }
    
    /**
     * Parse JSON string to object
     */
    public static <T> T fromJson(String json, Class<T> clazz) {
        if (StringUtil.isEmpty(json)) {
            return null;
        }
        return GSON.fromJson(json, clazz);
    }
    
    /**
     * Parse JSON string to object with Type
     */
    public static <T> T fromJson(String json, Type typeOfT) {
        if (StringUtil.isEmpty(json)) {
            return null;
        }
        return GSON.fromJson(json, typeOfT);
    }
    
    /**
     * Convert object to Map
     */
    public static Map<String, Object> toMap(Object obj) {
        if (obj == null) {
            return null;
        }
        String json = toJson(obj);
        Type type = new TypeToken<Map<String, Object>>(){}.getType();
        return fromJson(json, type);
    }
    
    /**
     * Sort JSON object by keys
     * This is used for signature generation
     */
    public static String sortJson(String json) {
        if (StringUtil.isEmpty(json)) {
            return "";
        }
        JsonElement element = JsonParser.parseString(json);
        return toJson(sortJsonElement(element));
    }
    
    /**
     * Sort map by keys and convert to JSON
     * Recursively sorts all nested maps to ensure consistent signature generation
     */
    public static String sortedMapToJson(Map<String, Object> map) {
        if (map == null || map.isEmpty()) {
            return "";
        }
        Map<String, Object> sortedMap = sortMapRecursively(map);
        return toJson(sortedMap);
    }
    
    /**
     * Sort JSON string by keys (preserves original types)
     * This method parses JSON and re-serializes it with sorted keys
     */
    public static String sortJsonString(String json) {
        if (StringUtil.isEmpty(json)) {
            return "";
        }
        JsonElement element = JsonParser.parseString(json);
        JsonElement sortedElement = sortJsonElement(element);
        return toJson(sortedElement);
    }
    
    /**
     * Recursively sort map and all nested maps/lists
     */
    private static Map<String, Object> sortMapRecursively(Map<String, Object> map) {
        TreeMap<String, Object> sortedMap = new TreeMap<>();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            sortedMap.put(entry.getKey(), sortValueRecursively(entry.getValue()));
        }
        return sortedMap;
    }
    
    /**
     * Recursively sort value if it's a map or list
     */
    @SuppressWarnings("unchecked")
    private static Object sortValueRecursively(Object value) {
        if (value instanceof Map) {
            return sortMapRecursively((Map<String, Object>) value);
        } else if (value instanceof java.util.List) {
            java.util.List<?> list = (java.util.List<?>) value;
            java.util.List<Object> sortedList = new java.util.ArrayList<>();
            for (Object item : list) {
                sortedList.add(sortValueRecursively(item));
            }
            return sortedList;
        }
        return value;
    }
    
    private static JsonElement sortJsonElement(JsonElement element) {
        if (element.isJsonObject()) {
            TreeMap<String, JsonElement> sortedMap = new TreeMap<>();
            element.getAsJsonObject().entrySet().forEach(entry -> 
                sortedMap.put(entry.getKey(), sortJsonElement(entry.getValue()))
            );
            return GSON.toJsonTree(sortedMap);
        } else if (element.isJsonArray()) {
            return element; // Arrays maintain order
        }
        return element;
    }
}

