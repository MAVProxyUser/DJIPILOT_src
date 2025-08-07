package org.bouncycastle.crypto.tls;

import java.io.IOException;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.StreamCipher;
import org.bouncycastle.crypto.engines.ChaCha7539Engine;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.util.Arrays;

public class Chacha20Poly1305 implements TlsCipher {
    private static final byte[] ZEROES;
    protected TlsContext context;
    protected ChaCha7539Engine decryptCipher;
    protected byte[] decryptIV;
    protected ChaCha7539Engine encryptCipher;
    protected byte[] encryptIV;

    static {
    }

    public Chacha20Poly1305(TlsContext tlsContext0) throws IOException {
    }

    protected byte[] calculateNonce(long v, byte[] arr_b) {
    }

    protected byte[] calculateRecordMAC(KeyParameter keyParameter0, byte[] arr_b, byte[] arr_b1, int v, int v1) {
    }

    @Override  // org.bouncycastle.crypto.tls.TlsCipher
    public byte[] decodeCiphertext(long v, short v1, byte[] arr_b, int v2, int v3) throws IOException {
        if(v3 - 16 >= 0) {
            if(Arrays.constantTimeAreEqual(this.calculateRecordMAC(this.initRecord(this.decryptCipher, false, v, this.decryptIV), this.getAdditionalData(v, v1, v3 - 16), arr_b, v2, v3 - 16), Arrays.copyOfRange(arr_b, v2 + (v3 - 16), v2 + v3))) {
                byte[] arr_b1 = new byte[v3 - 16];
                this.decryptCipher.processBytes(arr_b, v2, v3 - 16, arr_b1, 0);
                return arr_b1;
            }
            throw new TlsFatalAlert(20);
        }
        throw new TlsFatalAlert(50);
    }

    @Override  // org.bouncycastle.crypto.tls.TlsCipher
    public byte[] encodePlaintext(long v, short v1, byte[] arr_b, int v2, int v3) throws IOException {
    }

    protected KeyParameter generateRecordMACKey(StreamCipher streamCipher0) {
        byte[] arr_b = new byte[0x40];
        streamCipher0.processBytes(arr_b, 0, 0x40, arr_b, 0);
        KeyParameter keyParameter0 = new KeyParameter(arr_b, 0, 0x20);
        Arrays.fill(arr_b, 0);
        return keyParameter0;
    }

    protected byte[] getAdditionalData(long v, short v1, int v2) throws IOException {
        byte[] arr_b = new byte[13];
        TlsUtils.writeUint64(v, arr_b, 0);
        TlsUtils.writeUint8(v1, arr_b, ((short)8));
        TlsUtils.writeVersion(this.context.getServerVersion(), arr_b, 9);
        TlsUtils.writeUint16(v2, arr_b, 11);
        return arr_b;
    }

    @Override  // org.bouncycastle.crypto.tls.TlsCipher
    public int getPlaintextLimit(int v) {
    }

    protected KeyParameter initRecord(StreamCipher streamCipher0, boolean z, long v, byte[] arr_b) {
    }

    protected void updateRecordMACLength(Mac mac0, int v) {
    }

    protected void updateRecordMACText(Mac mac0, byte[] arr_b, int v, int v1) {
    }
}

