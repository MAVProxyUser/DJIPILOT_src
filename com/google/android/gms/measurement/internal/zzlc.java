package com.google.android.gms.measurement.internal;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.SocketAddress;
import java.net.SocketException;
import java.nio.channels.SocketChannel;
import javax.net.ssl.HandshakeCompletedListener;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;

final class zzlc extends SSLSocket {
    private final SSLSocket zza;

    zzlc(zzld zzld0, SSLSocket sSLSocket0) {
    }

    @Override  // javax.net.ssl.SSLSocket
    public final void addHandshakeCompletedListener(HandshakeCompletedListener handshakeCompletedListener0) {
    }

    @Override
    public final void bind(SocketAddress socketAddress0) throws IOException {
    }

    @Override
    public final void close() throws IOException {
    }

    @Override
    public final void connect(SocketAddress socketAddress0) throws IOException {
    }

    @Override
    public final void connect(SocketAddress socketAddress0, int v) throws IOException {
    }

    @Override
    public final boolean equals(Object object0) {
    }

    @Override
    public final SocketChannel getChannel() {
    }

    @Override  // javax.net.ssl.SSLSocket
    public final boolean getEnableSessionCreation() {
    }

    @Override  // javax.net.ssl.SSLSocket
    public final String[] getEnabledCipherSuites() {
        return this.zza.getEnabledCipherSuites();
    }

    @Override  // javax.net.ssl.SSLSocket
    public final String[] getEnabledProtocols() {
    }

    @Override
    public final InetAddress getInetAddress() {
    }

    @Override
    public final InputStream getInputStream() throws IOException {
    }

    @Override
    public final boolean getKeepAlive() throws SocketException {
    }

    @Override
    public final InetAddress getLocalAddress() {
    }

    @Override
    public final int getLocalPort() {
    }

    @Override
    public final SocketAddress getLocalSocketAddress() {
    }

    @Override  // javax.net.ssl.SSLSocket
    public final boolean getNeedClientAuth() {
    }

    @Override
    public final boolean getOOBInline() throws SocketException {
    }

    @Override
    public final OutputStream getOutputStream() throws IOException {
        return this.zza.getOutputStream();
    }

    @Override
    public final int getPort() {
    }

    @Override
    public final int getReceiveBufferSize() throws SocketException {
    }

    @Override
    public final SocketAddress getRemoteSocketAddress() {
        return this.zza.getRemoteSocketAddress();
    }

    @Override
    public final boolean getReuseAddress() throws SocketException {
    }

    @Override
    public final int getSendBufferSize() throws SocketException {
    }

    @Override  // javax.net.ssl.SSLSocket
    public final SSLSession getSession() {
        return this.zza.getSession();
    }

    @Override
    public final int getSoLinger() throws SocketException {
    }

    @Override
    public final int getSoTimeout() throws SocketException {
    }

    @Override  // javax.net.ssl.SSLSocket
    public final String[] getSupportedCipherSuites() {
    }

    @Override  // javax.net.ssl.SSLSocket
    public final String[] getSupportedProtocols() {
    }

    @Override
    public final boolean getTcpNoDelay() throws SocketException {
    }

    @Override
    public final int getTrafficClass() throws SocketException {
    }

    @Override  // javax.net.ssl.SSLSocket
    public final boolean getUseClientMode() {
        return this.zza.getUseClientMode();
    }

    @Override  // javax.net.ssl.SSLSocket
    public final boolean getWantClientAuth() {
    }

    @Override
    public final boolean isBound() {
        return this.zza.isBound();
    }

    @Override
    public final boolean isClosed() {
        return this.zza.isClosed();
    }

    @Override
    public final boolean isConnected() {
    }

    @Override
    public final boolean isInputShutdown() {
    }

    @Override
    public final boolean isOutputShutdown() {
    }

    @Override  // javax.net.ssl.SSLSocket
    public final void removeHandshakeCompletedListener(HandshakeCompletedListener handshakeCompletedListener0) {
        this.zza.removeHandshakeCompletedListener(handshakeCompletedListener0);
    }

    @Override
    public final void sendUrgentData(int v) throws IOException {
    }

    @Override  // javax.net.ssl.SSLSocket
    public final void setEnableSessionCreation(boolean z) {
    }

    @Override  // javax.net.ssl.SSLSocket
    public final void setEnabledCipherSuites(String[] arr_s) {
    }

    @Override  // javax.net.ssl.SSLSocket
    public final void setEnabledProtocols(String[] arr_s) {
    }

    @Override
    public final void setKeepAlive(boolean z) throws SocketException {
    }

    @Override  // javax.net.ssl.SSLSocket
    public final void setNeedClientAuth(boolean z) {
    }

    @Override
    public final void setOOBInline(boolean z) throws SocketException {
    }

    @Override
    public final void setPerformancePreferences(int v, int v1, int v2) {
    }

    @Override
    public final void setReceiveBufferSize(int v) throws SocketException {
    }

    @Override
    public final void setReuseAddress(boolean z) throws SocketException {
    }

    @Override
    public final void setSendBufferSize(int v) throws SocketException {
    }

    @Override
    public final void setSoLinger(boolean z, int v) throws SocketException {
    }

    @Override
    public final void setSoTimeout(int v) throws SocketException {
    }

    @Override
    public final void setTcpNoDelay(boolean z) throws SocketException {
    }

    @Override
    public final void setTrafficClass(int v) throws SocketException {
    }

    @Override  // javax.net.ssl.SSLSocket
    public final void setUseClientMode(boolean z) {
    }

    @Override  // javax.net.ssl.SSLSocket
    public final void setWantClientAuth(boolean z) {
        this.zza.setWantClientAuth(z);
    }

    @Override
    public final void shutdownInput() throws IOException {
        this.zza.shutdownInput();
    }

    @Override
    public final void shutdownOutput() throws IOException {
    }

    @Override  // javax.net.ssl.SSLSocket
    public final void startHandshake() throws IOException {
    }

    @Override  // javax.net.ssl.SSLSocket
    public final String toString() {
    }
}

