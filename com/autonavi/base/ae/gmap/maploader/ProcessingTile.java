package com.autonavi.base.ae.gmap.maploader;

import com.autonavi.ae.gmap.maploader.Pools.SynchronizedPool;

public class ProcessingTile {
    private static final SynchronizedPool M_POOL;
    public long mCreateTime;
    public String mKeyName;

    static {
    }

    public ProcessingTile(String s) {
    }

    public static ProcessingTile obtain(String s) {
    }

    public void recycle() {
    }

    private void setParams(String s) {
        this.mKeyName = s;
        this.mCreateTime = System.currentTimeMillis() / 1000L;
    }
}

