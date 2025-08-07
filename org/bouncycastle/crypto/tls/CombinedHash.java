package org.bouncycastle.crypto.tls;

import org.bouncycastle.crypto.Digest;

class CombinedHash implements TlsHandshakeHash {
    protected TlsContext context;
    protected Digest md5;
    protected Digest sha1;

    CombinedHash() {
    }

    CombinedHash(CombinedHash combinedHash0) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsHandshakeHash
    public Digest forkPRFHash() {
        return new CombinedHash(this);
    }

    @Override  // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return this.md5.getDigestSize() + this.sha1.getDigestSize();
    }

    @Override  // org.bouncycastle.crypto.tls.TlsHandshakeHash
    public byte[] getFinalHash(short v) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsHandshakeHash
    public void init(TlsContext tlsContext0) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsHandshakeHash
    public TlsHandshakeHash notifyPRFDetermined() {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void reset() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsHandshakeHash
    public void sealHashAlgorithms() {
    }

    protected void ssl3Complete(Digest digest0, byte[] arr_b, byte[] arr_b1, int v) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsHandshakeHash
    public TlsHandshakeHash stopTracking() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsHandshakeHash
    public void trackHashAlgorithm(short v) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void update(byte b) {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public void update(byte[] arr_b, int v, int v1) {
    }
}

