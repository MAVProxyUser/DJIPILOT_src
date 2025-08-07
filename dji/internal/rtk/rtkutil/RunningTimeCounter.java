package dji.internal.rtk.rtkutil;

import android.os.SystemClock;

public class RunningTimeCounter {
    private long interval;
    private String jLX;
    private long startTime;

    public RunningTimeCounter(long v) {
        this.jLX = "RunningTimeCounter";
        this.interval = 500L;
        this.interval = v;
        this.startTime = SystemClock.uptimeMillis();
    }

    public RunningTimeCounter(String s) {
    }

    public RunningTimeCounter(String s, long v) {
        this.jLX = "RunningTimeCounter";
        this.interval = 500L;
        this.jLX = s;
        this.interval = v;
        this.startTime = SystemClock.uptimeMillis();
    }

    public RunningTimeCounter(String s, long v, long v1) {
    }

    public long HB(int v) {
        return this.wM("" + v);
    }

    public long dgl() {
    }

    public boolean dgm() {
    }

    public void reset() {
        this.startTime = SystemClock.uptimeMillis();
    }

    public long wM(String s) {
    }
}

