package org.apache.commons.net.ftp;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Reader;
import java.net.InetAddress;
import java.net.SocketException;
import java.util.ArrayList;
import org.apache.commons.net.ProtocolCommandSupport;
import org.apache.commons.net.SocketClient;

public class FTP extends SocketClient {
    public static final int ASCII_FILE_TYPE;
    public static final int BINARY_FILE_TYPE;
    public static final int BLOCK_TRANSFER_MODE;
    public static final int CARRIAGE_CONTROL_TEXT_FORMAT;
    public static final int COMPRESSED_TRANSFER_MODE;
    public static final String DEFAULT_CONTROL_ENCODING;
    public static final int DEFAULT_DATA_PORT;
    public static final int DEFAULT_PORT;
    public static final int EBCDIC_FILE_TYPE;
    public static final int FILE_STRUCTURE;
    public static final int LOCAL_FILE_TYPE;
    public static final int NON_PRINT_TEXT_FORMAT;
    public static final int PAGE_STRUCTURE;
    public static final int RECORD_STRUCTURE;
    public static final int REPLY_CODE_LEN;
    public static final int STREAM_TRANSFER_MODE;
    public static final int TELNET_TEXT_FORMAT;
    private static final String __modes;
    protected ProtocolCommandSupport _commandSupport_;
    protected String _controlEncoding;
    protected BufferedReader _controlInput_;
    protected BufferedWriter _controlOutput_;
    protected boolean _newReplyString;
    protected int _replyCode;
    protected ArrayList _replyLines;
    protected String _replyString;
    protected boolean strictMultilineParsing;
    private boolean strictReplyParsing;

    public FTP() {
        this.strictMultilineParsing = false;
        this.strictReplyParsing = true;
        this.setDefaultPort(21);
        this._replyLines = new ArrayList();
        this._newReplyString = false;
        this._replyString = null;
        this._controlEncoding = "ISO-8859-1";
        this._commandSupport_ = new ProtocolCommandSupport(this);
    }

    private String __buildMessage(String s, String s1) {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(s);
        if(s1 != null) {
            stringBuilder0.append(' ');
            stringBuilder0.append(s1);
        }
        stringBuilder0.append("\r\n");
        return stringBuilder0.toString();
    }

    private void __getReply() throws IOException {
    }

    private void __getReply(boolean z) throws IOException {
    }

    protected void __getReplyNoReport() throws IOException {
    }

    private boolean __lenientCheck(String s) {
    }

    protected void __noop() throws IOException {
    }

    private void __send(String s) throws IOException, FTPConnectionClosedException, SocketException {
    }

    private boolean __strictCheck(String s, String s1) {
    }

    @Override  // org.apache.commons.net.SocketClient
    public void _connectAction_() throws IOException {
        this._connectAction_(null);
    }

    protected void _connectAction_(Reader reader0) throws IOException {
    }

    public int abor() throws IOException {
        return this.sendCommand(FTPCmd.ABOR);
    }

    public int acct(String s) throws IOException {
    }

    public int allo(int v) throws IOException {
    }

    public int allo(int v, int v1) throws IOException {
    }

    public int appe(String s) throws IOException {
        return this.sendCommand(FTPCmd.APPE, s);
    }

    public int cdup() throws IOException {
    }

    public int cwd(String s) throws IOException {
    }

    public int dele(String s) throws IOException {
    }

    @Override  // org.apache.commons.net.SocketClient
    public void disconnect() throws IOException {
    }

    public int eprt(InetAddress inetAddress0, int v) throws IOException {
    }

    public int epsv() throws IOException {
    }

    public int feat() throws IOException {
        return this.sendCommand(FTPCmd.FEAT);
    }

    @Override  // org.apache.commons.net.SocketClient
    public ProtocolCommandSupport getCommandSupport() {
    }

    public String getControlEncoding() {
    }

    public int getReply() throws IOException {
    }

    public int getReplyCode() {
    }

    public String getReplyString() {
        if(!this._newReplyString) {
            return this._replyString;
        }
        StringBuilder stringBuilder0 = new StringBuilder(0x100);
        for(Object object0: this._replyLines) {
            stringBuilder0.append(((String)object0));
            stringBuilder0.append("\r\n");
        }
        this._newReplyString = false;
        String s = stringBuilder0.toString();
        this._replyString = s;
        return s;
    }

    public String[] getReplyStrings() {
        return (String[])this._replyLines.toArray(new String[this._replyLines.size()]);
    }

    public int help() throws IOException {
    }

    public int help(String s) throws IOException {
    }

    public boolean isStrictMultilineParsing() {
    }

    public boolean isStrictReplyParsing() {
    }

    public int list() throws IOException {
    }

    public int list(String s) throws IOException {
        return this.sendCommand(FTPCmd.LIST, s);
    }

    public int mdtm(String s) throws IOException {
    }

    public int mfmt(String s, String s1) throws IOException {
    }

    public int mkd(String s) throws IOException {
    }

    public int mlsd() throws IOException {
    }

    public int mlsd(String s) throws IOException {
    }

    public int mlst() throws IOException {
    }

    public int mlst(String s) throws IOException {
    }

    public int mode(int v) throws IOException {
        return this.sendCommand(FTPCmd.MODE, "AEILNTCFRPSBC".substring(v, v + 1));
    }

    public int nlst() throws IOException {
    }

    public int nlst(String s) throws IOException {
    }

    public int noop() throws IOException {
        return this.sendCommand(FTPCmd.NOOP);
    }

    public int pass(String s) throws IOException {
    }

    public int pasv() throws IOException {
    }

    public int port(InetAddress inetAddress0, int v) throws IOException {
    }

    public int pwd() throws IOException {
    }

    public int quit() throws IOException {
    }

    public int rein() throws IOException {
        return this.sendCommand(FTPCmd.REIN);
    }

    public int rest(String s) throws IOException {
    }

    public int retr(String s) throws IOException {
    }

    public int rmd(String s) throws IOException {
    }

    public int rnfr(String s) throws IOException {
    }

    public int rnto(String s) throws IOException {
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

    public int sendCommand(FTPCmd fTPCmd0) throws IOException {
    }

    public int sendCommand(FTPCmd fTPCmd0, String s) throws IOException {
        return this.sendCommand(fTPCmd0.getCommand(), s);
    }

    public void setControlEncoding(String s) {
    }

    public void setStrictMultilineParsing(boolean z) {
    }

    public void setStrictReplyParsing(boolean z) {
    }

    public int site(String s) throws IOException {
    }

    public int smnt(String s) throws IOException {
        return this.sendCommand(FTPCmd.SMNT, s);
    }

    public int stat() throws IOException {
    }

    public int stat(String s) throws IOException {
    }

    public int stor(String s) throws IOException {
    }

    public int stou() throws IOException {
    }

    public int stou(String s) throws IOException {
    }

    public int stru(int v) throws IOException {
    }

    public int syst() throws IOException {
    }

    public int type(int v) throws IOException {
    }

    public int type(int v, int v1) throws IOException {
    }

    public int user(String s) throws IOException {
    }
}

