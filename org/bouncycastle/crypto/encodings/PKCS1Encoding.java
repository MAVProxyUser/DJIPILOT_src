package org.bouncycastle.crypto.encodings;

import java.security.PrivilegedAction;
import java.security.SecureRandom;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.InvalidCipherTextException;

public class PKCS1Encoding implements AsymmetricBlockCipher {
    private static final int HEADER_LENGTH;
    public static final String NOT_STRICT_LENGTH_ENABLED_PROPERTY;
    public static final String STRICT_LENGTH_ENABLED_PROPERTY;
    private byte[] blockBuffer;
    private AsymmetricBlockCipher engine;
    private byte[] fallback;
    private boolean forEncryption;
    private boolean forPrivateKey;
    private int pLen;
    private SecureRandom random;
    private boolean useStrictLength;

    public PKCS1Encoding(AsymmetricBlockCipher asymmetricBlockCipher0) {
    }

    public PKCS1Encoding(AsymmetricBlockCipher asymmetricBlockCipher0, int v) {
    }

    public PKCS1Encoding(AsymmetricBlockCipher asymmetricBlockCipher0, byte[] arr_b) {
        this.pLen = -1;
        this.fallback = null;
        this.engine = asymmetricBlockCipher0;
        this.useStrictLength = this.useStrict();
        this.fallback = arr_b;
        this.pLen = arr_b.length;
    }

    private static int checkPkcs1Encoding(byte[] arr_b, int v) {
    }

    private byte[] decodeBlock(byte[] arr_b, int v, int v1) throws InvalidCipherTextException {
    }

    private byte[] decodeBlockOrRandom(byte[] arr_b, int v, int v1) throws InvalidCipherTextException {
    }

    private byte[] encodeBlock(byte[] arr_b, int v, int v1) throws InvalidCipherTextException {
    }

    private int findStart(byte b, byte[] arr_b) throws InvalidCipherTextException {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricBlockCipher
    public int getInputBlockSize() {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricBlockCipher
    public int getOutputBlockSize() {
        int v = this.engine.getOutputBlockSize();
        return this.forEncryption ? v : v - 10;
    }

    public AsymmetricBlockCipher getUnderlyingCipher() {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricBlockCipher
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    @Override  // org.bouncycastle.crypto.AsymmetricBlockCipher
    public byte[] processBlock(byte[] arr_b, int v, int v1) throws InvalidCipherTextException {
    }

    private boolean useStrict() {

        class org.bouncycastle.crypto.encodings.PKCS1Encoding.1 implements PrivilegedAction {
            org.bouncycastle.crypto.encodings.PKCS1Encoding.1(PKCS1Encoding pKCS1Encoding0) {
            }

            @Override
            public Object run() {
            }
        }


        class org.bouncycastle.crypto.encodings.PKCS1Encoding.2 implements PrivilegedAction {
            org.bouncycastle.crypto.encodings.PKCS1Encoding.2(PKCS1Encoding pKCS1Encoding0) {
            }

            @Override
            public Object run() {
            }
        }

    }
}

