package com.google.gson.internal;

import java.io.ObjectStreamException;
import java.math.BigDecimal;

public final class LazilyParsedNumber extends Number {
    private final String value;

    public LazilyParsedNumber(String s) {
    }

    @Override
    public double doubleValue() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public float floatValue() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public int intValue() {
        try {
            return Integer.parseInt(this.value);
        }
        catch(NumberFormatException unused_ex) {
            try {
                return (int)Long.parseLong(this.value);
            }
            catch(NumberFormatException unused_ex) {
                return new BigDecimal(this.value).intValue();
            }
        }
    }

    @Override
    public long longValue() {
    }

    @Override
    public String toString() {
    }

    private Object writeReplace() throws ObjectStreamException {
    }
}

