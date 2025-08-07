package org.bouncycastle.crypto.tls;

import java.io.IOException;

interface DTLSHandshakeRetransmit {
    void receivedHandshakeRecord(int arg1, byte[] arg2, int arg3, int arg4) throws IOException;
}

