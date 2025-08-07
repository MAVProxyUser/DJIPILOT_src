package com.dji.scan.qr;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.google.zxing.PlanarYUVLuminanceSource;

public class SourceData {
    private byte[] data;
    private int dataHeight;
    private int dataWidth;
    private Rect hkB;
    private int hkQ;
    private int rotation;

    public SourceData(byte[] arr_b, int v, int v1, int v2, int v3) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
        int v2 = v * v1;
        byte[] arr_b1 = new byte[v2];
        int v3 = v2 - 1;
        for(int v4 = 0; v4 < v; ++v4) {
            for(int v5 = v1 - 1; v5 >= 0; --v5) {
                arr_b1[v3] = arr_b[v5 * v + v4];
                --v3;
            }
        }
        return arr_b1;
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
    }

    private Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, int v) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, byte[] arr_b, int v1, int v2) {
    }

    public int caO() {
        return this.dataWidth;
    }

    public int caP() {
    }

    public boolean caQ() {
    }

    public PlanarYUVLuminanceSource caR() {
    }

    public Bitmap getBitmap() {
    }

    public Rect getCropRect() {
        return this.hkB;
    }

    public byte[] getData() {
    }

    public int getImageFormat() {
        return this.hkQ;
    }

    public void setCropRect(Rect rect0) {
    }

    public Bitmap zd(int v) {
    }
}

