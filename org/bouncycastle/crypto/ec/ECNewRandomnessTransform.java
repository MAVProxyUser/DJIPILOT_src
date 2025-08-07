package org.bouncycastle.crypto.ec;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.math.ec.ECMultiplier;

public class ECNewRandomnessTransform implements ECPairFactorTransform {
    private ECPublicKeyParameters key;
    private BigInteger lastK;
    private SecureRandom random;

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
    }
}

