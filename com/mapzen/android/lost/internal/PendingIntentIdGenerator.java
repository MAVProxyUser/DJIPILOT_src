package com.mapzen.android.lost.internal;

public class PendingIntentIdGenerator implements IdGenerator {
    @Override  // com.mapzen.android.lost.internal.IdGenerator
    public int cCq() {
        return (int)System.currentTimeMillis();
    }
}

