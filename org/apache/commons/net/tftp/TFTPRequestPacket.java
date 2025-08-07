package org.apache.commons.net.tftp;

import java.net.DatagramPacket;
import java.net.InetAddress;

public abstract class TFTPRequestPacket extends TFTPPacket {
    private final String _filename;
    private final int _mode;
    private static final byte[][] _modeBytes;
    static final String[] _modeStrings;

    static {
    }

    TFTPRequestPacket(int v, DatagramPacket datagramPacket0) throws TFTPPacketException {
    }

    TFTPRequestPacket(InetAddress inetAddress0, int v, int v1, String s, int v2) {
        super(v1, inetAddress0, v);
        this._filename = s;
        this._mode = v2;
    }

    @Override  // org.apache.commons.net.tftp.TFTPPacket
    final DatagramPacket _newDatagram(DatagramPacket datagramPacket0, byte[] arr_b) {
    }

    public final String getFilename() {
    }

    public final int getMode() {
        return this._mode;
    }

    @Override  // org.apache.commons.net.tftp.TFTPPacket
    public final DatagramPacket newDatagram() {
    }
}

