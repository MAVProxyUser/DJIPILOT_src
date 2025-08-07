package com.dji.industry.pilot.playback.data.model;

public class ProgressModel {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class State extends Enum {
        public static final enum State EXECUTING;
        public static final enum State IDLE;
        public static final enum State SUCCESS;
        private static final State[] gfh;

        static {
        }

        private State(String s, int v) {
            super(s, v);
        }

        public static State valueOf(String s) {
            return (State)Enum.valueOf(State.class, s);
        }

        public static State[] values() {
        }
    }

    private long gfb;
    private long gfc;
    private long gfd;
    private State gfe;
    private Object gff;
    private int gfg;
    private boolean mHighQualityPreviewDownload;
    private int mIndex;

    public void QQOOOOOOO(long v) {
    }

    public void QQOOOOOOOO(long v) {
        this.gfc = v;
    }

    public void Uuuuuuuuuuuu(long v) {
        this.gfd = v;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(State progressModel$State0) {
        this.gfe = progressModel$State0;
    }

    public long apq() {
    }

    public State bAb() {
    }

    public long bAc() {
    }

    public boolean bAd() {
    }

    public ProgressModel bAe() {
        ProgressModel progressModel0 = new ProgressModel();
        progressModel0.gfb = this.gfb;
        progressModel0.gfc = this.gfc;
        progressModel0.gfd = this.gfd;
        progressModel0.gfe = this.gfe;
        progressModel0.gff = this.gff;
        progressModel0.gfg = this.gfg;
        progressModel0.mIndex = this.mIndex;
        progressModel0.mHighQualityPreviewDownload = this.mHighQualityPreviewDownload;
        return progressModel0;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    public int getFileNum() {
    }

    public int getIndex() {
    }

    public Object getResult() {
    }

    public long getTotal() {
        return this.gfc;
    }

    public void setHighQualityPreviewDownload(boolean z) {
    }

    public void setIndex(int v) {
    }

    public void setResult(Object object0) {
    }

    @Override
    public String toString() {
    }

    public void uW(int v) {
    }
}

