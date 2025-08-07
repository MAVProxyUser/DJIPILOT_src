package org.bouncycastle.jcajce.provider.asymmetric.util;

import java.security.NoSuchAlgorithmException;
import java.util.Hashtable;
import java.util.Map;
import javax.crypto.KeyAgreementSpi;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import org.bouncycastle.crypto.DerivationFunction;
import org.bouncycastle.util.Strings;

public abstract class BaseAgreementSpi extends KeyAgreementSpi {
    private static final Map defaultOids;
    private static final Hashtable des;
    private final String kaAlgorithm;
    private final DerivationFunction kdf;
    private static final Map keySizes;
    private static final Map nameTable;
    private static final Hashtable oids;
    protected byte[] ukmParameters;

    static {
    }

    public BaseAgreementSpi(String s, DerivationFunction derivationFunction0) {
        this.kaAlgorithm = s;
        this.kdf = derivationFunction0;
    }

    protected abstract byte[] calcSecret();

    @Override  // javax.crypto.KeyAgreementSpi
    protected int engineGenerateSecret(byte[] arr_b, int v) throws IllegalStateException, ShortBufferException {
    }

    @Override  // javax.crypto.KeyAgreementSpi
    protected SecretKey engineGenerateSecret(String s) throws NoSuchAlgorithmException {
    }

    @Override  // javax.crypto.KeyAgreementSpi
    protected byte[] engineGenerateSecret() throws IllegalStateException {
    }

    protected static String getAlgorithm(String s) {
    }

    protected static int getKeySize(String s) {
        if(s.indexOf(91) > 0) {
            return Integer.parseInt(s.substring(s.indexOf(91) + 1, s.indexOf(93)));
        }
        String s1 = Strings.toUpperCase(s);
        return BaseAgreementSpi.keySizes.containsKey(s1) ? ((int)(((Integer)BaseAgreementSpi.keySizes.get(s1)))) : -1;
    }

    protected static byte[] trimZeroes(byte[] arr_b) {
    }
}

