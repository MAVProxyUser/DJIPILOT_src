package org.bouncycastle.jcajce.provider.asymmetric.ec;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Hashtable;
import org.bouncycastle.crypto.generators.ECKeyPairGenerator;
import org.bouncycastle.crypto.params.ECKeyGenerationParameters;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jce.spec.ECNamedCurveSpec;
import org.bouncycastle.jce.spec.ECParameterSpec;

public abstract class KeyPairGeneratorSpi extends KeyPairGenerator {
    public static class EC extends KeyPairGeneratorSpi {
        String algorithm;
        int certainty;
        ProviderConfiguration configuration;
        private static Hashtable ecParameters;
        Object ecParams;
        ECKeyPairGenerator engine;
        boolean initialised;
        ECKeyGenerationParameters param;
        SecureRandom random;
        int strength;

        static {
        }

        public EC() {
        }

        public EC(String s, ProviderConfiguration providerConfiguration0) {
        }

        protected ECKeyGenerationParameters createKeyGenParamsBC(ECParameterSpec eCParameterSpec0, SecureRandom secureRandom0) {
        }

        protected ECKeyGenerationParameters createKeyGenParamsJCE(java.security.spec.ECParameterSpec eCParameterSpec0, SecureRandom secureRandom0) {
        }

        protected ECNamedCurveSpec createNamedCurveSpec(String s) throws InvalidAlgorithmParameterException {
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

        protected void initializeNamedCurve(String s, SecureRandom secureRandom0) throws InvalidAlgorithmParameterException {
            ECNamedCurveSpec eCNamedCurveSpec0 = this.createNamedCurveSpec(s);
            this.ecParams = eCNamedCurveSpec0;
            this.param = this.createKeyGenParamsJCE(eCNamedCurveSpec0, secureRandom0);
        }
    }

    public static class ECDH extends EC {
    }

    public static class ECDHC extends EC {
    }

    public static class ECDSA extends EC {
    }

    public static class ECMQV extends EC {
    }

    public KeyPairGeneratorSpi(String s) {
    }
}

