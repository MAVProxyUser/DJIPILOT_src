package com.dji.mapkit.lbs.helper.continuoustask;

import android.os.Handler;
import android.os.Looper;

public class ContinuousTask extends Handler implements Runnable {
    public interface ContinuousTaskRunner {
        void ng(String arg1);
    }

    private final String gXP;
    private final ContinuousTaskScheduler gXQ;
    private final ContinuousTaskRunner gXR;

    public ContinuousTask(String s, ContinuousTaskRunner continuousTask$ContinuousTaskRunner0) {
        super(Looper.getMainLooper());
        this.gXP = s;
        this.gXQ = new ContinuousTaskScheduler(this);
        this.gXR = continuousTask$ContinuousTaskRunner0;
    }

    void Xxxxxx(long v) {
    }

    public void Xxxxxxx(long v) {
        this.gXQ.Xxxxxxx(v);
    }

    // String Decryptor: 1 succeeded, 0 failed
    long getCurrentTime() {
    }

    public void pause() {
    }

    public void resume() {
    }

    @Override
    public void run() {
    }

    public void stop() {
    }

    void unregister() {
    }
}

