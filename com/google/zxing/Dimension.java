package com.google.zxing;

public final class Dimension {
    private final int height;
    private final int width;

    public Dimension(int v, int v1) {
    }

    @Override
    public boolean equals(Object object0) {
        return ((object0 instanceof Dimension)) && this.width == ((Dimension)object0).width && this.height == ((Dimension)object0).height;
    }

    public int getHeight() {
    }

    public int getWidth() {
    }

    @Override
    public int hashCode() {
        return this.width * 0x7FC9 + this.height;
    }

    @Override
    public String toString() {
    }
}

