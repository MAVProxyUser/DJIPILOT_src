package org.apache.commons.net.echo;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import org.apache.commons.net.discard.DiscardUDPClient;

public final class EchoUDPClient extends DiscardUDPClient {
    public static final int DEFAULT_PORT;
    private final DatagramPacket __receivePacket;

    public int receive(byte[] arr_b) throws IOException {
        return this.receive(arr_b, arr_b.length);
    }

    public int receive(byte[] arr_b, int v) throws IOException {
    }

    @Override  // org.apache.commons.net.discard.DiscardUDPClient
    public void send(byte[] arr_b, int v, InetAddress inetAddress0) throws IOException {
    }

    @Override  // org.apache.commons.net.discard.DiscardUDPClient
    public void send(byte[] arr_b, InetAddress inetAddress0) throws IOException {
    }
}

