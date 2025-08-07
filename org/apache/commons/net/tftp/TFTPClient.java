package org.apache.commons.net.tftp;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.UnknownHostException;

public class TFTPClient extends TFTP {
    public static final int DEFAULT_MAX_TIMEOUTS;
    private int __maxTimeouts;
    private long totalBytesReceived;
    private long totalBytesSent;

    public int getMaxTimeouts() {
    }

    public long getTotalBytesReceived() {
        return this.totalBytesReceived;
    }

    public long getTotalBytesSent() {
        return this.totalBytesSent;
    }

    public int receiveFile(String s, int v, OutputStream outputStream0, String s1) throws UnknownHostException, IOException {
    }

    public int receiveFile(String s, int v, OutputStream outputStream0, String s1, int v1) throws UnknownHostException, IOException {
    }

    public int receiveFile(String s, int v, OutputStream outputStream0, InetAddress inetAddress0) throws IOException {
    }

    public int receiveFile(String s, int v, OutputStream outputStream0, InetAddress inetAddress0, int v1) throws IOException {
    }

    public void sendFile(String s, int v, InputStream inputStream0, String s1) throws UnknownHostException, IOException {
    }

    public void sendFile(String s, int v, InputStream inputStream0, String s1, int v1) throws UnknownHostException, IOException {
    }

    public void sendFile(String s, int v, InputStream inputStream0, InetAddress inetAddress0) throws IOException {
    }

    public void sendFile(String s, int v, InputStream inputStream0, InetAddress inetAddress0, int v1) throws IOException {
    }

    public void setMaxTimeouts(int v) {
    }
}

