package org.bouncycastle.crypto.agreement;

import java.math.BigInteger;
import org.bouncycastle.crypto.BasicAgreement;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.math.ec.ECPoint;

public class ECDHCBasicAgreement implements BasicAgreement {
    ECPrivateKeyParameters key;

    @Override  // org.bouncycastle.crypto.BasicAgreement
    public BigInteger calculateAgreement(CipherParameters cipherParameters0) {
        ECDomainParameters eCDomainParameters0 = ((ECPublicKeyParameters)cipherParameters0).getParameters();
        if(eCDomainParameters0.equals(this.key.getParameters())) {
            ECPoint eCPoint0 = ((ECPublicKeyParameters)cipherParameters0).getQ().multiply(eCDomainParameters0.getH().multiply(this.key.getD()).mod(eCDomainParameters0.getN())).normalize();
            if(!eCPoint0.isInfinity()) {
                return eCPoint0.getAffineXCoord().toBigInteger();
            }
            throw new IllegalStateException("Infinity is not a valid agreement value for ECDHC");
        }
        throw new IllegalStateException("ECDHC public key has wrong domain parameters");
    }

    @Override  // org.bouncycastle.crypto.BasicAgreement
    public int getFieldSize() {
    }

    @Override  // org.bouncycastle.crypto.BasicAgreement
    public void init(CipherParameters cipherParameters0) {
    }
}

