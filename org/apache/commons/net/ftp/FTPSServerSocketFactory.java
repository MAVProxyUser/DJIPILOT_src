package org.apache.commons.net.ftp;

import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import javax.net.ServerSocketFactory;
import javax.net.ssl.SSLContext;

public class FTPSServerSocketFactory extends ServerSocketFactory {
    private final SSLContext context;

    public FTPSServerSocketFactory(SSLContext sSLContext0) {
        this.context = sSLContext0;
    }

    @Override  // javax.net.ServerSocketFactory
    public ServerSocket createServerSocket() throws IOException {
    }

    @Override  // javax.net.ServerSocketFactory
    public ServerSocket createServerSocket(int v) throws IOException {
    }

    @Override  // javax.net.ServerSocketFactory
    public ServerSocket createServerSocket(int v, int v1) throws IOException {
    }

    @Override  // javax.net.ServerSocketFactory
    public ServerSocket createServerSocket(int v, int v1, InetAddress inetAddress0) throws IOException {
    }

    public ServerSocket init(ServerSocket serverSocket0) {
    }
}

