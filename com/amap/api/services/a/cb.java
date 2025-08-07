package com.amap.api.services.a;

public class cb {
    private final int a;
    private int b;

    public cb() {
        this.b = 0;
        this.a = 37;
        this.b = 17;
    }

    public int a() {
    }

    public cb a(byte b) {
        this.b = this.b * this.a + b;
        return this;
    }

    public cb a(char c) {
    }

    public cb a(double f) {
    }

    public cb a(float f) {
    }

    public cb a(int v) {
    }

    public cb a(long v) {
    }

    public cb a(Object object0) {
    }

    public cb a(short v) {
    }

    public cb a(boolean z) {
    }

    public cb a(byte[] arr_b) {
    }

    public cb a(char[] arr_c) {
    }

    public cb a(double[] arr_f) {
    }

    public cb a(float[] arr_f) {
        if(arr_f == null) {
            this.b *= this.a;
            return this;
        }
        for(int v = 0; v < arr_f.length; ++v) {
            this.a(arr_f[v]);
        }
        return this;
    }

    public cb a(int[] arr_v) {
    }

    public cb a(long[] arr_v) {
    }

    public cb a(Object[] arr_object) {
    }

    public cb a(short[] arr_v) {
        if(arr_v == null) {
            this.b *= this.a;
            return this;
        }
        for(int v = 0; v < arr_v.length; ++v) {
            this.a(arr_v[v]);
        }
        return this;
    }

    public cb a(boolean[] arr_z) {
    }

    @Override
    public int hashCode() {
    }
}

