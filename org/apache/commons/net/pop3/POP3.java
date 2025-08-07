package org.apache.commons.net.pop3;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.List;
import org.apache.commons.net.ProtocolCommandListener;
import org.apache.commons.net.ProtocolCommandSupport;
import org.apache.commons.net.SocketClient;

public class POP3 extends SocketClient {
    public static final int AUTHORIZATION_STATE;
    public static final int DEFAULT_PORT;
    public static final int DISCONNECTED_STATE;
    public static final int TRANSACTION_STATE;
    public static final int UPDATE_STATE;
    static final String _DEFAULT_ENCODING;
    static final String _ERROR;
    static final String _OK;
    static final String _OK_INT;
    private int __popState;
    protected ProtocolCommandSupport _commandSupport_;
    String _lastReplyLine;
    BufferedReader _reader;
    int _replyCode;
    List _replyLines;
    BufferedWriter _writer;

    private void __getReply() throws IOException {
    }

    @Override  // org.apache.commons.net.SocketClient
    public void _connectAction_() throws IOException {
    }

    @Override  // org.apache.commons.net.SocketClient
    public void disconnect() throws IOException {
    }

    public void getAdditionalReply() throws IOException {
        for(String s = this._reader.readLine(); s != null; s = this._reader.readLine()) {
            this._replyLines.add(s);
            if(s.equals(".")) {
                return;
            }
        }
    }

    @Override  // org.apache.commons.net.SocketClient
    public ProtocolCommandSupport getCommandSupport() {
    }

    public String getReplyString() {
    }

    public String[] getReplyStrings() {
    }

    public int getState() {
    }

    public void removeProtocolCommandistener(ProtocolCommandListener protocolCommandListener0) {
    }

    public int sendCommand(int v) throws IOException {
    }

    public int sendCommand(int v, String s) throws IOException {
        return this.sendCommand(POP3Command._commands[v], s);
    }

    public int sendCommand(String s) throws IOException {
    }

    public int sendCommand(String s, String s1) throws IOException {
    }

    public void setState(int v) {
    }
}

