package org.bouncycastle.pqc.crypto.mceliece;

import java.security.SecureRandom;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator;
import org.bouncycastle.crypto.KeyGenerationParameters;

public class McElieceKeyPairGenerator implements AsymmetricCipherKeyPairGenerator {
    private static final String OID;
    private int fieldPoly;
    private boolean initialized;
    private int m;
    private McElieceKeyGenerationParameters mcElieceParams;
    private int n;
    private SecureRandom random;
    private int t;

    public McElieceKeyPairGenerator() {
        this.initialized = false;
    }

    private AsymmetricCipherKeyPair genKeyPair() {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator
    public AsymmetricCipherKeyPair generateKeyPair() {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricCipherKeyPairGenerator
    public void init(KeyGenerationParameters keyGenerationParameters0) {
    }

    private void initialize(KeyGenerationParameters keyGenerationParameters0) {
    }

    private void initializeDefault() {
    }
}

