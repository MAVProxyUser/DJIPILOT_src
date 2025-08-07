package org.apache.commons.net;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.nio.charset.Charset;
import javax.net.ServerSocketFactory;
import javax.net.SocketFactory;

public abstract class SocketClient {
    private static final int DEFAULT_CONNECT_TIMEOUT;
    public static final String NETASCII_EOL;
    private static final ServerSocketFactory __DEFAULT_SERVER_SOCKET_FACTORY;
    private static final SocketFactory __DEFAULT_SOCKET_FACTORY;
    private ProtocolCommandSupport __commandSupport;
    protected int _defaultPort_;
    protected String _hostname_;
    protected InputStream _input_;
    protected OutputStream _output_;
    protected ServerSocketFactory _serverSocketFactory_;
    protected SocketFactory _socketFactory_;
    protected Socket _socket_;
    protected int _timeout_;
    private Charset charset;
    private Proxy connProxy;
    protected int connectTimeout;
    private int receiveBufferSize;
    private int sendBufferSize;

    static {
        SocketClient.__DEFAULT_SOCKET_FACTORY = SocketFactory.getDefault();
        SocketClient.__DEFAULT_SERVER_SOCKET_FACTORY = ServerSocketFactory.getDefault();
    }

    private void _connect(InetAddress inetAddress0, int v, InetAddress inetAddress1, int v1) throws SocketException, IOException {
    }

    protected void _connectAction_() throws IOException {
    }

    public void addProtocolCommandListener(ProtocolCommandListener protocolCommandListener0) {
    }

    private void closeQuietly(Closeable closeable0) {
    }

    private void closeQuietly(Socket socket0) {
    }

    public void connect(String s) throws SocketException, IOException {
    }

    public void connect(String s, int v) throws SocketException, IOException {
    }

    public void connect(String s, int v, InetAddress inetAddress0, int v1) throws SocketException, IOException {
    }

    public void connect(InetAddress inetAddress0) throws SocketException, IOException {
    }

    public void connect(InetAddress inetAddress0, int v) throws SocketException, IOException {
        this._hostname_ = null;
        this._connect(inetAddress0, v, null, -1);
    }

    public void connect(InetAddress inetAddress0, int v, InetAddress inetAddress1, int v1) throws SocketException, IOException {
    }

    protected void createCommandSupport() {
    }

    public void disconnect() throws IOException {
    }

    protected void fireCommandSent(String s, String s1) {
    }

    protected void fireReplyReceived(int v, String s) {
    }

    public Charset getCharset() {
    }

    public String getCharsetName() {
    }

    protected ProtocolCommandSupport getCommandSupport() {
    }

    public int getConnectTimeout() {
    }

    public int getDefaultPort() {
    }

    public int getDefaultTimeout() {
        return this._timeout_;
    }

    public boolean getKeepAlive() throws SocketException {
    }

    public InetAddress getLocalAddress() {
    }

    public int getLocalPort() {
    }

    public Proxy getProxy() {
    }

    protected int getReceiveBufferSize() {
    }

    public InetAddress getRemoteAddress() {
        return this._socket_.getInetAddress();
    }

    public int getRemotePort() {
    }

    protected int getSendBufferSize() {
    }

    public ServerSocketFactory getServerSocketFactory() {
    }

    public int getSoLinger() throws SocketException {
    }

    public int getSoTimeout() throws SocketException {
    }

    public boolean getTcpNoDelay() throws SocketException {
        return this._socket_.getTcpNoDelay();
    }

    public boolean isAvailable() {
    }

    public boolean isConnected() {
    }

    public void removeProtocolCommandListener(ProtocolCommandListener protocolCommandListener0) {
    }

    public void setCharset(Charset charset0) {
        this.charset = charset0;
    }

    public void setConnectTimeout(int v) {
    }

    public void setDefaultPort(int v) {
    }

    public void setDefaultTimeout(int v) {
        this._timeout_ = v;
    }

    public void setKeepAlive(boolean z) throws SocketException {
    }

    public void setProxy(Proxy proxy0) {
    }

    public void setReceiveBufferSize(int v) throws SocketException {
    }

    public void setSendBufferSize(int v) throws SocketException {
    }

    public void setServerSocketFactory(ServerSocketFactory serverSocketFactory0) {
    }

    public void setSoLinger(boolean z, int v) throws SocketException {
        this._socket_.setSoLinger(z, v);
    }

    public void setSoTimeout(int v) throws SocketException {
    }

    public void setSocketFactory(SocketFactory socketFactory0) {
        this._socketFactory_ = socketFactory0 == null ? SocketClient.__DEFAULT_SOCKET_FACTORY : socketFactory0;
        this.connProxy = null;
    }

    public void setTcpNoDelay(boolean z) throws SocketException {
    }

    public boolean verifyRemote(Socket socket0) {
    }
}

