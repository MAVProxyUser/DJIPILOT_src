package org.bouncycastle.crypto.ec;

import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.math.ec.ECMultiplier;

public class ECNewPublicKeyTransform implements ECPairTransform {
    private ECPublicKeyParameters key;
    private SecureRandom random;

    protected ECMultiplier createBasePointMultiplier() {
    }

    @Override  // org.bouncycastle.crypto.ec.ECPairTransform
    public void init(CipherParameters cipherParameters0) {
    }

    @Override  // org.bouncycastle.crypto.ec.ECPairTransform
    public ECPair transform(ECPair eCPair0) {
    }
}

