package org.bouncycastle.crypto.tls;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class HeartbeatMessage {
    static class PayloadBuffer extends ByteArrayOutputStream {
        byte[] toTruncatedByteArray(int v) {
        }
    }

    protected int paddingLength;
    protected byte[] payload;
    protected short type;

    public HeartbeatMessage(short v, byte[] arr_b, int v1) {
    }

    public void encode(TlsContext tlsContext0, OutputStream outputStream0) throws IOException {
        TlsUtils.writeUint8(this.type, outputStream0);
        TlsUtils.checkUint16(this.payload.length);
        TlsUtils.writeUint16(this.payload.length, outputStream0);
        outputStream0.write(this.payload);
        byte[] arr_b = new byte[this.paddingLength];
        tlsContext0.getNonceRandomGenerator().nextBytes(arr_b);
        outputStream0.write(arr_b);
    }

    public static HeartbeatMessage parse(InputStream inputStream0) throws IOException {
    }
}

