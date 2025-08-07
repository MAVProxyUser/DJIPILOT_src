package org.apache.commons.net.tftp;

import java.net.DatagramPacket;
import java.net.InetAddress;

public abstract class TFTPPacket {
    public static final int ACKNOWLEDGEMENT;
    public static final int DATA;
    public static final int ERROR;
    static final int MIN_PACKET_SIZE;
    public static final int READ_REQUEST;
    public static final int SEGMENT_SIZE;
    public static final int WRITE_REQUEST;
    InetAddress _address;
    int _port;
    int _type;

    TFTPPacket(int v, InetAddress inetAddress0, int v1) {
        this._type = v;
        this._address = inetAddress0;
        this._port = v1;
    }

    abstract DatagramPacket _newDatagram(DatagramPacket arg1, byte[] arg2);

    public final InetAddress getAddress() {
    }

    public final int getPort() {
    }

    public final int getType() {
    }

    public abstract DatagramPacket newDatagram();

    public static final TFTPPacket newTFTPPacket(DatagramPacket datagramPacket0) throws TFTPPacketException {
    }

    public final void setAddress(InetAddress inetAddress0) {
    }

    public final void setPort(int v) {
    }

    @Override
    public String toString() {
    }
}

