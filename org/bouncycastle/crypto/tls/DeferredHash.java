package org.bouncycastle.crypto.tls;

import java.util.Hashtable;
import org.bouncycastle.crypto.Digest;

class DeferredHash implements TlsHandshakeHash {
    protected static final int BUFFERING_HASH_LIMIT;
    private DigestInputBuffer buf;
    protected TlsContext context;
    private Hashtable hashes;
    private Short prfHashAlgorithm;

    DeferredHash() {
    }

    private DeferredHash(Short short0, Digest digest0) {
        this.buf = null;
        this.hashes = new Hashtable();
        this.prfHashAlgorithm = short0;
        this.hashes.put(short0, digest0);
    }

    protected void checkStopBuffering() {
    }

    protected void checkTrackingHash(Short short0) {
        if(!this.hashes.containsKey(short0)) {
            this.hashes.put(short0, TlsUtils.createHash(short0.shortValue()));
        }
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsHandshakeHash
    public Digest forkPRFHash() {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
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

