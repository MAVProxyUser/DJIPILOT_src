package com.mapzen.android.lost.internal;

class ThreadSleepFactory implements SleepFactory {
    @Override  // com.mapzen.android.lost.internal.SleepFactory
    public void sleep(long v) {
        try {
            Thread.sleep(v);
        }
        catch(InterruptedException interruptedException0) {
            interruptedException0.printStackTrace();
        }
    }
}

