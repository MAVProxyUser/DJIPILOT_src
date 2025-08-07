package org.bouncycastle.operator.jcajce;

import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.OperatorException;
import org.bouncycastle.operator.SymmetricKeyWrapper;

public class JceSymmetricKeyWrapper extends SymmetricKeyWrapper {
    private OperatorHelper helper;
    private SecureRandom random;
    private SecretKey wrappingKey;

    public JceSymmetricKeyWrapper(SecretKey secretKey0) {
    }

    static AlgorithmIdentifier determineKeyEncAlg(String s, int v) {
    }

    private static AlgorithmIdentifier determineKeyEncAlg(SecretKey secretKey0) {
    }

    @Override  // org.bouncycastle.operator.KeyWrapper
    public byte[] generateWrappedKey(GenericKey genericKey0) throws OperatorException {
    }

    public JceSymmetricKeyWrapper setProvider(String s) {
    }

    public JceSymmetricKeyWrapper setProvider(Provider provider0) {
    }

    public JceSymmetricKeyWrapper setSecureRandom(SecureRandom secureRandom0) {
    }
}

