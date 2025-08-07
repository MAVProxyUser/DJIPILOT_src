package org.bouncycastle.crypto.tls;

public class BasicTlsPSKIdentity implements TlsPSKIdentity {
    protected byte[] identity;
    protected byte[] psk;

    public BasicTlsPSKIdentity(String s, byte[] arr_b) {
    }

    public BasicTlsPSKIdentity(byte[] arr_b, byte[] arr_b1) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsPSKIdentity
    public byte[] getPSK() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsPSKIdentity
    public byte[] getPSKIdentity() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsPSKIdentity
    public void notifyIdentityHint(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsPSKIdentity
    public void skipIdentityHint() {
    }
}

