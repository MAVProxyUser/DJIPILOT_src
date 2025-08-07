package org.bouncycastle.pqc.jcajce.provider.mceliece;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.crypto.AsymmetricCipherKeyPair;
import org.bouncycastle.pqc.crypto.mceliece.McElieceKeyPairGenerator;
import org.bouncycastle.pqc.crypto.mceliece.McEliecePrivateKeyParameters;
import org.bouncycastle.pqc.crypto.mceliece.McEliecePublicKeyParameters;

public class McElieceKeyPairGeneratorSpi extends KeyPairGenerator {
    McElieceKeyPairGenerator kpg;

    @Override
    public KeyPair generateKeyPair() {
        AsymmetricCipherKeyPair asymmetricCipherKeyPair0 = this.kpg.generateKeyPair();
        return new KeyPair(new BCMcEliecePublicKey(((McEliecePublicKeyParameters)asymmetricCipherKeyPair0.getPublic())), new BCMcEliecePrivateKey(((McEliecePrivateKeyParameters)asymmetricCipherKeyPair0.getPrivate())));
    }

    @Override
    public void initialize(int v, SecureRandom secureRandom0) {
    }

    @Override
    public void initialize(AlgorithmParameterSpec algorithmParameterSpec0) throws InvalidAlgorithmParameterException {
    }
}

