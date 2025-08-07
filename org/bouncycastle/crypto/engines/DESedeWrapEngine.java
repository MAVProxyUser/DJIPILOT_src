package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.Wrapper;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.crypto.util.DigestFactory;

public class DESedeWrapEngine implements Wrapper {
    private static final byte[] IV2;
    byte[] digest;
    private CBCBlockCipher engine;
    private boolean forWrapping;
    private byte[] iv;
    private KeyParameter param;
    private ParametersWithIV paramPlusIV;
    Digest sha1;

    static {
    }

    public DESedeWrapEngine() {
        this.sha1 = DigestFactory.createSHA1();
        this.digest = new byte[20];
    }

    private byte[] calculateCMSKeyChecksum(byte[] arr_b) {
        byte[] arr_b1 = new byte[8];
        this.sha1.update(arr_b, 0, arr_b.length);
        this.sha1.doFinal(this.digest, 0);
        System.arraycopy(this.digest, 0, arr_b1, 0, 8);
        return arr_b1;
    }

    private boolean checkCMSKeyChecksum(byte[] arr_b, byte[] arr_b1) {
    }

    @Override  // org.bouncycastle.crypto.Wrapper
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.Wrapper
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    private static byte[] reverse(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.crypto.Wrapper
    public byte[] unwrap(byte[] arr_b, int v, int v1) throws InvalidCipherTextException {
    }

    @Override  // org.bouncycastle.crypto.Wrapper
    public byte[] wrap(byte[] arr_b, int v, int v1) {
    }
}

