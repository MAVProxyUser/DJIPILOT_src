package org.apache.commons.net;

import java.io.PrintStream;
import java.io.PrintWriter;

public class PrintCommandListener implements ProtocolCommandListener {
    private final boolean __directionMarker;
    private final char __eolMarker;
    private final boolean __nologin;
    private final PrintWriter __writer;

    public PrintCommandListener(PrintStream printStream0) {
    }

    public PrintCommandListener(PrintStream printStream0, boolean z) {
    }

    public PrintCommandListener(PrintStream printStream0, boolean z, char c) {
    }

    public PrintCommandListener(PrintStream printStream0, boolean z, char c, boolean z1) {
    }

    public PrintCommandListener(PrintWriter printWriter0) {
        this(printWriter0, false);
    }

    public PrintCommandListener(PrintWriter printWriter0, boolean z) {
    }

    public PrintCommandListener(PrintWriter printWriter0, boolean z, char c) {
    }

    public PrintCommandListener(PrintWriter printWriter0, boolean z, char c, boolean z1) {
    }

    private String getPrintableString(String s) {
    }

    @Override  // org.apache.commons.net.ProtocolCommandListener
    public void protocolCommandSent(ProtocolCommandEvent protocolCommandEvent0) {
    }

    @Override  // org.apache.commons.net.ProtocolCommandListener
    public void protocolReplyReceived(ProtocolCommandEvent protocolCommandEvent0) {
    }
}

