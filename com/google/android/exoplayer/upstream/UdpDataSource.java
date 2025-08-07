package com.google.android.exoplayer.upstream;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;

public final class UdpDataSource implements UriDataSource {
    public static final class UdpDataSourceException extends IOException {
        public UdpDataSourceException(IOException iOException0) {
        }

        public UdpDataSourceException(String s) {
        }
    }

    public static final int DEAFULT_SOCKET_TIMEOUT_MILLIS;
    public static final int DEFAULT_MAX_PACKET_SIZE;
    private InetAddress address;
    private DataSpec dataSpec;
    private final TransferListener listener;
    private MulticastSocket multicastSocket;
    private boolean opened;
    private final DatagramPacket packet;
    private byte[] packetBuffer;
    private int packetRemaining;
    private DatagramSocket socket;
    private InetSocketAddress socketAddress;
    private final int socketTimeoutMillis;

    public UdpDataSource(TransferListener transferListener0) {
        this(transferListener0, 2000);
    }

    public UdpDataSource(TransferListener transferListener0, int v) {
        this(transferListener0, v, 8000);
    }

    public UdpDataSource(TransferListener transferListener0, int v, int v1) {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public void close() {
    }

    @Override  // com.google.android.exoplayer.upstream.UriDataSource
    public String getUri() {
        return this.dataSpec == null ? null : this.dataSpec.uri.toString();
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public long open(DataSpec dataSpec0) throws UdpDataSourceException {
    }

    @Override  // com.google.android.exoplayer.upstream.DataSource
    public int read(byte[] arr_b, int v, int v1) throws UdpDataSourceException {
        if(this.packetRemaining == 0) {
            try {
                this.socket.receive(this.packet);
            }
            catch(IOException iOException0) {
                throw new UdpDataSourceException(iOException0);
            }
            this.packetRemaining = this.packet.getLength();
            TransferListener transferListener0 = this.listener;
            if(transferListener0 != null) {
                transferListener0.onBytesTransferred(this.packetRemaining);
            }
        }
        int v2 = this.packet.getLength();
        int v3 = Math.min(this.packetRemaining, v1);
        System.arraycopy(this.packetBuffer, v2 - this.packetRemaining, arr_b, v, v3);
        this.packetRemaining -= v3;
        return v3;
    }
}

