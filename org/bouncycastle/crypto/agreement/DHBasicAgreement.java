package org.bouncycastle.crypto.agreement;

import java.math.BigInteger;
import org.bouncycastle.crypto.BasicAgreement;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.DHParameters;
import org.bouncycastle.crypto.params.DHPrivateKeyParameters;

public class DHBasicAgreement implements BasicAgreement {
    private static final BigInteger ONE;
    private DHParameters dhParams;
    private DHPrivateKeyParameters key;

    static {
    }

    @Override  // org.bouncycastle.crypto.BasicAgreement
    public BigInteger calculateAgreement(CipherParameters cipherParameters0) {
    }

    @Override  // org.bouncycastle.crypto.BasicAgreement
    public int getFieldSize() {
        return (this.key.getParameters().getP().bitLength() + 7) / 8;
    }

    @Override  // org.bouncycastle.crypto.BasicAgreement
    public void init(CipherParameters cipherParameters0) {
    }
}

