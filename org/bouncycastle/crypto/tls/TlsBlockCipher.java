package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.security.SecureRandom;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.Digest;

public class TlsBlockCipher implements TlsCipher {
    protected TlsContext context;
    protected BlockCipher decryptCipher;
    protected BlockCipher encryptCipher;
    protected boolean encryptThenMAC;
    protected byte[] randomData;
    protected TlsMac readMac;
    protected boolean useExplicitIV;
    protected TlsMac writeMac;

    public TlsBlockCipher(TlsContext tlsContext0, BlockCipher blockCipher0, BlockCipher blockCipher1, Digest digest0, Digest digest1, int v) throws IOException {
    }

    protected int checkPaddingConstantTime(byte[] arr_b, int v, int v1, int v2, int v3) {
    }

    protected int chooseExtraPadBlocks(SecureRandom secureRandom0, int v) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsCipher
    public byte[] decodeCiphertext(long v, short v1, byte[] arr_b, int v2, int v3) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsCipher
    public byte[] encodePlaintext(long v, short v1, byte[] arr_b, int v2, int v3) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsCipher
    public int getPlaintextLimit(int v) {
    }

    public TlsMac getReadMac() {
        return this.readMac;
    }

    public TlsMac getWriteMac() {
    }

    protected int lowestBitSet(int v) {
    }
}

