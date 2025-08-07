package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class HeartbeatExtension {
    protected short mode;

    public HeartbeatExtension(short v) {
    }

    public void encode(OutputStream outputStream0) throws IOException {
    }

    public short getMode() {
    }

    public static HeartbeatExtension parse(InputStream inputStream0) throws IOException {
        int v = TlsUtils.readUint8(inputStream0);
        if(HeartbeatMode.isValid(((short)v))) {
            return new HeartbeatExtension(((short)v));
        }
        throw new TlsFatalAlert(0x2F);
    }
}

