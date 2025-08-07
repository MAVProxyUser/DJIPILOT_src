package org.apache.commons.net;

import java.util.EventListener;

public interface ProtocolCommandListener extends EventListener {
    void protocolCommandSent(ProtocolCommandEvent arg1);

    void protocolReplyReceived(ProtocolCommandEvent arg1);
}

