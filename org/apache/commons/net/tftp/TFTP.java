package org.apache.commons.net.tftp;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.DatagramPacket;
import java.net.SocketException;
import org.apache.commons.net.DatagramSocketClient;

public class TFTP extends DatagramSocketClient {
    public static final int ASCII_MODE;
    public static final int BINARY_MODE;
    public static final int DEFAULT_PORT;
    public static final int DEFAULT_TIMEOUT;
    public static final int IMAGE_MODE;
    public static final int NETASCII_MODE;
    public static final int OCTET_MODE;
    static final int PACKET_SIZE;
    private byte[] __receiveBuffer;
    private DatagramPacket __receiveDatagram;
    private DatagramPacket __sendDatagram;
    byte[] _sendBuffer;

    public final void beginBufferedOps() {
    }

    public final TFTPPacket bufferedReceive() throws IOException, InterruptedIOException, SocketException, TFTPPacketException {
    }

    public final void bufferedSend(TFTPPacket tFTPPacket0) throws IOException {
    }

    public final void discardPackets() throws IOException {
    }

    public final void endBufferedOps() {
    }

    public static final String getModeName(int v) {
        return TFTPRequestPacket._modeStrings[v];
    }

    public final TFTPPacket receive() throws IOException, InterruptedIOException, SocketException, TFTPPacketException {
    }

    public final void send(TFTPPacket tFTPPacket0) throws IOException {
    }

    protected void trace(String s, TFTPPacket tFTPPacket0) {
    }
}

