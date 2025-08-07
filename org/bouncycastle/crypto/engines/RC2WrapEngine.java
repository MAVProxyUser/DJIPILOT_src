package org.bouncycastle.crypto.engines;

import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.Wrapper;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.params.ParametersWithIV;

public class RC2WrapEngine implements Wrapper {
    private static final byte[] IV2;
    byte[] digest;
    private CBCBlockCipher engine;
    private boolean forWrapping;
    private byte[] iv;
    private CipherParameters param;
    private ParametersWithIV paramPlusIV;
    Digest sha1;
    private SecureRandom sr;

    static {
        RC2WrapEngine.IV2 = new byte[]{74, -35, -94, 44, 0x79, -24, 33, 5};
    }

    private byte[] calculateCMSKeyChecksum(byte[] arr_b) {
    }

    private boolean checkCMSKeyChecksum(byte[] arr_b, byte[] arr_b1) {
    }

    @Override  // org.bouncycastle.crypto.Wrapper
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.Wrapper
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    @Override  // org.bouncycastle.crypto.Wrapper
    public byte[] unwrap(byte[] arr_b, int v, int v1) throws InvalidCipherTextException {
    }

    @Override  // org.bouncycastle.crypto.Wrapper
    public byte[] wrap(byte[] arr_b, int v, int v1) {
    }
}

