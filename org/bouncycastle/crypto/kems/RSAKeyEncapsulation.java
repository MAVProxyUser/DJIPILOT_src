package org.bouncycastle.crypto.kems;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DerivationFunction;
import org.bouncycastle.crypto.KeyEncapsulation;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.RSAKeyParameters;

public class RSAKeyEncapsulation implements KeyEncapsulation {
    private static final BigInteger ONE;
    private static final BigInteger ZERO;
    private DerivationFunction kdf;
    private RSAKeyParameters key;
    private SecureRandom rnd;

    static {
        RSAKeyEncapsulation.ZERO = BigInteger.valueOf(0L);
        RSAKeyEncapsulation.ONE = BigInteger.valueOf(1L);
    }

    public RSAKeyEncapsulation(DerivationFunction derivationFunction0, SecureRandom secureRandom0) {
    }

    public CipherParameters decrypt(byte[] arr_b, int v) {
        return this.decrypt(arr_b, 0, arr_b.length, v);
    }

    @Override  // org.bouncycastle.crypto.KeyEncapsulation
    public CipherParameters decrypt(byte[] arr_b, int v, int v1, int v2) throws IllegalArgumentException {
        if(this.key.isPrivate()) {
            BigInteger bigInteger0 = this.key.getModulus();
            BigInteger bigInteger1 = this.key.getExponent();
            byte[] arr_b1 = new byte[v1];
            System.arraycopy(arr_b, v, arr_b1, 0, arr_b1.length);
            return this.generateKey(bigInteger0, new BigInteger(1, arr_b1).modPow(bigInteger1, bigInteger0), v2);
        }
        throw new IllegalArgumentException("Private key required for decryption");
    }

    public CipherParameters encrypt(byte[] arr_b, int v) {
        return this.encrypt(arr_b, 0, v);
    }

    @Override  // org.bouncycastle.crypto.KeyEncapsulation
    public CipherParameters encrypt(byte[] arr_b, int v, int v1) throws IllegalArgumentException {
    }

    protected KeyParameter generateKey(BigInteger bigInteger0, BigInteger bigInteger1, int v) {
    }

    @Override  // org.bouncycastle.crypto.KeyEncapsulation
    public void init(CipherParameters cipherParameters0) throws IllegalArgumentException {
        if((cipherParameters0 instanceof RSAKeyParameters)) {
            this.key = (RSAKeyParameters)cipherParameters0;
            return;
        }
        throw new IllegalArgumentException("RSA key required");
    }
}

