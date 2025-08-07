package com.google.gson;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class JsonArray extends JsonElement implements Iterable {
    private final List elements;

    public JsonArray() {
        this.elements = new ArrayList();
    }

    public JsonArray(int v) {
    }

    public void add(JsonElement jsonElement0) {
    }

    public void add(Boolean boolean0) {
    }

    public void add(Character character0) {
        List list0 = this.elements;
        JsonNull jsonNull0 = character0 == null ? JsonNull.INSTANCE : new JsonPrimitive(character0);
        list0.add(jsonNull0);
    }

    public void add(Number number0) {
    }

    public void add(String s) {
    }

    public void addAll(JsonArray jsonArray0) {
        this.elements.addAll(jsonArray0.elements);
    }

    public boolean contains(JsonElement jsonElement0) {
    }

    public JsonArray deepCopy() {
    }

    @Override  // com.google.gson.JsonElement
    public JsonElement deepCopy() {
    }

    @Override
    public boolean equals(Object object0) {
        return object0 == this || ((object0 instanceof JsonArray)) && (((JsonArray)object0).elements.equals(this.elements));
    }

    public JsonElement get(int v) {
    }

    @Override  // com.google.gson.JsonElement
    public BigDecimal getAsBigDecimal() {
        if(this.elements.size() == 1) {
            return ((JsonElement)this.elements.get(0)).getAsBigDecimal();
        }
        throw new IllegalStateException();
    }

    @Override  // com.google.gson.JsonElement
    public BigInteger getAsBigInteger() {
    }

    @Override  // com.google.gson.JsonElement
    public boolean getAsBoolean() {
        if(this.elements.size() == 1) {
            return ((JsonElement)this.elements.get(0)).getAsBoolean();
        }
        throw new IllegalStateException();
    }

    @Override  // com.google.gson.JsonElement
    public byte getAsByte() {
    }

    @Override  // com.google.gson.JsonElement
    public char getAsCharacter() {
    }

    @Override  // com.google.gson.JsonElement
    public double getAsDouble() {
    }

    @Override  // com.google.gson.JsonElement
    public float getAsFloat() {
    }

    @Override  // com.google.gson.JsonElement
    public int getAsInt() {
    }

    @Override  // com.google.gson.JsonElement
    public long getAsLong() {
    }

    @Override  // com.google.gson.JsonElement
    public Number getAsNumber() {
    }

    @Override  // com.google.gson.JsonElement
    public short getAsShort() {
    }

    @Override  // com.google.gson.JsonElement
    public String getAsString() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public Iterator iterator() {
        return this.elements.iterator();
    }

    public JsonElement remove(int v) {
    }

    public boolean remove(JsonElement jsonElement0) {
    }

    public JsonElement set(int v, JsonElement jsonElement0) {
    }

    public int size() {
    }
}

