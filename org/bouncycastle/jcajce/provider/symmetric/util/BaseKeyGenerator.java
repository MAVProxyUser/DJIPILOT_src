package org.bouncycastle.jcajce.provider.symmetric.util;

import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.KeyGeneratorSpi;
import javax.crypto.SecretKey;
import org.bouncycastle.crypto.CipherKeyGenerator;

public class BaseKeyGenerator extends KeyGeneratorSpi {
    protected String algName;
    protected int defaultKeySize;
    protected CipherKeyGenerator engine;
    protected int keySize;
    protected boolean uninitialised;

    protected BaseKeyGenerator(String s, int v, CipherKeyGenerator cipherKeyGenerator0) {
    }

    @Override  // javax.crypto.KeyGeneratorSpi
    protected SecretKey engineGenerateKey() {
    }

    @Override  // javax.crypto.KeyGeneratorSpi
    protected void engineInit(int v, SecureRandom secureRandom0) {
    }

    @Override  // javax.crypto.KeyGeneratorSpi
    protected void engineInit(SecureRandom secureRandom0) {
    }

    @Override  // javax.crypto.KeyGeneratorSpi
    protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidAlgorithmParameterException {
    }
}

