package org.apache.commons.net.telnet;

public class WindowSizeOptionHandler extends TelnetOptionHandler {
    protected static final int WINDOW_SIZE;
    private int m_nHeight;
    private int m_nWidth;

    public WindowSizeOptionHandler(int v, int v1) {
    }

    public WindowSizeOptionHandler(int v, int v1, boolean z, boolean z1, boolean z2, boolean z3) {
    }

    @Override  // org.apache.commons.net.telnet.TelnetOptionHandler
    public int[] startSubnegotiationLocal() {
    }
}

