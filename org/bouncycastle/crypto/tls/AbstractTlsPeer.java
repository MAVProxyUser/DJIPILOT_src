package org.bouncycastle.crypto.tls;

import java.io.IOException;

public abstract class AbstractTlsPeer implements TlsPeer {
    @Override  // org.bouncycastle.crypto.tls.TlsPeer
    public void notifyAlertRaised(short v, short v1, String s, Throwable throwable0) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsPeer
    public void notifyAlertReceived(short v, short v1) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsPeer
    public void notifyHandshakeComplete() throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsPeer
    public void notifySecureRenegotiation(boolean z) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsPeer
    public boolean shouldUseGMTUnixTime() {
    }
}

