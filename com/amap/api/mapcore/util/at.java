package com.amap.api.mapcore.util;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.amap.api.maps.model.BitmapDescriptor;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

public class at {
    public static int a;
    float[] b;
    int c;
    int d;
    private boolean e;
    private boolean f;
    private BitmapDescriptor g;
    private FloatBuffer h;
    private ShortBuffer i;
    private int j;
    private a k;
    private de l;

    static {
    }

    public at(float[] arr_f, aw aw0) {
        this.e = false;
        this.f = false;
        this.b = null;
        this.j = 0;
        this.c = 0;
        this.d = 0;
        this.b = arr_f;
    }

    private void a(Bitmap bitmap0) {
    }

    public static void a(String s) {
    }

    private void a(float[] arr_f) {
    }

    public void a() {
    }

    public void a(de de0) {
    }

    public void a(BitmapDescriptor bitmapDescriptor0) {
        this.g = bitmapDescriptor0;
    }

    public void a(float[] arr_f, float[] arr_f1, float[] arr_f2, float f, float f1, float f2, float f3, int v) {
    }

    public boolean b() {
    }

    public void c() {
    }

    public boolean d() {
    }

    private void e() {
        if(this.c == 0) {
            int[] arr_v = new int[2];
            GLES20.glGenBuffers(2, arr_v, 0);
            this.c = arr_v[0];
            this.d = arr_v[1];
            GLES20.glBindBuffer(0x8892, this.c);
            GLES20.glBufferData(0x8892, this.h.limit() * 4, this.h, 35044);
            GLES20.glBindBuffer(0x8893, this.d);
            GLES20.glBufferData(0x8893, at.a * 6 * 2, this.i, 35044);
            at.a("bindVbo");
            this.h.clear();
            this.h = null;
        }
    }

    private void f() {
    }
}

