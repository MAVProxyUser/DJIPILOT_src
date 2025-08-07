package org.bouncycastle.pqc.jcajce.provider.mceliece;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.pqc.crypto.mceliece.McElieceCCA2KeyGenerationParameters;
import org.bouncycastle.pqc.crypto.mceliece.McElieceCCA2KeyPairGenerator;
import org.bouncycastle.pqc.crypto.mceliece.McElieceCCA2Parameters;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;

public class McElieceCCA2KeyPairGeneratorSpi extends KeyPairGenerator {
    private McElieceCCA2KeyPairGenerator kpg;

    public McElieceCCA2KeyPairGeneratorSpi() {
        super("McEliece-CCA2");
    }

    @Override
    public KeyPair generateKeyPair() {
    }

    @Override
    public void initialize(int v, SecureRandom secureRandom0) {
    }

    @Override
    public void initialize(AlgorithmParameterSpec algorithmParameterSpec0) throws InvalidAlgorithmParameterException {
        this.kpg = new McElieceCCA2KeyPairGenerator();
        super.initialize(algorithmParameterSpec0);
        McElieceCCA2KeyGenParameterSpec mcElieceCCA2KeyGenParameterSpec0 = (McElieceCCA2KeyGenParameterSpec)algorithmParameterSpec0;
        McElieceCCA2KeyGenerationParameters mcElieceCCA2KeyGenerationParameters0 = new McElieceCCA2KeyGenerationParameters(new SecureRandom(), new McElieceCCA2Parameters(mcElieceCCA2KeyGenParameterSpec0.getM(), mcElieceCCA2KeyGenParameterSpec0.getT(), "SHA-256"));
        this.kpg.init(mcElieceCCA2KeyGenerationParameters0);
    }
}

