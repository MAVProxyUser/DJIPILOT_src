package org.apache.commons.net.bsd;

import java.io.IOException;
import java.io.InputStream;
import java.net.BindException;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;

public class RCommandClient extends RExecClient {
    public static final int DEFAULT_PORT;
    public static final int MAX_CLIENT_PORT;
    public static final int MIN_CLIENT_PORT;

    @Override  // org.apache.commons.net.bsd.RExecClient
    InputStream _createErrorStream() throws IOException {
    }

    @Override  // org.apache.commons.net.SocketClient
    public void connect(String s, int v) throws SocketException, IOException, UnknownHostException {
    }

    public void connect(String s, int v, InetAddress inetAddress0) throws SocketException, IOException {
    }

    @Override  // org.apache.commons.net.SocketClient
    public void connect(String s, int v, InetAddress inetAddress0, int v1) throws SocketException, IOException, IllegalArgumentException, UnknownHostException {
    }

    @Override  // org.apache.commons.net.SocketClient
    public void connect(InetAddress inetAddress0, int v) throws SocketException, IOException {
        this.connect(inetAddress0, v, InetAddress.getLocalHost());
    }

    public void connect(InetAddress inetAddress0, int v, InetAddress inetAddress1) throws SocketException, BindException, IOException {
    }

    @Override  // org.apache.commons.net.SocketClient
    public void connect(InetAddress inetAddress0, int v, InetAddress inetAddress1, int v1) throws SocketException, IOException, IllegalArgumentException {
    }

    public void rcommand(String s, String s1, String s2) throws IOException {
    }

    public void rcommand(String s, String s1, String s2, boolean z) throws IOException {
        this.rexec(s, s1, s2, z);
    }
}

