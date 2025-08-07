package org.apache.commons.net.tftp;

import java.net.DatagramPacket;
import java.net.InetAddress;

public final class TFTPAckPacket extends TFTPPacket {
    int _blockNumber;

    TFTPAckPacket(DatagramPacket datagramPacket0) throws TFTPPacketException {
        super(4, datagramPacket0.getAddress(), datagramPacket0.getPort());
        byte[] arr_b = datagramPacket0.getData();
        if(this.getType() == arr_b[1]) {
            this._blockNumber = arr_b[3] & 0xFF | (arr_b[2] & 0xFF) << 8;
            return;
        }
        throw new TFTPPacketException("TFTP operator code does not match type.");
    }

    public TFTPAckPacket(InetAddress inetAddress0, int v, int v1) {
    }

    @Override  // org.apache.commons.net.tftp.TFTPPacket
    DatagramPacket _newDatagram(DatagramPacket datagramPacket0, byte[] arr_b) {
    }

    public int getBlockNumber() {
    }

    @Override  // org.apache.commons.net.tftp.TFTPPacket
    public DatagramPacket newDatagram() {
    }

    public void setBlockNumber(int v) {
    }

    @Override  // org.apache.commons.net.tftp.TFTPPacket
    public String toString() {
    }
}

