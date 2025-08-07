package org.apache.commons.net.tftp;

import java.net.DatagramPacket;
import java.net.InetAddress;

public final class TFTPDataPacket extends TFTPPacket {
    public static final int MAX_DATA_LENGTH;
    public static final int MIN_DATA_LENGTH;
    int _blockNumber;
    byte[] _data;
    int _length;
    int _offset;

    TFTPDataPacket(DatagramPacket datagramPacket0) throws TFTPPacketException {
    }

    public TFTPDataPacket(InetAddress inetAddress0, int v, int v1, byte[] arr_b) {
    }

    public TFTPDataPacket(InetAddress inetAddress0, int v, int v1, byte[] arr_b, int v2, int v3) {
    }

    @Override  // org.apache.commons.net.tftp.TFTPPacket
    DatagramPacket _newDatagram(DatagramPacket datagramPacket0, byte[] arr_b) {
    }

    public int getBlockNumber() {
    }

    public byte[] getData() {
    }

    public int getDataLength() {
    }

    public int getDataOffset() {
    }

    @Override  // org.apache.commons.net.tftp.TFTPPacket
    public DatagramPacket newDatagram() {
        byte[] arr_b = new byte[this._length + 4];
        arr_b[0] = 0;
        arr_b[1] = (byte)this._type;
        int v = this._blockNumber;
        arr_b[2] = (byte)((0xFFFF & v) >> 8);
        arr_b[3] = (byte)(v & 0xFF);
        System.arraycopy(this._data, this._offset, arr_b, 4, this._length);
        return new DatagramPacket(arr_b, this._length + 4, this._address, this._port);
    }

    public void setBlockNumber(int v) {
    }

    public void setData(byte[] arr_b, int v, int v1) {
    }

    @Override  // org.apache.commons.net.tftp.TFTPPacket
    public String toString() {
    }
}

