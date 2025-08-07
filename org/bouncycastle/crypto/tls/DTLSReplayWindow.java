package org.bouncycastle.crypto.tls;

class DTLSReplayWindow {
    private static final long VALID_SEQ_MASK;
    private static final long WINDOW_SIZE;
    private long bitmap;
    private long latestConfirmedSeq;

    void reportAuthenticated(long v) {
    }

    void reset() {
    }

    boolean shouldDiscard(long v) {
    }
}

