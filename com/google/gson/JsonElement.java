package com.google.gson;

import java.math.BigDecimal;
import java.math.BigInteger;

public abstract class JsonElement {
    public abstract JsonElement deepCopy();

    public BigDecimal getAsBigDecimal() {
        throw new UnsupportedOperationException(this.getClass().getSimpleName());
    }

    public BigInteger getAsBigInteger() {
    }

    public boolean getAsBoolean() {
    }

    public byte getAsByte() {
    }

    public char getAsCharacter() {
    }

    public double getAsDouble() {
    }

    public float getAsFloat() {
    }

    public int getAsInt() {
    }

    public JsonArray getAsJsonArray() {
    }

    public JsonNull getAsJsonNull() {
    }

    public JsonObject getAsJsonObject() {
    }

    public JsonPrimitive getAsJsonPrimitive() {
        if(this.isJsonPrimitive()) {
            return (JsonPrimitive)this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    public long getAsLong() {
    }

    public Number getAsNumber() {
    }

    public short getAsShort() {
    }

    public String getAsString() {
    }

    public boolean isJsonArray() {
    }

    public boolean isJsonNull() {
    }

    public boolean isJsonObject() {
    }

    public boolean isJsonPrimitive() {
    }

    @Override
    public String toString() {
    }
}

