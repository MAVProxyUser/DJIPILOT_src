package com.amazonaws.services.s3.internal.crypto;

import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.SecretKey;

final class GCMCipherLite extends CipherLite {
    private static final int BITS;
    private static final int TAG_LENGTH;
    private CipherLite aux;
    private long currentCount;
    private boolean doneFinal;
    private byte[] finalBytes;
    private boolean invisiblyProcessed;
    private long markedCount;
    private long outputByteCount;
    private boolean securityViolated;
    private final int tagLen;

    static {
    }

    GCMCipherLite(Cipher cipher0, SecretKey secretKey0, int v) {
    }

    private int checkMax(int v) {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.CipherLite
    byte[] doFinal() throws IllegalBlockSizeException, BadPaddingException {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.CipherLite
    final byte[] doFinal(byte[] arr_b) throws IllegalBlockSizeException, BadPaddingException {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.CipherLite
    final byte[] doFinal(byte[] arr_b, int v, int v1) throws IllegalBlockSizeException, BadPaddingException {
    }

    private final byte[] doFinal0(byte[] arr_b, int v, int v1) throws IllegalBlockSizeException, BadPaddingException {
    }

    long getCurrentCount() {
    }

    byte[] getFinalBytes() {
        return this.finalBytes == null ? null : ((byte[])this.finalBytes.clone());
    }

    long getMarkedCount() {
    }

    long getOutputByteCount() {
    }

    byte[] getTag() {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.CipherLite
    long mark() {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.CipherLite
    boolean markSupported() {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.CipherLite
    void reset() {
    }

    @Override  // com.amazonaws.services.s3.internal.crypto.CipherLite
    byte[] update(byte[] arr_b, int v, int v1) {
        byte[] arr_b1;
        CipherLite cipherLite0 = this.aux;
        boolean z = true;
        int v2 = 0;
        if(cipherLite0 == null) {
            arr_b1 = super.update(arr_b, v, v1);
            if(arr_b1 == null) {
                if(arr_b.length <= 0) {
                    z = false;
                }
                this.invisiblyProcessed = z;
                return null;
            }
            this.outputByteCount += (long)this.checkMax(arr_b1.length);
            if(arr_b1.length != 0 || v1 <= 0) {
                z = false;
            }
            this.invisiblyProcessed = z;
            return arr_b1;
        }
        arr_b1 = cipherLite0.update(arr_b, v, v1);
        if(arr_b1 == null) {
            return null;
        }
        this.currentCount += (long)arr_b1.length;
        long v3 = this.currentCount;
        long v4 = this.outputByteCount;
        if(v3 == v4) {
            this.aux = null;
            return arr_b1;
        }
        if(v3 > v4) {
            if(1 != this.getCipherMode()) {
                byte[] arr_b2 = this.finalBytes;
                if(arr_b2 != null) {
                    v2 = arr_b2.length;
                }
                long v5 = this.outputByteCount - (this.currentCount - ((long)arr_b1.length)) - ((long)v2);
                this.currentCount = this.outputByteCount - ((long)v2);
                this.aux = null;
                return Arrays.copyOf(arr_b1, ((int)v5));
            }
            throw new IllegalStateException("currentCount=" + this.currentCount + " > outputByteCount=" + this.outputByteCount);
        }
        return arr_b1;
    }
}

