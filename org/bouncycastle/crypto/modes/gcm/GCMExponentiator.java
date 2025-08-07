package org.bouncycastle.crypto.modes.gcm;

public interface GCMExponentiator {
    void exponentiateX(long arg1, byte[] arg2);

    void init(byte[] arg1);
}

