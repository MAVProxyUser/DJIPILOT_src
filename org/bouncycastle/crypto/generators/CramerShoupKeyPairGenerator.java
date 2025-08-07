package org.bouncycastle.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator;
import org.bouncycastle.crypto.KeyGenerationParameters;
import org.bouncycastle.crypto.params.CramerShoupKeyGenerationParameters;
import org.bouncycastle.crypto.params.CramerShoupParameters;
import org.bouncycastle.crypto.params.CramerShoupPrivateKeyParameters;
import org.bouncycastle.crypto.params.CramerShoupPublicKeyParameters;

public class CramerShoupKeyPairGenerator implements AsymmetricCipherKeyPairGenerator {
    private static final BigInteger ONE;
    private CramerShoupKeyGenerationParameters param;

    static {
    }

    private CramerShoupPublicKeyParameters calculatePublicKey(CramerShoupParameters cramerShoupParameters0, CramerShoupPrivateKeyParameters cramerShoupPrivateKeyParameters0) {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator
    public AsymmetricCipherKeyPair generateKeyPair() {
    }

    private CramerShoupPrivateKeyParameters generatePrivateKey(SecureRandom secureRandom0, CramerShoupParameters cramerShoupParameters0) {
        BigInteger bigInteger0 = cramerShoupParameters0.getP();
        return new CramerShoupPrivateKeyParameters(cramerShoupParameters0, this.generateRandomElement(bigInteger0, secureRandom0), this.generateRandomElement(bigInteger0, secureRandom0), this.generateRandomElement(bigInteger0, secureRandom0), this.generateRandomElement(bigInteger0, secureRandom0), this.generateRandomElement(bigInteger0, secureRandom0));
    }

    private BigInteger generateRandomElement(BigInteger bigInteger0, SecureRandom secureRandom0) {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator
    public void init(KeyGenerationParameters keyGenerationParameters0) {
        this.param = (CramerShoupKeyGenerationParameters)keyGenerationParameters0;
    }
}

