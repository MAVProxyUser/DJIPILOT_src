package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.net.DatagramSocket;

public class UDPTransport implements DatagramTransport {
    protected static final int MAX_IP_OVERHEAD;
    protected static final int MIN_IP_OVERHEAD;
    protected static final int UDP_OVERHEAD;
    protected final int receiveLimit;
    protected final int sendLimit;
    protected final DatagramSocket socket;

    public UDPTransport(DatagramSocket datagramSocket0, int v) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.DatagramTransport
    public void close() throws IOException {
        this.socket.close();
    }

    @Override  // org.bouncycastle.crypto.tls.DatagramTransport
    public int getReceiveLimit() {
    }

    @Override  // org.bouncycastle.crypto.tls.DatagramTransport
    public int getSendLimit() {
        return this.sendLimit;
    }

    @Override  // org.bouncycastle.crypto.tls.DatagramTransport
    public int receive(byte[] arr_b, int v, int v1, int v2) throws IOException {
    }

    @Override  // org.bouncycastle.crypto.tls.DatagramTransport
    public void send(byte[] arr_b, int v, int v1) throws IOException {
    }
}

