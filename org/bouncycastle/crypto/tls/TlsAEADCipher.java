package org.bouncycastle.crypto.tls;

import java.io.IOException;
import org.bouncycastle.crypto.modes.AEADBlockCipher;

public class TlsAEADCipher implements TlsCipher {
    static final int NONCE_DRAFT_CHACHA20_POLY1305;
    public static final int NONCE_RFC5288;
    protected TlsContext context;
    protected AEADBlockCipher decryptCipher;
    protected byte[] decryptImplicitNonce;
    protected AEADBlockCipher encryptCipher;
    protected byte[] encryptImplicitNonce;
    protected int macSize;
    protected int nonceMode;
    protected int record_iv_length;

    public TlsAEADCipher(TlsContext tlsContext0, AEADBlockCipher aEADBlockCipher0, AEADBlockCipher aEADBlockCipher1, int v, int v1) throws IOException {
    }

    TlsAEADCipher(TlsContext tlsContext0, AEADBlockCipher aEADBlockCipher0, AEADBlockCipher aEADBlockCipher1, int v, int v1, int v2) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsCipher
    public byte[] decodeCiphertext(long v, short v1, byte[] arr_b, int v2, int v3) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsCipher
    public byte[] encodePlaintext(long v, short v1, byte[] arr_b, int v2, int v3) throws IOException {
    }

    protected byte[] getAdditionalData(long v, short v1, int v2) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsCipher
    public int getPlaintextLimit(int v) {
    }
}

