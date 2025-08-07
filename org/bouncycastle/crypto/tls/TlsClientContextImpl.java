package org.bouncycastle.crypto.tls;

import java.security.SecureRandom;

class TlsClientContextImpl extends AbstractTlsContext implements TlsClientContext {
    TlsClientContextImpl(SecureRandom secureRandom0, SecurityParameters securityParameters0) {
        super(secureRandom0, securityParameters0);
    }

    @Override  // org.bouncycastle.crypto.tls.TlsContext
    public boolean isServer() {
        return false;
    }
}

