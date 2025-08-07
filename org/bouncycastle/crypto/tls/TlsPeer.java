package org.bouncycastle.crypto.tls;

import java.io.IOException;

public interface TlsPeer {
    TlsCipher getCipher() throws IOException;

    TlsCompression getCompression() throws IOException;

    void notifyAlertRaised(short arg1, short arg2, String arg3, Throwable arg4);

    void notifyAlertReceived(short arg1, short arg2);

    void notifyHandshakeComplete() throws IOException;

    void notifySecureRenegotiation(boolean arg1) throws IOException;

    boolean shouldUseGMTUnixTime();
}

