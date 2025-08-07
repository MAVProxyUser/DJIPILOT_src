package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.crypto.generators.RSAKeyPairGenerator;
import org.bouncycastle.crypto.params.RSAKeyGenerationParameters;

public class KeyPairGeneratorSpi extends KeyPairGenerator {
    static final BigInteger defaultPublicExponent;
    RSAKeyPairGenerator engine;
    RSAKeyGenerationParameters param;

    static {
    }

    public KeyPairGeneratorSpi() {
    }

    public KeyPairGeneratorSpi(String s) {
        super(s);
    }

    @Override
    public KeyPair generateKeyPair() {
    }

    @Override
    public void initialize(int v, SecureRandom secureRandom0) {
    }

    @Override
    public void initialize(AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidAlgorithmParameterException {
    }
}

