package org.apache.commons.net.telnet;

public abstract class TelnetOptionHandler {
    private boolean acceptLocal;
    private boolean acceptRemote;
    private boolean doFlag;
    private boolean initialLocal;
    private boolean initialRemote;
    private int optionCode;
    private boolean willFlag;

    public TelnetOptionHandler(int v, boolean z, boolean z1, boolean z2, boolean z3) {
        this.optionCode = -1;
        this.initialLocal = false;
        this.initialRemote = false;
        this.acceptLocal = false;
        this.acceptRemote = false;
        this.doFlag = false;
        this.willFlag = false;
        this.optionCode = v;
        this.initialLocal = z;
        this.initialRemote = z1;
        this.acceptLocal = z2;
        this.acceptRemote = z3;
    }

    public int[] answerSubnegotiation(int[] arr_v, int v) {
    }

    public boolean getAcceptLocal() {
    }

    public boolean getAcceptRemote() {
    }

    boolean getDo() {
    }

    public boolean getInitLocal() {
    }

    public boolean getInitRemote() {
    }

    public int getOptionCode() {
    }

    boolean getWill() {
    }

    public void setAcceptLocal(boolean z) {
    }

    public void setAcceptRemote(boolean z) {
        this.acceptRemote = z;
    }

    void setDo(boolean z) {
    }

    public void setInitLocal(boolean z) {
    }

    public void setInitRemote(boolean z) {
    }

    void setWill(boolean z) {
    }

    public int[] startSubnegotiationLocal() {
        return null;
    }

    public int[] startSubnegotiationRemote() {
    }
}

