package com.google.gson;

import com.google.gson.internal.LinkedTreeMap;
import java.util.Set;

public final class JsonObject extends JsonElement {
    private final LinkedTreeMap members;

    public void add(String s, JsonElement jsonElement0) {
    }

    public void addProperty(String s, Boolean boolean0) {
    }

    public void addProperty(String s, Character character0) {
    }

    public void addProperty(String s, Number number0) {
    }

    public void addProperty(String s, String s1) {
    }

    @Override  // com.google.gson.JsonElement
    public JsonElement deepCopy() {
    }

    public JsonObject deepCopy() {
    }

    public Set entrySet() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public JsonElement get(String s) {
    }

    public JsonArray getAsJsonArray(String s) {
    }

    public JsonObject getAsJsonObject(String s) {
    }

    public JsonPrimitive getAsJsonPrimitive(String s) {
    }

    public boolean has(String s) {
    }

    @Override
    public int hashCode() {
        return this.members.hashCode();
    }

    public Set keySet() {
    }

    public JsonElement remove(String s) {
        return (JsonElement)this.members.remove(s);
    }

    public int size() {
    }
}

