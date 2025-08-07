package org.apache.commons.net;

import java.io.Serializable;
import org.apache.commons.net.util.ListenerList;

public class ProtocolCommandSupport implements Serializable {
    private final ListenerList __listeners;
    private final Object __source;
    private static final long serialVersionUID;

    public ProtocolCommandSupport(Object object0) {
        this.__listeners = new ListenerList();
        this.__source = object0;
    }

    public void addProtocolCommandListener(ProtocolCommandListener protocolCommandListener0) {
    }

    public void fireCommandSent(String s, String s1) {
    }

    public void fireReplyReceived(int v, String s) {
    }

    public int getListenerCount() {
    }

    public void removeProtocolCommandListener(ProtocolCommandListener protocolCommandListener0) {
    }
}

