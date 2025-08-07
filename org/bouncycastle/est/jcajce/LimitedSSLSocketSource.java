package org.bouncycastle.est.jcajce;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.est.LimitedSource;
import org.bouncycastle.est.Source;
import org.bouncycastle.est.TLSUniqueProvider;

class LimitedSSLSocketSource implements LimitedSource, Source, TLSUniqueProvider {
    private final Long absoluteReadLimit;
    private final ChannelBindingProvider bindingProvider;
    protected final SSLSocket socket;

    public LimitedSSLSocketSource(SSLSocket sSLSocket0, ChannelBindingProvider channelBindingProvider0, Long long0) {
    }

    @Override  // org.bouncycastle.est.Source
    public void close() throws IOException {
    }

    @Override  // org.bouncycastle.est.LimitedSource
    public Long getAbsoluteReadLimit() {
    }

    @Override  // org.bouncycastle.est.Source
    public InputStream getInputStream() throws IOException {
    }

    @Override  // org.bouncycastle.est.Source
    public OutputStream getOutputStream() throws IOException {
        return this.socket.getOutputStream();
    }

    @Override  // org.bouncycastle.est.Source
    public Object getSession() {
    }

    public SSLSession getSession() {
    }

    @Override  // org.bouncycastle.est.TLSUniqueProvider
    public byte[] getTLSUnique() {
    }

    @Override  // org.bouncycastle.est.TLSUniqueProvider
    public boolean isTLSUniqueAvailable() {
    }
}

