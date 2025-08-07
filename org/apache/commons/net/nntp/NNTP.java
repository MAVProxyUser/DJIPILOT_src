package org.apache.commons.net.nntp;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import org.apache.commons.net.ProtocolCommandSupport;
import org.apache.commons.net.SocketClient;

public class NNTP extends SocketClient {
    public static final int DEFAULT_PORT;
    private static final String __DEFAULT_ENCODING;
    protected ProtocolCommandSupport _commandSupport_;
    boolean _isAllowedToPost;
    protected BufferedReader _reader_;
    int _replyCode;
    String _replyString;
    protected BufferedWriter _writer_;

    private void __getReply() throws IOException {
    }

    @Override  // org.apache.commons.net.SocketClient
    public void _connectAction_() throws IOException {
    }

    public int article() throws IOException {
    }

    public int article(int v) throws IOException {
    }

    public int article(long v) throws IOException {
        return this.sendCommand(0, Long.toString(v));
    }

    public int article(String s) throws IOException {
    }

    public int authinfoPass(String s) throws IOException {
    }

    public int authinfoUser(String s) throws IOException {
    }

    public int body() throws IOException {
        return this.sendCommand(1);
    }

    public int body(int v) throws IOException {
    }

    public int body(long v) throws IOException {
    }

    public int body(String s) throws IOException {
    }

    @Override  // org.apache.commons.net.SocketClient
    public void disconnect() throws IOException {
    }

    @Override  // org.apache.commons.net.SocketClient
    public ProtocolCommandSupport getCommandSupport() {
    }

    public int getReply() throws IOException {
    }

    public int getReplyCode() {
    }

    public String getReplyString() {
    }

    public int group(String s) throws IOException {
    }

    public int head() throws IOException {
    }

    @Deprecated
    public int head(int v) throws IOException {
        return this.head(((long)v));
    }

    public int head(long v) throws IOException {
    }

    public int head(String s) throws IOException {
    }

    public int help() throws IOException {
    }

    public int ihave(String s) throws IOException {
    }

    public boolean isAllowedToPost() {
    }

    public int last() throws IOException {
    }

    public int list() throws IOException {
    }

    public int listActive(String s) throws IOException {
        return this.sendCommand(7, "ACTIVE " + s);
    }

    public int newgroups(String s, String s1, boolean z, String s2) throws IOException {
    }

    public int newnews(String s, String s1, String s2, boolean z, String s3) throws IOException {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(s);
        stringBuilder0.append(' ');
        stringBuilder0.append(s1);
        stringBuilder0.append(' ');
        stringBuilder0.append(s2);
        if(z) {
            stringBuilder0.append(' ');
            stringBuilder0.append("GMT");
        }
        if(s3 != null) {
            stringBuilder0.append(" <");
            stringBuilder0.append(s3);
            stringBuilder0.append('>');
        }
        return this.sendCommand(9, stringBuilder0.toString());
    }

    public int next() throws IOException {
    }

    public int post() throws IOException {
        return this.sendCommand(11);
    }

    public int quit() throws IOException {
    }

    public int sendCommand(int v) throws IOException {
    }

    public int sendCommand(int v, String s) throws IOException {
    }

    public int sendCommand(String s) throws IOException {
    }

    public int sendCommand(String s, String s1) throws IOException {
    }

    public int stat() throws IOException {
    }

    public int stat(int v) throws IOException {
    }

    public int stat(long v) throws IOException {
    }

    public int stat(String s) throws IOException {
        return this.sendCommand(14, s);
    }

    public int xhdr(String s, String s1) throws IOException {
    }

    public int xover(String s) throws IOException {
        return this.sendCommand(16, s);
    }
}

