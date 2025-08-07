package org.apache.commons.net.discard;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import org.apache.commons.net.DatagramSocketClient;

public class DiscardUDPClient extends DatagramSocketClient {
    public static final int DEFAULT_PORT;
    DatagramPacket _sendPacket;

    public void send(byte[] arr_b, int v, InetAddress inetAddress0) throws IOException {
    }

    public void send(byte[] arr_b, int v, InetAddress inetAddress0, int v1) throws IOException {
    }

    public void send(byte[] arr_b, InetAddress inetAddress0) throws IOException {
        this.send(arr_b, arr_b.length, inetAddress0, 9);
    }
}

