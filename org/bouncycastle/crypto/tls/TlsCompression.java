package org.bouncycastle.crypto.tls;

import java.io.OutputStream;

public interface TlsCompression {
    OutputStream compress(OutputStream arg1);

    OutputStream decompress(OutputStream arg1);
}

