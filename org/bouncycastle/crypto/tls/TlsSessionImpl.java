package org.bouncycastle.crypto.tls;

class TlsSessionImpl implements TlsSession {
    final byte[] sessionID;
    SessionParameters sessionParameters;

    TlsSessionImpl(byte[] arr_b, SessionParameters sessionParameters0) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsSession
    public SessionParameters exportSessionParameters() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsSession
    public byte[] getSessionID() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsSession
    public void invalidate() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsSession
    public boolean isResumable() {
    }
}

