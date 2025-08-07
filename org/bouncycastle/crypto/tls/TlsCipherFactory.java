package org.bouncycastle.crypto.tls;

import java.io.IOException;

public interface TlsCipherFactory {
    TlsCipher createCipher(TlsContext arg1, int arg2, int arg3) throws IOException;
}

