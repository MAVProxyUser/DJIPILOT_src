package com.mapbox.mapboxsdk.maps;

public class Image {
    private final byte[] buffer;
    private final float[] content;
    private final int height;
    private final String name;
    private final float pixelRatio;
    private final boolean sdf;
    private final float[] stretchX;
    private final float[] stretchY;
    private final int width;

    public Image(byte[] arr_b, float f, String s, int v, int v1, boolean z) {
    }

    public Image(byte[] arr_b, float f, String s, int v, int v1, boolean z, float[] arr_f, float[] arr_f1, float[] arr_f2) {
        this.buffer = arr_b;
        this.pixelRatio = f;
        this.name = s;
        this.width = v;
        this.height = v1;
        this.sdf = z;
        this.content = arr_f2;
        this.stretchX = arr_f;
        this.stretchY = arr_f1;
    }
}

