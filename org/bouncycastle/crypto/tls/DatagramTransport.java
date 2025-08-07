package org.bouncycastle.crypto.tls;

import java.io.IOException;

public interface DatagramTransport {
    void close() throws IOException;

    int getReceiveLimit() throws IOException;

    int getSendLimit() throws IOException;

    int receive(byte[] arg1, int arg2, int arg3, int arg4) throws IOException;

    void send(byte[] arg1, int arg2, int arg3) throws IOException;
}

