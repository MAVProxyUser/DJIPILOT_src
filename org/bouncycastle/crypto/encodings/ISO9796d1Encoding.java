package org.bouncycastle.crypto.encodings;

import java.math.BigInteger;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.crypto.params.RSAKeyParameters;

public class ISO9796d1Encoding implements AsymmetricBlockCipher {
    private static final BigInteger SIX;
    private static final BigInteger SIXTEEN;
    private int bitSize;
    private AsymmetricBlockCipher engine;
    private boolean forEncryption;
    private static byte[] inverse;
    private BigInteger modulus;
    private int padBits;
    private static byte[] shadows;

    static {
    }

    public ISO9796d1Encoding(AsymmetricBlockCipher asymmetricBlockCipher0) {
    }

    private static byte[] convertOutputDecryptOnly(BigInteger bigInteger0) {
    }

    private byte[] decodeBlock(byte[] arr_b, int v, int v1) throws InvalidCipherTextException {
    }

    private byte[] encodeBlock(byte[] arr_b, int v, int v1) throws InvalidCipherTextException {
        int v2 = this.bitSize;
        byte[] arr_b1 = new byte[(v2 + 7) / 8];
        int v3 = this.padBits + 1;
        int v4 = (v2 + 13) / 16;
        for(int v5 = 0; v5 < v4; v5 += v1) {
            if(v5 > v4 - v1) {
                int v6 = v4 - v5;
                System.arraycopy(arr_b, v + v1 - v6, arr_b1, arr_b1.length - v4, v6);
            }
            else {
                System.arraycopy(arr_b, v, arr_b1, arr_b1.length - (v5 + v1), v1);
            }
        }
        for(int v7 = arr_b1.length - v4 * 2; v7 != arr_b1.length; v7 += 2) {
            byte b = arr_b1[arr_b1.length - v4 + v7 / 2];
            arr_b1[v7] = (byte)(ISO9796d1Encoding.shadows[b & 15] | ISO9796d1Encoding.shadows[(b & 0xFF) >>> 4] << 4);
            arr_b1[v7 + 1] = b;
        }
        int v8 = arr_b1.length - v1 * 2;
        arr_b1[v8] = (byte)(arr_b1[v8] ^ v3);
        arr_b1[arr_b1.length - 1] = (byte)(arr_b1[arr_b1.length - 1] << 4 | 6);
        int v9 = 8 - (this.bitSize - 1) % 8;
        if(v9 != 8) {
            arr_b1[0] = (byte)(arr_b1[0] & 0xFF >>> v9);
            arr_b1[0] = (byte)(0x80 >>> v9 | arr_b1[0]);
            return this.engine.processBlock(arr_b1, 0, arr_b1.length);
        }
        arr_b1[0] = 0;
        arr_b1[1] = (byte)(arr_b1[1] | 0x80);
        return this.engine.processBlock(arr_b1, 1, arr_b1.length - 1);
    }

    @Override  // org.bouncycastle.crypto.AsymmetricBlockCipher
    public int getInputBlockSize() {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricBlockCipher
    public int getOutputBlockSize() {
    }

    public int getPadBits() {
        return this.padBits;
    }

    public AsymmetricBlockCipher getUnderlyingCipher() {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricBlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) {
        RSAKeyParameters rSAKeyParameters0 = (cipherParameters0 instanceof ParametersWithRandom) ? ((RSAKeyParameters)((ParametersWithRandom)cipherParameters0).getParameters()) : ((RSAKeyParameters)cipherParameters0);
        this.engine.init(z, cipherParameters0);
        this.modulus = rSAKeyParameters0.getModulus();
        this.bitSize = this.modulus.bitLength();
        this.forEncryption = z;
    }

    @Override  // org.bouncycastle.crypto.AsymmetricBlockCipher
    public byte[] processBlock(byte[] arr_b, int v, int v1) throws InvalidCipherTextException {
    }

    public void setPadBits(int v) {
    }
}

