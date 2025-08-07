package com.google.zxing.aztec.encoder;

import com.google.zxing.common.BitArray;

final class State {
    static final State INITIAL_STATE;
    private final int binaryShiftByteCount;
    private final int bitCount;
    private final int mode;
    private final Token token;

    static {
    }

    private State(Token token0, int v, int v1, int v2) {
        this.token = token0;
        this.mode = v;
        this.binaryShiftByteCount = v1;
        this.bitCount = v2;
    }

    State addBinaryShiftChar(int v) {
    }

    State endBinaryShift(int v) {
    }

    int getBinaryShiftByteCount() {
    }

    int getBitCount() {
    }

    int getMode() {
    }

    Token getToken() {
    }

    boolean isBetterThanOrEqualTo(State state0) {
    }

    State latchAndAppend(int v, int v1) {
    }

    State shiftAndAppend(int v, int v1) {
    }

    BitArray toBitArray(byte[] arr_b) {
    }

    @Override
    public String toString() {
    }
}

