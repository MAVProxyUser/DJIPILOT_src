package com.mapbox.mapboxsdk.maps;

public final class ImageContent {
    private final float bottom;
    private final float left;
    private final float right;
    private final float top;

    public ImageContent(float f, float f1, float f2, float f3) {
    }

    public float[] ctF() {
    }

    @Override
    public boolean equals(Object object0) {
        return !(object0 instanceof ImageContent) ? false : this.left == ((ImageContent)object0).left && this.top == ((ImageContent)object0).top && this.right == ((ImageContent)object0).right && this.bottom == ((ImageContent)object0).bottom;
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

