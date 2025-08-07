package org.apache.commons.net.telnet;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.commons.net.SocketClient;

class Telnet extends SocketClient {
    static final int DEFAULT_PORT;
    protected static final int TERMINAL_TYPE;
    protected static final int TERMINAL_TYPE_IS;
    protected static final int TERMINAL_TYPE_SEND;
    static final byte[] _COMMAND_AYT;
    static final byte[] _COMMAND_DO;
    static final byte[] _COMMAND_DONT;
    static final byte[] _COMMAND_IS;
    static final byte[] _COMMAND_SB;
    static final byte[] _COMMAND_SE;
    static final byte[] _COMMAND_WILL;
    static final byte[] _COMMAND_WONT;
    static final int _DO_MASK;
    static final int _REQUESTED_DO_MASK;
    static final int _REQUESTED_WILL_MASK;
    static final int _WILL_MASK;
    private TelnetNotificationHandler __notifhand;
    int[] _doResponse;
    int[] _options;
    int[] _willResponse;
    private volatile boolean aytFlag;
    private final Object aytMonitor;
    static final boolean debug;
    static final boolean debugoptions;
    private final TelnetOptionHandler[] optionHandlers;
    private volatile OutputStream spyStream;
    private String terminalType;

    static {
    }

    Telnet() {
    }

    Telnet(String s) {
    }

    @Override  // org.apache.commons.net.SocketClient
    public void _connectAction_() throws IOException {
    }

    final void _processAYTResponse() {
        Object object0;
        synchronized(this) {
            if(!this.aytFlag) {
                object0 = this.aytMonitor;
                __monitor_enter(object0);
                goto label_4;
            }
            goto label_14;
        }
        try {
        label_4:
            this.aytFlag = true;
            this.aytMonitor.notifyAll();
            __monitor_exit(object0);
            goto label_14;
        label_9:
            __monitor_exit(object0);
        }
        catch(Throwable throwable1) {
            goto label_9;
        }
        try {
            throw throwable1;
        }
        catch(Throwable throwable0) {
        }
        __monitor_exit(this);
        throw throwable0;
    label_14:
        __monitor_exit(this);
    }

    void _processCommand(int v) {
        TelnetNotificationHandler telnetNotificationHandler0 = this.__notifhand;
        if(telnetNotificationHandler0 != null) {
            telnetNotificationHandler0.receivedNegotiation(5, v);
        }
    }

    void _processDo(int v) throws IOException {
        TelnetNotificationHandler telnetNotificationHandler0 = this.__notifhand;
        if(telnetNotificationHandler0 != null) {
            telnetNotificationHandler0.receivedNegotiation(1, v);
        }
        boolean z = false;
        TelnetOptionHandler[] arr_telnetOptionHandler = this.optionHandlers;
        if(arr_telnetOptionHandler[v] != null) {
            z = arr_telnetOptionHandler[v].getAcceptLocal();
        }
        else if(v == 24 && (this.terminalType != null && this.terminalType.length() > 0)) {
            z = true;
        }
        int[] arr_v = this._willResponse;
        if(arr_v[v] > 0) {
            --arr_v[v];
            if(arr_v[v] > 0 && (this._stateIsWill(v))) {
                --this._willResponse[v];
            }
        }
        if(this._willResponse[v] == 0 && (this._requestedWont(v))) {
            if(z) {
                this._setWantWill(v);
                this._sendWill(v);
            }
            else {
                ++this._willResponse[v];
                this._sendWont(v);
            }
        }
        this._setWill(v);
    }

    void _processDont(int v) throws IOException {
        TelnetNotificationHandler telnetNotificationHandler0 = this.__notifhand;
        if(telnetNotificationHandler0 != null) {
            telnetNotificationHandler0.receivedNegotiation(2, v);
        }
        int[] arr_v = this._willResponse;
        if(arr_v[v] > 0) {
            --arr_v[v];
            if(arr_v[v] > 0 && (this._stateIsWont(v))) {
                --this._willResponse[v];
            }
        }
        if(this._willResponse[v] == 0 && (this._requestedWill(v))) {
            if((this._stateIsWill(v)) || (this._requestedWill(v))) {
                this._sendWont(v);
            }
            this._setWantWont(v);
        }
        this._setWont(v);
    }

    void _processSuboption(int[] arr_v, int v) throws IOException {
    }

    void _processWill(int v) throws IOException {
        TelnetNotificationHandler telnetNotificationHandler0 = this.__notifhand;
        if(telnetNotificationHandler0 != null) {
            telnetNotificationHandler0.receivedNegotiation(3, v);
        }
        boolean z = false;
        TelnetOptionHandler[] arr_telnetOptionHandler = this.optionHandlers;
        if(arr_telnetOptionHandler[v] != null) {
            z = arr_telnetOptionHandler[v].getAcceptRemote();
        }
        int[] arr_v = this._doResponse;
        if(arr_v[v] > 0) {
            --arr_v[v];
            if(arr_v[v] > 0 && (this._stateIsDo(v))) {
                --this._doResponse[v];
            }
        }
        if(this._doResponse[v] == 0 && (this._requestedDont(v))) {
            if(z) {
                this._setWantDo(v);
                this._sendDo(v);
            }
            else {
                ++this._doResponse[v];
                this._sendDont(v);
            }
        }
        this._setDo(v);
    }

    void _processWont(int v) throws IOException {
    }

    void _registerSpyStream(OutputStream outputStream0) {
    }

    final void _requestDo(int v) throws IOException {
    }

    final void _requestDont(int v) throws IOException {
    }

    final void _requestWill(int v) throws IOException {
    }

    final void _requestWont(int v) throws IOException {
        synchronized(this) {
            if(this._willResponse[v] == 0 && (this._stateIsWont(v)) || (this._requestedWont(v))) {
                return;
            }
            goto label_4;
        }
        return;
        try {
        label_4:
            this._setWantWont(v);
            ++this._doResponse[v];
            this._sendWont(v);
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
    }

    boolean _requestedDo(int v) {
    }

    boolean _requestedDont(int v) {
    }

    boolean _requestedWill(int v) {
    }

    boolean _requestedWont(int v) {
        return this._requestedWill(v) ^ 1;
    }

    final boolean _sendAYT(long v) throws IOException, IllegalArgumentException, InterruptedException {
    }

    final void _sendByte(int v) throws IOException {
    }

    final void _sendCommand(byte b) throws IOException {
    }

    final void _sendDo(int v) throws IOException {
    }

    final void _sendDont(int v) throws IOException {
    }

    final void _sendSubnegotiation(int[] arr_v) throws IOException {
    }

    final void _sendTerminalType() throws IOException {
    }

    final void _sendWill(int v) throws IOException {
    }

    final void _sendWont(int v) throws IOException {
    }

    void _setDo(int v) throws IOException {
    }

    void _setDont(int v) {
    }

    void _setWantDo(int v) {
        this._options[v] |= 8;
    }

    void _setWantDont(int v) {
        this._options[v] &= -9;
    }

    void _setWantWill(int v) {
    }

    void _setWantWont(int v) {
    }

    void _setWill(int v) throws IOException {
    }

    void _setWont(int v) {
    }

    void _spyRead(int v) {
    }

    void _spyWrite(int v) {
    }

    boolean _stateIsDo(int v) {
        return (this._options[v] & 2) != 0;
    }

    boolean _stateIsDont(int v) {
    }

    boolean _stateIsWill(int v) {
    }

    boolean _stateIsWont(int v) {
    }

    void _stopSpyStream() {
    }

    void addOptionHandler(TelnetOptionHandler telnetOptionHandler0) throws InvalidTelnetOptionException, IOException {
    }

    void deleteOptionHandler(int v) throws InvalidTelnetOptionException, IOException {
        if(TelnetOption.isValidOption(v)) {
            TelnetOptionHandler[] arr_telnetOptionHandler = this.optionHandlers;
            if(arr_telnetOptionHandler[v] != null) {
                TelnetOptionHandler telnetOptionHandler0 = arr_telnetOptionHandler[v];
                arr_telnetOptionHandler[v] = null;
                if(telnetOptionHandler0.getWill()) {
                    this._requestWont(v);
                }
                if(telnetOptionHandler0.getDo()) {
                    this._requestDont(v);
                }
                return;
            }
            throw new InvalidTelnetOptionException("Unregistered option", v);
        }
        throw new InvalidTelnetOptionException("Invalid Option Code", v);
    }

    public void registerNotifHandler(TelnetNotificationHandler telnetNotificationHandler0) {
    }

    public void unregisterNotifHandler() {
    }
}

