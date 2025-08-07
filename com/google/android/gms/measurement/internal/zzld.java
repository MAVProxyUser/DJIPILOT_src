package com.google.android.gms.measurement.internal;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

final class zzld extends SSLSocketFactory {
    private final SSLSocketFactory zza;

    zzld() {
    }

    private zzld(SSLSocketFactory sSLSocketFactory0) {
    }

    @Override  // javax.net.SocketFactory
    public final Socket createSocket() throws IOException {
    }

    @Override  // javax.net.SocketFactory
    public final Socket createSocket(String s, int v) throws IOException {
    }

    @Override  // javax.net.SocketFactory
    public final Socket createSocket(String s, int v, InetAddress inetAddress0, int v1) throws IOException {
        return this.zza(((SSLSocket)this.zza.createSocket(s, v, inetAddress0, v1)));
    }

    @Override  // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress0, int v) throws IOException {
        return this.zza(((SSLSocket)this.zza.createSocket(inetAddress0, v)));
    }

    @Override  // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress0, int v, InetAddress inetAddress1, int v1) throws IOException {
        return this.zza(((SSLSocket)this.zza.createSocket(inetAddress0, v, inetAddress1, v1)));
    }

    @Override  // javax.net.ssl.SSLSocketFactory
    public final Socket createSocket(Socket socket0, String s, int v, boolean z) throws IOException {
    }

    @Override  // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
    }

    @Override  // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
    }

    private final SSLSocket zza(SSLSocket sSLSocket0) {
    }
}

