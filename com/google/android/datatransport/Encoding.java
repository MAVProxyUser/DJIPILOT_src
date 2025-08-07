package com.google.android.datatransport;

public final class Encoding {
    private final String name;

    private Encoding(String s) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getName() {
        return this.name;
    }

    @Override
    public int hashCode() {
    }

    public static Encoding of(String s) {
        return new Encoding(s);
    }

    @Override
    public String toString() {
        return "Encoding{name=\"" + this.name + "\"}";
    }
}

