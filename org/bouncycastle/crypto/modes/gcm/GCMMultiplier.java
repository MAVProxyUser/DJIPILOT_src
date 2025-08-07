package org.bouncycastle.crypto.modes.gcm;

public interface GCMMultiplier {
    void init(byte[] arg1);

    void multiplyH(byte[] arg1);
}

