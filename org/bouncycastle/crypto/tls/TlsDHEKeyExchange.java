package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;
import org.bouncycastle.crypto.Signer;
import org.bouncycastle.crypto.params.DHParameters;

public class TlsDHEKeyExchange extends TlsDHKeyExchange {
    protected TlsSignerCredentials serverCredentials;

    public TlsDHEKeyExchange(int v, Vector vector0, DHParameters dHParameters0) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsDHKeyExchange
    public byte[] generateServerKeyExchange() throws IOException {
    }

    protected Signer initVerifyer(TlsSigner tlsSigner0, SignatureAndHashAlgorithm signatureAndHashAlgorithm0, SecurityParameters securityParameters0) {
    }

    @Override  // org.bouncycastle.crypto.tls.AbstractTlsKeyExchange
    public void processServerCredentials(TlsCredentials tlsCredentials0) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsDHKeyExchange
    public void processServerKeyExchange(InputStream inputStream0) throws IOException {
    }
}

