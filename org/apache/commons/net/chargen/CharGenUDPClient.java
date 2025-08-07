package org.apache.commons.net.chargen;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import org.apache.commons.net.DatagramSocketClient;

public final class CharGenUDPClient extends DatagramSocketClient {
    public static final int CHARGEN_PORT;
    public static final int DEFAULT_PORT;
    public static final int NETSTAT_PORT;
    public static final int QUOTE_OF_DAY_PORT;
    public static final int SYSTAT_PORT;
    private final byte[] __receiveData;
    private final DatagramPacket __receivePacket;
    private final DatagramPacket __sendPacket;

    public byte[] receive() throws IOException {
    }

    public void send(InetAddress inetAddress0) throws IOException {
    }

    public void send(InetAddress inetAddress0, int v) throws IOException {
    }
}

