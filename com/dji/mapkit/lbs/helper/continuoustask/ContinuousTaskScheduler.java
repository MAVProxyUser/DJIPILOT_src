package com.dji.mapkit.lbs.helper.continuoustask;

class ContinuousTaskScheduler {
    private static final long gXS;
    private final ContinuousTask gXT;
    private long gXU;
    private long gXV;
    private long gXW;
    private boolean gXX;

    public ContinuousTaskScheduler(ContinuousTask continuousTask0) {
    }

    void Xxxxxxx(long v) {
        this.gXU = v;
        this.gXW = this.gXU;
        this.gXV = this.gXT.getCurrentTime();
        this.set(v);
    }

    void bTS() {
    }

    boolean isSet() {
    }

    void onPause() {
        if(this.gXU != 0x8000000000000000L) {
            this.release();
            this.gXW = this.gXU - (1710882456534L - this.gXV);
        }
    }

    void onResume() {
    }

    void onStop() {
    }

    void release() {
    }

    void set(long v) {
        if(!this.gXX) {
            this.gXT.Xxxxxx(v);
            this.gXX = true;
        }
    }
}

