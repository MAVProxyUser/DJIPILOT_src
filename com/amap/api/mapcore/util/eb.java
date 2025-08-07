package com.amap.api.mapcore.util;

public class eb {
    public int[] a;
    public int b;
    public boolean c;

    public eb() {
        this(true, 16);
    }

    public eb(boolean z, int v) {
        this.c = z;
        this.a = new int[v];
    }

    public void a() {
    }

    public void a(int v) {
    }

    public int b(int v) {
        int v1 = this.b;
        if(v < v1) {
            int[] arr_v = this.a;
            int v2 = arr_v[v];
            this.b = v1 - 1;
            if(this.c) {
                System.arraycopy(arr_v, v + 1, arr_v, v, this.b - v);
                return v2;
            }
            arr_v[v] = arr_v[this.b];
            return v2;
        }
        throw new IndexOutOfBoundsException("index can\'t be >= size: " + v + " >= " + this.b);
    }

    public int[] c(int v) {
        int v1 = this.b + v;
        if(v1 > this.a.length) {
            this.d(Math.max(8, v1));
        }
        return this.a;
    }

    protected int[] d(int v) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof eb)) {
            return false;
        }
        int v = this.b;
        if(v != ((eb)object0).b) {
            return false;
        }
        for(int v1 = 0; v1 < v; ++v1) {
            if(this.a[v1] != ((eb)object0).a[v1]) {
                return false;
            }
        }
        return true;
    }

    @Override
    public int hashCode() {
        return 42;
    }

    @Override
    public String toString() {
    }
}

