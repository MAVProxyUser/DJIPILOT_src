package com.google.android.exoplayer.extractor.ts;

import com.google.android.exoplayer.util.Assertions;

final class NalUnitTargetBuffer {
    private boolean isCompleted;
    private boolean isFilling;
    public byte[] nalData;
    public int nalLength;
    private final int targetType;

    public NalUnitTargetBuffer(int v, int v1) {
    }

    public void appendToNalUnit(byte[] arr_b, int v, int v1) {
    }

    public boolean endNalUnit(int v) {
        if(!this.isFilling) {
            return false;
        }
        this.nalLength -= v;
        this.isFilling = false;
        this.isCompleted = true;
        return true;
    }

    public boolean isCompleted() {
    }

    public void reset() {
    }

    public void startNalUnit(int v) {
        boolean z = true;
        Assertions.checkState(((boolean)(this.isFilling ^ 1)));
        if(v != this.targetType) {
            z = false;
        }
        this.isFilling = z;
        if(this.isFilling) {
            this.nalLength = 3;
            this.isCompleted = false;
        }
    }
}

