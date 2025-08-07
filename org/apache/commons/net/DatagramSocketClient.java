package org.apache.commons.net;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.nio.charset.Charset;

public abstract class DatagramSocketClient {
    private static final DatagramSocketFactory __DEFAULT_SOCKET_FACTORY;
    protected boolean _isOpen_;
    protected DatagramSocketFactory _socketFactory_;
    protected DatagramSocket _socket_;
    protected int _timeout_;
    private Charset charset;

    static {
        DatagramSocketClient.__DEFAULT_SOCKET_FACTORY = new DefaultDatagramSocketFactory();
    }

    public void close() {
    }

    public Charset getCharset() {
    }

    public String getCharsetName() {
    }

    public int getDefaultTimeout() {
    }

    public InetAddress getLocalAddress() {
    }

    public int getLocalPort() {
    }

    public int getSoTimeout() throws SocketException {
    }

    public boolean isOpen() {
    }

    public void open() throws SocketException {
    }

    public void open(int v) throws SocketException {
        this._socket_ = this._socketFactory_.createDatagramSocket(v);
        this._socket_.setSoTimeout(this._timeout_);
        this._isOpen_ = true;
    }

    public void open(int v, InetAddress inetAddress0) throws SocketException {
    }

    public void setCharset(Charset charset0) {
    }

    public void setDatagramSocketFactory(DatagramSocketFactory datagramSocketFactory0) {
    }

    public void setDefaultTimeout(int v) {
    }

    public void setSoTimeout(int v) throws SocketException {
    }
}

