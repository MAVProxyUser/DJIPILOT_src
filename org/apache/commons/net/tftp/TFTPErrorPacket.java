package org.apache.commons.net.tftp;

import java.net.DatagramPacket;
import java.net.InetAddress;

public final class TFTPErrorPacket extends TFTPPacket {
    public static final int ACCESS_VIOLATION;
    public static final int FILE_EXISTS;
    public static final int FILE_NOT_FOUND;
    public static final int ILLEGAL_OPERATION;
    public static final int NO_SUCH_USER;
    public static final int OUT_OF_SPACE;
    public static final int UNDEFINED;
    public static final int UNKNOWN_TID;
    int _error;
    String _message;

    TFTPErrorPacket(DatagramPacket datagramPacket0) throws TFTPPacketException {
    }

    public TFTPErrorPacket(InetAddress inetAddress0, int v, int v1, String s) {
    }

    @Override  // org.apache.commons.net.tftp.TFTPPacket
    DatagramPacket _newDatagram(DatagramPacket datagramPacket0, byte[] arr_b) {
    }

    public int getError() {
    }

    public String getMessage() {
        return this._message;
    }

    @Override  // org.apache.commons.net.tftp.TFTPPacket
    public DatagramPacket newDatagram() {
    }

    @Override  // org.apache.commons.net.tftp.TFTPPacket
    public String toString() {
        return super.toString() + " ERR " + this._error + " " + this._message;
    }
}

