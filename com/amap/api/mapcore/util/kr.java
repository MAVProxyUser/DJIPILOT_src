package com.amap.api.mapcore.util;

public final class kr extends kp {
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;

    public kr(boolean z, boolean z1) {
        super(z, z1);
        this.j = 0;
        this.k = 0;
        this.l = 0x7FFFFFFF;
        this.m = 0x7FFFFFFF;
        this.n = 0x7FFFFFFF;
        this.o = 0x7FFFFFFF;
    }

    @Override  // com.amap.api.mapcore.util.kp
    public final kp a() {
        kp kp0 = new kr(this.h, this.i);
        ((kr)kp0).a(this);
        kp0.j = this.j;
        kp0.k = this.k;
        kp0.l = this.l;
        kp0.m = this.m;
        kp0.n = this.n;
        kp0.o = this.o;
        return kp0;
    }

    @Override  // com.amap.api.mapcore.util.kp
    public final Object clone() throws CloneNotSupportedException {
    }

    @Override  // com.amap.api.mapcore.util.kp
    public final String toString() {
    }
}

