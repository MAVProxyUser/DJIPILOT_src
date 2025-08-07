package org.bouncycastle.crypto.engines;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.params.ElGamalKeyParameters;
import org.bouncycastle.crypto.params.ElGamalPrivateKeyParameters;
import org.bouncycastle.crypto.params.ElGamalPublicKeyParameters;
import org.bouncycastle.util.BigIntegers;

public class ElGamalEngine implements AsymmetricBlockCipher {
    private static final BigInteger ONE;
    private static final BigInteger TWO;
    private static final BigInteger ZERO;
    private int bitSize;
    private boolean forEncryption;
    private ElGamalKeyParameters key;
    private SecureRandom random;

    static {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricBlockCipher
    public int getInputBlockSize() {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricBlockCipher
    public int getOutputBlockSize() {
        return this.forEncryption ? (this.bitSize + 7) / 8 * 2 : (this.bitSize - 1) / 8;
    }

    @Override  // org.bouncycastle.crypto.AsymmetricBlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricBlockCipher
    public byte[] processBlock(byte[] arr_b, int v, int v1) {
        if(this.key != null) {
            if(v1 <= (this.forEncryption ? (this.bitSize + 6) / 8 : this.getInputBlockSize())) {
                BigInteger bigInteger0 = this.key.getParameters().getP();
                if((this.key instanceof ElGamalPrivateKeyParameters)) {
                    byte[] arr_b1 = new byte[v1 / 2];
                    byte[] arr_b2 = new byte[v1 / 2];
                    System.arraycopy(arr_b, v, arr_b1, 0, arr_b1.length);
                    System.arraycopy(arr_b, v + arr_b1.length, arr_b2, 0, arr_b2.length);
                    BigInteger bigInteger1 = new BigInteger(1, arr_b1);
                    BigInteger bigInteger2 = new BigInteger(1, arr_b2);
                    ElGamalPrivateKeyParameters elGamalPrivateKeyParameters0 = (ElGamalPrivateKeyParameters)this.key;
                    return BigIntegers.asUnsignedByteArray(bigInteger1.modPow(bigInteger0.subtract(ElGamalEngine.ONE).subtract(elGamalPrivateKeyParameters0.getX()), bigInteger0).multiply(bigInteger2).mod(bigInteger0));
                }
                if(v != 0 || v1 != arr_b.length) {
                    byte[] arr_b3 = new byte[v1];
                    System.arraycopy(arr_b, v, arr_b3, 0, v1);
                    arr_b = arr_b3;
                }
                BigInteger bigInteger3 = new BigInteger(1, arr_b);
                if(bigInteger3.compareTo(bigInteger0) < 0) {
                    ElGamalPublicKeyParameters elGamalPublicKeyParameters0 = (ElGamalPublicKeyParameters)this.key;
                    int v2 = bigInteger0.bitLength();
                    BigInteger bigInteger4;
                    for(bigInteger4 = new BigInteger(v2, this.random); (bigInteger4.equals(ElGamalEngine.ZERO)) || bigInteger4.compareTo(bigInteger0.subtract(ElGamalEngine.TWO)) > 0; bigInteger4 = new BigInteger(v2, this.random)) {
                    }
                    byte[] arr_b4 = this.key.getParameters().getG().modPow(bigInteger4, bigInteger0).toByteArray();
                    byte[] arr_b5 = bigInteger3.multiply(elGamalPublicKeyParameters0.getY().modPow(bigInteger4, bigInteger0)).mod(bigInteger0).toByteArray();
                    byte[] arr_b6 = new byte[this.getOutputBlockSize()];
                    if(arr_b4.length > arr_b6.length / 2) {
                        System.arraycopy(arr_b4, 1, arr_b6, arr_b6.length / 2 - (arr_b4.length - 1), arr_b4.length - 1);
                    }
                    else {
                        System.arraycopy(arr_b4, 0, arr_b6, arr_b6.length / 2 - arr_b4.length, arr_b4.length);
                    }
                    if(arr_b5.length > arr_b6.length / 2) {
                        System.arraycopy(arr_b5, 1, arr_b6, arr_b6.length - (arr_b5.length - 1), arr_b5.length - 1);
                        return arr_b6;
                    }
                    System.arraycopy(arr_b5, 0, arr_b6, arr_b6.length - arr_b5.length, arr_b5.length);
                    return arr_b6;
                }
                throw new DataLengthException("input too large for ElGamal cipher.\n");
            }
            throw new DataLengthException("input too large for ElGamal cipher.\n");
        }
        throw new IllegalStateException("ElGamal engine not initialised");
    }
}

