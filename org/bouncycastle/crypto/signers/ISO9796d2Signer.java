package org.bouncycastle.crypto.signers;

import org.bouncycastle.crypto.AsymmetricBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.SignerWithRecovery;
import org.bouncycastle.util.Arrays;

public class ISO9796d2Signer implements SignerWithRecovery {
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
    private int keyBits;
    private byte[] mBuf;
    private int messageLength;
    private byte[] preBlock;
    private byte[] preSig;
    private byte[] recoveredMessage;
    private int trailer;

    public ISO9796d2Signer(AsymmetricBlockCipher asymmetricBlockCipher0, Digest digest0) {
    }

    public ISO9796d2Signer(AsymmetricBlockCipher asymmetricBlockCipher0, Digest digest0, boolean z) {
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
    }

    @Override  // org.bouncycastle.crypto.Signer
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    private boolean isSameAs(byte[] arr_b, byte[] arr_b1) {
    }

    @Override  // org.bouncycastle.crypto.Signer
    public void reset() {
    }

    private boolean returnFalse(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.crypto.Signer
    public void update(byte b) {
    }

    @Override  // org.bouncycastle.crypto.Signer
    public void update(byte[] arr_b, int v, int v1) {
    }

    @Override  // org.bouncycastle.crypto.SignerWithRecovery
    public void updateWithRecoveredMessage(byte[] arr_b) throws InvalidCipherTextException {
    }

    @Override  // org.bouncycastle.crypto.Signer
    public boolean verifySignature(byte[] arr_b) {
        byte[] arr_b2;
        byte[] arr_b1 = this.preSig;
        if(arr_b1 == null) {
            try {
                arr_b2 = this.cipher.processBlock(arr_b, 0, arr_b.length);
                goto label_10;
            }
            catch(Exception unused_ex) {
                return false;
            }
        }
        if(Arrays.areEqual(arr_b1, arr_b)) {
            arr_b2 = this.preBlock;
            this.preSig = null;
            this.preBlock = null;
        label_10:
            if((arr_b2[0] & 0xC0 ^ 0x40) != 0) {
                return this.returnFalse(arr_b2);
            }
            if((arr_b2[arr_b2.length - 1] & 15 ^ 12) != 0) {
                return this.returnFalse(arr_b2);
            }
            int v = 2;
            if((arr_b2[arr_b2.length - 1] & 0xFF ^ 0xBC) == 0) {
                v = 1;
                goto label_22;
            }
            int v1 = (arr_b2[arr_b2.length - 2] & 0xFF) << 8 | arr_b2[arr_b2.length - 1] & 0xFF;
            Integer integer0 = ISOTrailers.getTrailer(this.digest);
            if(integer0 != null) {
                if(v1 == ((int)integer0)) {
                label_22:
                    int v2;
                    for(v2 = 0; v2 != arr_b2.length && (arr_b2[v2] & 15 ^ 10) != 0; ++v2) {
                    }
                    byte[] arr_b3 = new byte[this.digest.getDigestSize()];
                    int v3 = arr_b2.length - v - arr_b3.length;
                    int v4 = v3 - (v2 + 1);
                    if(v4 <= 0) {
                        return this.returnFalse(arr_b2);
                    }
                    if((arr_b2[0] & 0x20) == 0) {
                        this.fullMessage = true;
                        if(this.messageLength > v4) {
                            return this.returnFalse(arr_b2);
                        }
                        this.digest.reset();
                        this.digest.update(arr_b2, v2 + 1, v4);
                        this.digest.doFinal(arr_b3, 0);
                        int v6 = 1;
                        for(int v5 = 0; v5 != arr_b3.length; ++v5) {
                            int v7 = v3 + v5;
                            arr_b2[v7] = (byte)(arr_b2[v7] ^ arr_b3[v5]);
                            if(arr_b2[v7] != 0) {
                                v6 = 0;
                            }
                        }
                        if(v6 == 0) {
                            return this.returnFalse(arr_b2);
                        }
                    }
                    else {
                        this.fullMessage = false;
                        this.digest.doFinal(arr_b3, 0);
                        int v9 = 1;
                        for(int v8 = 0; v8 != arr_b3.length; ++v8) {
                            int v10 = v3 + v8;
                            arr_b2[v10] = (byte)(arr_b2[v10] ^ arr_b3[v8]);
                            if(arr_b2[v10] != 0) {
                                v9 = 0;
                            }
                        }
                        if(v9 == 0) {
                            return this.returnFalse(arr_b2);
                        }
                    }
                    this.recoveredMessage = new byte[v4];
                    System.arraycopy(arr_b2, v2 + 1, this.recoveredMessage, 0, this.recoveredMessage.length);
                    if(this.messageLength != 0 && !this.isSameAs(this.mBuf, this.recoveredMessage)) {
                        return this.returnFalse(arr_b2);
                    }
                    this.clearBlock(this.mBuf);
                    this.clearBlock(arr_b2);
                    this.messageLength = 0;
                    return true;
                }
                throw new IllegalStateException("signer initialised with wrong digest for trailer " + v1);
            }
            throw new IllegalArgumentException("unrecognised hash in signature");
        }
        throw new IllegalStateException("updateWithRecoveredMessage called on different signature");
    }
}

