package com.amap.api.mapcore.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class ef {
    private static int a(byte[] arr_b, int v) {
        return arr_b[v + 3] << 24 | (arr_b[v] & 0xFF | arr_b[v + 1] << 8 | arr_b[v + 2] << 16);
    }

    private static Bitmap a(InputStream inputStream0) throws Exception {
    }

    public static Drawable a(Context context0, String s) throws Exception {
    }

    private static void a(Bitmap bitmap0, byte[] arr_b) {
    }

    private static void a(OutputStream outputStream0, int v) throws IOException {
        outputStream0.write(v & 0xFF);
        outputStream0.write(v >> 8 & 0xFF);
        outputStream0.write(v >> 16 & 0xFF);
        outputStream0.write(v >> 24 & 0xFF);
    }

    private static void a(byte[] arr_b, int v, int v1) {
    }

    private static void a(byte[] arr_b, Rect rect0) {
    }

    private static byte[] a(Bitmap bitmap0) throws IOException {
        int v16;
        int v = bitmap0.getWidth();
        int v1 = bitmap0.getHeight();
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        for(int v2 = 0; v2 < 0x20; ++v2) {
            byteArrayOutputStream0.write(0);
        }
        int[] arr_v = new int[v - 2];
        bitmap0.getPixels(arr_v, 0, v, 1, 0, v - 2, 1);
        int v3 = arr_v[0] == 0xFF000000 ? 1 : 0;
        int v4 = arr_v[arr_v.length - 1] == 0xFF000000 ? 1 : 0;
        int v6 = 0;
        int v7 = 0;
        for(int v5 = 0; v5 < arr_v.length; ++v5) {
            if(v6 != arr_v[v5]) {
                ++v7;
                ef.a(byteArrayOutputStream0, v5);
                v6 = arr_v[v5];
            }
        }
        if(v4 != 0) {
            ++v7;
            ef.a(byteArrayOutputStream0, arr_v.length);
        }
        int v8 = v3 == 0 ? v7 + 1 : v7;
        if(v4 != 0) {
            --v8;
        }
        int[] arr_v1 = new int[v1 - 2];
        bitmap0.getPixels(arr_v1, 0, 1, 0, 1, 1, v1 - 2);
        int v9 = arr_v1[0] == 0xFF000000 ? 1 : 0;
        int v10 = arr_v1[arr_v1.length - 1] == 0xFF000000 ? 1 : 0;
        int v12 = 0;
        int v13 = 0;
        for(int v11 = 0; v11 < arr_v1.length; ++v11) {
            if(v12 != arr_v1[v11]) {
                ++v13;
                ef.a(byteArrayOutputStream0, v11);
                v12 = arr_v1[v11];
            }
        }
        if(v10 != 0) {
            ++v13;
            ef.a(byteArrayOutputStream0, arr_v1.length);
        }
        int v14 = v9 == 0 ? v13 + 1 : v13;
        if(v10 != 0) {
            --v14;
        }
        for(int v15 = 0; true; ++v15) {
            v16 = v8 * v14;
            if(v15 >= v16) {
                break;
            }
            ef.a(byteArrayOutputStream0, 1);
        }
        byte[] arr_b = byteArrayOutputStream0.toByteArray();
        arr_b[0] = 1;
        arr_b[1] = (byte)v7;
        arr_b[2] = (byte)v13;
        arr_b[3] = (byte)v16;
        ef.a(bitmap0, arr_b);
        return arr_b;
    }

    private static Bitmap b(Context context0, String s) throws Exception {
    }
}

