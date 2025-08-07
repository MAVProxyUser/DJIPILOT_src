package org.bouncycastle.crypto.tls;

public interface TlsPSKIdentity {
    byte[] getPSK();

    byte[] getPSKIdentity();

    void notifyIdentityHint(byte[] arg1);

    void skipIdentityHint();
}

