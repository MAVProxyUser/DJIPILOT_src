package com.mapbox.android.gestures;

class PermittedActionsGuard {
    private static final int hXt;
    private static final int hXu;
    private static final int hXv;

    boolean Kkkkkkkkkkk(int v, int v1, int v2) {
        long v3 = this.aV(v1, v2);
        if(((long)v) == v3) {
            return false;
        }
        while(v3 != 0L) {
            if(((long)v) == (0xFFL & v3)) {
                return false;
            }
            v3 >>= 8;
        }
        return true;
    }

    private long aV(int v, int v1) {
    }
}

