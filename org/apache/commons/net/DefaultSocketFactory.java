package org.apache.commons.net;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;
import javax.net.SocketFactory;

public class DefaultSocketFactory extends SocketFactory {
    private final Proxy connProxy;

    public DefaultSocketFactory() {
    }

    public DefaultSocketFactory(Proxy proxy0) {
    }

    public ServerSocket createServerSocket(int v) throws IOException {
    }

    public ServerSocket createServerSocket(int v, int v1) throws IOException {
    }

    public ServerSocket createServerSocket(int v, int v1, InetAddress inetAddress0) throws IOException {
    }

    @Override  // javax.net.SocketFactory
    public Socket createSocket() throws IOException {
    }

    @Override  // javax.net.SocketFactory
    public Socket createSocket(String s, int v) throws UnknownHostException, IOException {
        Proxy proxy0 = this.connProxy;
        if(proxy0 != null) {
            Socket socket0 = new Socket(proxy0);
            socket0.connect(new InetSocketAddress(s, v));
            return socket0;
        }
        return new Socket(s, v);
    }

    @Override  // javax.net.SocketFactory
    public Socket createSocket(String s, int v, InetAddress inetAddress0, int v1) throws UnknownHostException, IOException {
    }

    @Override  // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress0, int v) throws IOException {
    }

    @Override  // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress0, int v, InetAddress inetAddress1, int v1) throws IOException {
    }
}

