package org.apache.commons.net.ftp;

import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;

public class FTPSSocketFactory extends SocketFactory {
    private final SSLContext context;

    public FTPSSocketFactory(SSLContext sSLContext0) {
        this.context = sSLContext0;
    }

    public ServerSocket createServerSocket(int v) throws IOException {
    }

    public ServerSocket createServerSocket(int v, int v1) throws IOException {
    }

    @Deprecated
    public ServerSocket createServerSocket(int v, int v1, InetAddress inetAddress0) throws IOException {
        return this.init(this.context.getServerSocketFactory().createServerSocket(v, v1, inetAddress0));
    }

    @Override  // javax.net.SocketFactory
    public Socket createSocket() throws IOException {
    }

    @Override  // javax.net.SocketFactory
    public Socket createSocket(String s, int v) throws UnknownHostException, IOException {
        return this.context.getSocketFactory().createSocket(s, v);
    }

    @Override  // javax.net.SocketFactory
    public Socket createSocket(String s, int v, InetAddress inetAddress0, int v1) throws UnknownHostException, IOException {
        return this.context.getSocketFactory().createSocket(s, v, inetAddress0, v1);
    }

    @Override  // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress0, int v) throws IOException {
        return this.context.getSocketFactory().createSocket(inetAddress0, v);
    }

    @Override  // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress0, int v, InetAddress inetAddress1, int v1) throws IOException {
    }

    public ServerSocket init(ServerSocket serverSocket0) throws IOException {
    }
}

