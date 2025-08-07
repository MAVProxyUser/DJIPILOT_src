package org.bouncycastle.operator.jcajce;

import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import org.bouncycastle.operator.AsymmetricKeyWrapper;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.OperatorException;

public class JceKTSKeyWrapper extends AsymmetricKeyWrapper {
    private OperatorHelper helper;
    private final int keySizeInBits;
    private final byte[] partyUInfo;
    private final byte[] partyVInfo;
    private PublicKey publicKey;
    private SecureRandom random;
    private final String symmetricWrappingAlg;

    public JceKTSKeyWrapper(PublicKey publicKey0, String s, int v, byte[] arr_b, byte[] arr_b1) {
    }

    public JceKTSKeyWrapper(X509Certificate x509Certificate0, String s, int v, byte[] arr_b, byte[] arr_b1) {
    }

    @Override  // org.bouncycastle.operator.KeyWrapper
    public byte[] generateWrappedKey(GenericKey genericKey0) throws OperatorException {
    }

    public JceKTSKeyWrapper setProvider(String s) {
    }

    public JceKTSKeyWrapper setProvider(Provider provider0) {
    }

    public JceKTSKeyWrapper setSecureRandom(SecureRandom secureRandom0) {
    }
}

