package com.google.zxing.oned.rss;

public class DataCharacter {
    private final int checksumPortion;
    private final int value;

    public DataCharacter(int v, int v1) {
        this.value = v;
        this.checksumPortion = v1;
    }

    @Override
    public final boolean equals(Object object0) {
    }

    public final int getChecksumPortion() {
    }

    public final int getValue() {
        return this.value;
    }

    @Override
    public final int hashCode() {
        return this.value ^ this.checksumPortion;
    }

    @Override
    public final String toString() {
        return this.value + "(" + this.checksumPortion + ')';
    }
}

