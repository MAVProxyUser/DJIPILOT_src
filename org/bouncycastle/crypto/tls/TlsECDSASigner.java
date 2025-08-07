package org.bouncycastle.crypto.tls;

import org.bouncycastle.crypto.DSA;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.signers.ECDSASigner;
import org.bouncycastle.crypto.signers.HMacDSAKCalculator;

public class TlsECDSASigner extends TlsDSASigner {
    @Override  // org.bouncycastle.crypto.tls.TlsDSASigner
    protected DSA createDSAImpl(short v) {
        return new ECDSASigner(new HMacDSAKCalculator(TlsUtils.createHash(v)));
    }

    @Override  // org.bouncycastle.crypto.tls.TlsDSASigner
    protected short getSignatureAlgorithm() {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsSigner
    public boolean isValidPublicKey(AsymmetricKeyParameter asymmetricKeyParameter0) {
    }
}

