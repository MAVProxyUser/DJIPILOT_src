package org.apache.commons.net.telnet;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class TelnetClient extends Telnet {
    private InputStream __input;
    private OutputStream __output;
    private TelnetInputListener inputListener;
    protected boolean readerThread;

    public TelnetClient() {
        super("VT100");
        this.readerThread = true;
        this.__input = null;
        this.__output = null;
    }

    public TelnetClient(String s) {
    }

    void _closeOutputStream() throws IOException {
    }

    @Override  // org.apache.commons.net.telnet.Telnet
    public void _connectAction_() throws IOException {
    }

    void _flushOutputStream() throws IOException {
        this._output_.flush();
    }

    @Override  // org.apache.commons.net.telnet.Telnet
    public void addOptionHandler(TelnetOptionHandler telnetOptionHandler0) throws InvalidTelnetOptionException, IOException {
    }

    @Override  // org.apache.commons.net.telnet.Telnet
    public void deleteOptionHandler(int v) throws InvalidTelnetOptionException, IOException {
    }

    @Override  // org.apache.commons.net.SocketClient
    public void disconnect() throws IOException {
    }

    public InputStream getInputStream() {
    }

    public boolean getLocalOptionState(int v) {
    }

    public OutputStream getOutputStream() {
    }

    public boolean getReaderThread() {
    }

    public boolean getRemoteOptionState(int v) {
    }

    void notifyInputListener() {
    }

    public void registerInputListener(TelnetInputListener telnetInputListener0) {
    }

    @Override  // org.apache.commons.net.telnet.Telnet
    public void registerNotifHandler(TelnetNotificationHandler telnetNotificationHandler0) {
    }

    public void registerSpyStream(OutputStream outputStream0) {
    }

    public boolean sendAYT(long v) throws IOException, IllegalArgumentException, InterruptedException {
        return this._sendAYT(v);
    }

    public void sendCommand(byte b) throws IOException, IllegalArgumentException {
    }

    public void sendSubnegotiation(int[] arr_v) throws IOException, IllegalArgumentException {
    }

    public void setReaderThread(boolean z) {
    }

    public void stopSpyStream() {
    }

    public void unregisterInputListener() {
    }

    @Override  // org.apache.commons.net.telnet.Telnet
    public void unregisterNotifHandler() {
        super.unregisterNotifHandler();
    }
}

