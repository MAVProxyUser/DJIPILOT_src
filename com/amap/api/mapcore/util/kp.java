package com.amap.api.mapcore.util;

public abstract class kp {
    public String a;
    public String b;
    public int c;
    public int d;
    public long e;
    public long f;
    public int g;
    public boolean h;
    public boolean i;

    public kp(boolean z, boolean z1) {
        this.a = "";
        this.b = "";
        this.c = 99;
        this.d = 0x7FFFFFFF;
        this.e = 0L;
        this.f = 0L;
        this.g = 0;
        this.i = true;
        this.h = z;
        this.i = z1;
    }

    public abstract kp a();

    public final void a(kp kp0) {
        if(kp0 != null) {
            this.a = kp0.a;
            this.b = kp0.b;
            this.c = kp0.c;
            this.d = kp0.d;
            this.e = kp0.e;
            this.f = kp0.f;
            this.g = kp0.g;
            this.h = kp0.h;
            this.i = kp0.i;
        }
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    @Override
    public String toString() {
    }
}

