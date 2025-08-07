package org.bouncycastle.crypto.signers;

import java.security.SecureRandom;
import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.SignerWithRecovery;

public class ISO9796d2PSSSigner implements SignerWithRecovery {
    public static final int TRAILER_IMPLICIT;
    public static final int TRAILER_RIPEMD128;
    public static final int TRAILER_RIPEMD160;
    public static final int TRAILER_SHA1;
    public static final int TRAILER_SHA256;
    public static final int TRAILER_SHA384;
    public static final int TRAILER_SHA512;
    public static final int TRAILER_WHIRLPOOL;
    private byte[] block;
    private AsymmetricBlockCipher cipher;
    private Digest digest;
    private boolean fullMessage;
    private int hLen;
    private int keyBits;
    private byte[] mBuf;
    private int messageLength;
    private byte[] preBlock;
    private int preMStart;
    private byte[] preSig;
    private int preTLength;
    private SecureRandom random;
    private byte[] recoveredMessage;
    private int saltLength;
    private byte[] standardSalt;
    private int trailer;

    public ISO9796d2PSSSigner(AsymmetricBlockCipher asymmetricBlockCipher0, Digest digest0, int v) {
    }

    public ISO9796d2PSSSigner(AsymmetricBlockCipher asymmetricBlockCipher0, Digest digest0, int v, boolean z) {
    }

    private void ItoOSP(int v, byte[] arr_b) {
    }

    private void LtoOSP(long v, byte[] arr_b) {
    }

    private void clearBlock(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.crypto.Signer
    public byte[] generateSignature() throws CryptoException {
    }

    @Override  // org.bouncycastle.crypto.SignerWithRecovery
    public byte[] getRecoveredMessage() {
    }

    @Override  // org.bouncycastle.crypto.SignerWithRecovery
    public boolean hasFullMessage() {
        return this.fullMessage;
    }

    @Override  // org.bouncycastle.crypto.Signer
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    private boolean isSameAs(byte[] arr_b, byte[] arr_b1) {
    }

    private byte[] maskGeneratorFunction1(byte[] arr_b, int v, int v1, int v2) {
        byte[] arr_b1 = new byte[v2];
        byte[] arr_b2 = new byte[this.hLen];
        byte[] arr_b3 = new byte[4];
        this.digest.reset();
        int v3;
        for(v3 = 0; true; ++v3) {
            int v4 = this.hLen;
            if(v3 >= v2 / v4) {
                break;
            }
            this.ItoOSP(v3, arr_b3);
            this.digest.update(arr_b, v, v1);
            this.digest.update(arr_b3, 0, 4);
            this.digest.doFinal(arr_b2, 0);
            System.arraycopy(arr_b2, 0, arr_b1, v3 * this.hLen, this.hLen);
        }
        if(v4 * v3 < v2) {
            this.ItoOSP(v3, arr_b3);
            this.digest.update(arr_b, v, v1);
            this.digest.update(arr_b3, 0, 4);
            this.digest.doFinal(arr_b2, 0);
            System.arraycopy(arr_b2, 0, arr_b1, v3 * this.hLen, arr_b1.length - v3 * this.hLen);
        }
        return arr_b1;
    }

    @Override  // org.bouncycastle.crypto.Signer
    public void reset() {
    }

    @Override  // org.bouncycastle.crypto.Signer
    public void update(byte b) {
    }

    @Override  // org.bouncycastle.crypto.Signer
    public void update(byte[] arr_b, int v, int v1) {
        if(this.preSig == null) {
            while(v1 > 0 && this.messageLength < this.mBuf.length) {
                this.update(arr_b[v]);
                ++v;
                --v1;
            }
        }
        if(v1 > 0) {
            this.digest.update(arr_b, v, v1);
        }
    }

    @Override  // org.bouncycastle.crypto.SignerWithRecovery
    public void updateWithRecoveredMessage(byte[] arr_b) throws InvalidCipherTextException {
        byte[] arr_b1 = this.cipher.processBlock(arr_b, 0, arr_b.length);
        int v = this.keyBits;
        if(arr_b1.length < (v + 7) / 8) {
            byte[] arr_b2 = new byte[(v + 7) / 8];
            System.arraycopy(arr_b1, 0, arr_b2, arr_b2.length - arr_b1.length, arr_b1.length);
            this.clearBlock(arr_b1);
            arr_b1 = arr_b2;
        }
        boolean z = true;
        int v1 = 2;
        if((arr_b1[arr_b1.length - 1] & 0xFF ^ 0xBC) == 0) {
            v1 = 1;
            goto label_16;
        }
        int v2 = (arr_b1[arr_b1.length - 2] & 0xFF) << 8 | arr_b1[arr_b1.length - 1] & 0xFF;
        Integer integer0 = ISOTrailers.getTrailer(this.digest);
        if(integer0 != null) {
            if(v2 == ((int)integer0)) {
            label_16:
                this.digest.doFinal(new byte[this.hLen], 0);
                byte[] arr_b3 = this.maskGeneratorFunction1(arr_b1, arr_b1.length - this.hLen - v1, this.hLen, arr_b1.length - this.hLen - v1);
                for(int v3 = 0; v3 != arr_b3.length; ++v3) {
                    arr_b1[v3] = (byte)(arr_b1[v3] ^ arr_b3[v3]);
                }
                arr_b1[0] = (byte)(arr_b1[0] & 0x7F);
                int v4;
                for(v4 = 0; v4 != arr_b1.length && arr_b1[v4] != 1; ++v4) {
                }
                if(v4 + 1 >= arr_b1.length) {
                    this.clearBlock(arr_b1);
                }
                if(v4 + 1 <= 1) {
                    z = false;
                }
                this.fullMessage = z;
                this.recoveredMessage = new byte[arr_b3.length - (v4 + 1) - this.saltLength];
                System.arraycopy(arr_b1, v4 + 1, this.recoveredMessage, 0, this.recoveredMessage.length);
                System.arraycopy(this.recoveredMessage, 0, this.mBuf, 0, this.recoveredMessage.length);
                this.preSig = arr_b;
                this.preBlock = arr_b1;
                this.preMStart = v4 + 1;
                this.preTLength = v1;
                return;
            }
            throw new IllegalStateException("signer initialised with wrong digest for trailer " + v2);
        }
        throw new IllegalArgumentException("unrecognised hash in signature");
    }

    @Override  // org.bouncycastle.crypto.Signer
    public boolean verifySignature(byte[] arr_b) {
    }
}

