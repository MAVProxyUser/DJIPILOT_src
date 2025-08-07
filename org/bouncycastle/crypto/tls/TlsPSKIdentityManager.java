package org.bouncycastle.crypto.tls;

public interface TlsPSKIdentityManager {
    byte[] getHint();

    byte[] getPSK(byte[] arg1);
}

