package org.bouncycastle.pqc.crypto.xmss;

import java.security.SecureRandom;

public final class NullPRNG extends SecureRandom {
    private static final long serialVersionUID;

    @Override
    public void nextBytes(byte[] arr_b) {
    }
}

