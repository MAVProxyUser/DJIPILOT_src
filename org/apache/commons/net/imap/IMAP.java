package org.apache.commons.net.imap;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.List;
import org.apache.commons.net.SocketClient;

public class IMAP extends SocketClient {
    public interface IMAPChunkListener {
        boolean chunkReceived(IMAP arg1);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class IMAPState extends Enum {
        private static final IMAPState[] $VALUES;
        public static final enum IMAPState AUTH_STATE;
        public static final enum IMAPState DISCONNECTED_STATE;
        public static final enum IMAPState LOGOUT_STATE;
        public static final enum IMAPState NOT_AUTH_STATE;

        static {
        }

        private IMAPState(String s, int v) {
        }

        public static IMAPState valueOf(String s) {
        }

        public static IMAPState[] values() {
        }
    }

    public static final int DEFAULT_PORT;
    public static final IMAPChunkListener TRUE_CHUNK_LISTENER;
    protected static final String __DEFAULT_ENCODING;
    private volatile IMAPChunkListener __chunkListener;
    private IMAPState __state;
    protected BufferedWriter __writer;
    private final char[] _initialID;
    protected BufferedReader _reader;
    private int _replyCode;
    private final List _replyLines;

    static {
    }

    private void __getReply() throws IOException {
    }

    private void __getReply(boolean z) throws IOException {
    }

    @Override  // org.apache.commons.net.SocketClient
    public void _connectAction_() throws IOException {
    }

    @Override  // org.apache.commons.net.SocketClient
    public void disconnect() throws IOException {
    }

    public boolean doCommand(IMAPCommand iMAPCommand0) throws IOException {
        return IMAPReply.isSuccess(this.sendCommand(iMAPCommand0));
    }

    public boolean doCommand(IMAPCommand iMAPCommand0, String s) throws IOException {
    }

    @Override  // org.apache.commons.net.SocketClient
    public void fireReplyReceived(int v, String s) {
    }

    protected String generateCommandID() {
        String s = new String(this._initialID);
        int v = this._initialID.length - 1;
        int v1 = 1;
        while(v1 != 0 && v >= 0) {
            char[] arr_c = this._initialID;
            if(arr_c[v] == 90) {
                arr_c[v] = 'A';
            }
            else {
                arr_c[v] = (char)(arr_c[v] + 1);
                v1 = 0;
            }
            --v;
        }
        return s;
    }

    public String getReplyString() {
    }

    public String[] getReplyStrings() {
    }

    public IMAPState getState() {
    }

    public int sendCommand(String s) throws IOException {
    }

    public int sendCommand(String s, String s1) throws IOException {
    }

    public int sendCommand(IMAPCommand iMAPCommand0) throws IOException {
    }

    public int sendCommand(IMAPCommand iMAPCommand0, String s) throws IOException {
        return this.sendCommand(iMAPCommand0.getIMAPCommand(), s);
    }

    private int sendCommandWithID(String s, String s1, String s2) throws IOException {
    }

    public int sendData(String s) throws IOException {
    }

    public void setChunkListener(IMAPChunkListener iMAP$IMAPChunkListener0) {
    }

    protected void setState(IMAPState iMAP$IMAPState0) {
    }

    final class org.apache.commons.net.imap.IMAP.1 implements IMAPChunkListener {
        @Override  // org.apache.commons.net.imap.IMAP$IMAPChunkListener
        public boolean chunkReceived(IMAP iMAP0) {
        }
    }

}

