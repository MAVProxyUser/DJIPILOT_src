package org.bouncycastle.crypto.agreement;

import java.math.BigInteger;
import org.bouncycastle.crypto.BasicAgreement;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.crypto.params.MQVPrivateParameters;
import org.bouncycastle.math.ec.ECPoint;

public class ECMQVBasicAgreement implements BasicAgreement {
    MQVPrivateParameters privParams;

    @Override  // org.bouncycastle.crypto.BasicAgreement
    public BigInteger calculateAgreement(CipherParameters cipherParameters0) {
    }

    private ECPoint calculateMqvAgreement(ECDomainParameters eCDomainParameters0, ECPrivateKeyParameters eCPrivateKeyParameters0, ECPrivateKeyParameters eCPrivateKeyParameters1, ECPublicKeyParameters eCPublicKeyParameters0, ECPublicKeyParameters eCPublicKeyParameters1, ECPublicKeyParameters eCPublicKeyParameters2) {
    }

    @Override  // org.bouncycastle.crypto.BasicAgreement
    public int getFieldSize() {
    }

    @Override  // org.bouncycastle.crypto.BasicAgreement
    public void init(CipherParameters cipherParameters0) {
    }
}

