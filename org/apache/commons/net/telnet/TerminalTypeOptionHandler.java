package org.apache.commons.net.telnet;

public class TerminalTypeOptionHandler extends TelnetOptionHandler {
    protected static final int TERMINAL_TYPE;
    protected static final int TERMINAL_TYPE_IS;
    protected static final int TERMINAL_TYPE_SEND;
    private final String termType;

    public TerminalTypeOptionHandler(String s) {
    }

    public TerminalTypeOptionHandler(String s, boolean z, boolean z1, boolean z2, boolean z3) {
    }

    @Override  // org.apache.commons.net.telnet.TelnetOptionHandler
    public int[] answerSubnegotiation(int[] arr_v, int v) {
    }
}

