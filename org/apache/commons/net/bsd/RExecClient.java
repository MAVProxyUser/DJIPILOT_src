package org.apache.commons.net.bsd;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.commons.net.SocketClient;

public class RExecClient extends SocketClient {
    public static final int DEFAULT_PORT;
    protected static final char NULL_CHAR;
    private boolean __remoteVerificationEnabled;
    protected InputStream _errorStream_;

    InputStream _createErrorStream() throws IOException {
    }

    @Override  // org.apache.commons.net.SocketClient
    public void disconnect() throws IOException {
    }

    public InputStream getErrorStream() {
        return this._errorStream_;
    }

    public InputStream getInputStream() {
    }

    public OutputStream getOutputStream() {
    }

    public final boolean isRemoteVerificationEnabled() {
    }

    public void rexec(String s, String s1, String s2) throws IOException {
    }

    public void rexec(String s, String s1, String s2, boolean z) throws IOException {
    }

    public final void setRemoteVerificationEnabled(boolean z) {
    }
}

