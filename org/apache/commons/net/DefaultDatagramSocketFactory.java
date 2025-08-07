package org.apache.commons.net;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

public class DefaultDatagramSocketFactory implements DatagramSocketFactory {
    @Override  // org.apache.commons.net.DatagramSocketFactory
    public DatagramSocket createDatagramSocket() throws SocketException {
    }

    @Override  // org.apache.commons.net.DatagramSocketFactory
    public DatagramSocket createDatagramSocket(int v) throws SocketException {
        return new DatagramSocket(v);
    }

    @Override  // org.apache.commons.net.DatagramSocketFactory
    public DatagramSocket createDatagramSocket(int v, InetAddress inetAddress0) throws SocketException {
    }
}

