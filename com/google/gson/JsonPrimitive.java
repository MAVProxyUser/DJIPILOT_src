package com.google.gson;

import java.math.BigDecimal;
import java.math.BigInteger;

public final class JsonPrimitive extends JsonElement {
    private final Object value;

    public JsonPrimitive(Boolean boolean0) {
    }

    public JsonPrimitive(Character character0) {
    }

    public JsonPrimitive(Number number0) {
    }

    public JsonPrimitive(String s) {
    }

    @Override  // com.google.gson.JsonElement
    public JsonElement deepCopy() {
        return this.deepCopy();
    }

    public JsonPrimitive deepCopy() {
        return this;
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // com.google.gson.JsonElement
    public BigDecimal getAsBigDecimal() {
    }

    @Override  // com.google.gson.JsonElement
    public BigInteger getAsBigInteger() {
    }

    @Override  // com.google.gson.JsonElement
    public boolean getAsBoolean() {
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
        return this.isNumber() ? this.getAsNumber().floatValue() : Float.parseFloat(this.getAsString());
    }

    @Override  // com.google.gson.JsonElement
    public int getAsInt() {
        return this.isNumber() ? this.getAsNumber().intValue() : Integer.parseInt(this.getAsString());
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

    public boolean isBoolean() {
    }

    private static boolean isIntegral(JsonPrimitive jsonPrimitive0) {
    }

    public boolean isNumber() {
    }

    public boolean isString() {
    }
}

