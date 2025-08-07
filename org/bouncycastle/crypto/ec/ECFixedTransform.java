package org.bouncycastle.crypto.ec;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.math.ec.ECMultiplier;
import org.bouncycastle.math.ec.ECPoint;

public class ECFixedTransform implements ECPairFactorTransform {
    private BigInteger k;
    private ECPublicKeyParameters key;

    public ECFixedTransform(BigInteger bigInteger0) {
        this.k = bigInteger0;
    }

    protected ECMultiplier createBasePointMultiplier() {
    }

    @Override  // org.bouncycastle.crypto.ec.ECPairFactorTransform
    public BigInteger getTransformValue() {
    }

    @Override  // org.bouncycastle.crypto.ec.ECPairTransform
    public void init(CipherParameters cipherParameters0) {
    }

    @Override  // org.bouncycastle.crypto.ec.ECPairTransform
    public ECPair transform(ECPair eCPair0) {
        ECPublicKeyParameters eCPublicKeyParameters0 = this.key;
        if(eCPublicKeyParameters0 != null) {
            ECDomainParameters eCDomainParameters0 = eCPublicKeyParameters0.getParameters();
            ECMultiplier eCMultiplier0 = this.createBasePointMultiplier();
            BigInteger bigInteger0 = this.k.mod(eCDomainParameters0.getN());
            ECPoint[] arr_eCPoint = new ECPoint[2];
            ECPoint eCPoint0 = eCPair0.getX();
            arr_eCPoint[0] = eCMultiplier0.multiply(eCDomainParameters0.getG(), bigInteger0).add(eCPoint0);
            arr_eCPoint[1] = this.key.getQ().multiply(bigInteger0).add(eCPair0.getY());
            eCDomainParameters0.getCurve().normalizeAll(arr_eCPoint);
            return new ECPair(arr_eCPoint[0], arr_eCPoint[1]);
        }
        throw new IllegalStateException("ECFixedTransform not initialised");
    }
}

