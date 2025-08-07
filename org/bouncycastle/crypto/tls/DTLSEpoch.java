package org.bouncycastle.crypto.tls;

class DTLSEpoch {
    private final TlsCipher cipher;
    private final int epoch;
    private final DTLSReplayWindow replayWindow;
    private long sequenceNumber;

    DTLSEpoch(int v, TlsCipher tlsCipher0) {
    }

    long allocateSequenceNumber() {
    }

    TlsCipher getCipher() {
    }

    int getEpoch() {
    }

    DTLSReplayWindow getReplayWindow() {
    }

    long getSequenceNumber() {
        return this.sequenceNumber;
    }
}

