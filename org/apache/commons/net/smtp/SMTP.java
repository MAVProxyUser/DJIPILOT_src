package org.apache.commons.net.smtp;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.ArrayList;
import org.apache.commons.net.MalformedServerReplyException;
import org.apache.commons.net.ProtocolCommandListener;
import org.apache.commons.net.ProtocolCommandSupport;
import org.apache.commons.net.SocketClient;

public class SMTP extends SocketClient {
    public static final int DEFAULT_PORT;
    private static final String __DEFAULT_ENCODING;
    protected ProtocolCommandSupport _commandSupport_;
    private boolean _newReplyString;
    BufferedReader _reader;
    private int _replyCode;
    private final ArrayList _replyLines;
    private String _replyString;
    BufferedWriter _writer;
    protected final String encoding;

    public SMTP() {
        this("ISO-8859-1");
    }

    public SMTP(String s) {
    }

    private void __getReply() throws IOException {
        this._newReplyString = true;
        this._replyLines.clear();
        String s = this._reader.readLine();
        if(s != null) {
            int v = s.length();
            if(v >= 3) {
                try {
                    this._replyCode = Integer.parseInt(s.substring(0, 3));
                }
                catch(NumberFormatException unused_ex) {
                    throw new MalformedServerReplyException("Could not parse response code.\nServer Reply: " + s);
                }
                this._replyLines.add(s);
                if(v > 3 && s.charAt(3) == 45) {
                    do {
                        String s1 = this._reader.readLine();
                        if(s1 == null) {
                            throw new SMTPConnectionClosedException("Connection closed without indication.");
                        }
                        this._replyLines.add(s1);
                    }
                    while(s1.length() < 4 || s1.charAt(3) == 45 || !Character.isDigit(s1.charAt(0)));
                }
                this.fireReplyReceived(this._replyCode, this.getReplyString());
                if(this._replyCode != 421) {
                    return;
                }
                throw new SMTPConnectionClosedException("SMTP response 421 received.  Server closed connection.");
            }
            throw new MalformedServerReplyException("Truncated server reply: " + s);
        }
        throw new SMTPConnectionClosedException("Connection closed without indication.");
    }

    private int __sendCommand(int v, String s, boolean z) throws IOException {
        return this.__sendCommand(SMTPCommand.getCommand(v), s, z);
    }

    private int __sendCommand(String s, String s1, boolean z) throws IOException {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(s);
        if(s1 != null) {
            if(z) {
                stringBuilder0.append(' ');
            }
            stringBuilder0.append(s1);
        }
        stringBuilder0.append("\r\n");
        String s2 = stringBuilder0.toString();
        this._writer.write(s2);
        this._writer.flush();
        this.fireCommandSent(s, s2);
        this.__getReply();
        return this._replyCode;
    }

    @Override  // org.apache.commons.net.SocketClient
    public void _connectAction_() throws IOException {
    }

    public int data() throws IOException {
    }

    @Override  // org.apache.commons.net.SocketClient
    public void disconnect() throws IOException {
    }

    public int expn(String s) throws IOException {
    }

    @Override  // org.apache.commons.net.SocketClient
    public ProtocolCommandSupport getCommandSupport() {
    }

    public int getReply() throws IOException {
    }

    public int getReplyCode() {
        return this._replyCode;
    }

    public String getReplyString() {
    }

    public String[] getReplyStrings() {
    }

    public int helo(String s) throws IOException {
        return this.sendCommand(0, s);
    }

    public int help() throws IOException {
    }

    public int help(String s) throws IOException {
    }

    public int mail(String s) throws IOException {
    }

    public int noop() throws IOException {
    }

    public int quit() throws IOException {
        return this.sendCommand(13);
    }

    public int rcpt(String s) throws IOException {
    }

    public void removeProtocolCommandistener(ProtocolCommandListener protocolCommandListener0) {
    }

    public int rset() throws IOException {
        return this.sendCommand(7);
    }

    public int saml(String s) throws IOException {
    }

    public int send(String s) throws IOException {
    }

    public int sendCommand(int v) throws IOException {
        return this.sendCommand(v, null);
    }

    public int sendCommand(int v, String s) throws IOException {
    }

    public int sendCommand(String s) throws IOException {
    }

    public int sendCommand(String s, String s1) throws IOException {
    }

    public int soml(String s) throws IOException {
    }

    public int turn() throws IOException {
        return this.sendCommand(12);
    }

    public int vrfy(String s) throws IOException {
    }
}

