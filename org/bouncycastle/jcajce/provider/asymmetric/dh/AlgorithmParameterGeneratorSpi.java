package org.bouncycastle.jcajce.provider.asymmetric.dh;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.DHGenParameterSpec;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseAlgorithmParameterGeneratorSpi;

public class AlgorithmParameterGeneratorSpi extends BaseAlgorithmParameterGeneratorSpi {
    private int l;
    protected SecureRandom random;
    protected int strength;

    public AlgorithmParameterGeneratorSpi() {
        this.strength = 0x800;
        this.l = 0;
    }

    @Override
    protected AlgorithmParameters engineGenerateParameters() {
    }

    @Override
    protected void engineInit(int v, SecureRandom secureRandom0) {
    }

    @Override
    protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec0, SecureRandom secureRandom0) throws InvalidAlgorithmParameterException {
        if((algorithmParameterSpec0 instanceof DHGenParameterSpec)) {
            this.strength = ((DHGenParameterSpec)algorithmParameterSpec0).getPrimeSize();
            this.l = ((DHGenParameterSpec)algorithmParameterSpec0).getExponentSize();
            this.random = secureRandom0;
            return;
        }
        throw new InvalidAlgorithmParameterException("DH parameter generator requires a DHGenParameterSpec for initialisation");
    }
}

