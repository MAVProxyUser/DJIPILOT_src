package org.apache.commons.net;

import java.util.EventObject;

public class ProtocolCommandEvent extends EventObject {
    private final String __command;
    private final boolean __isCommand;
    private final String __message;
    private final int __replyCode;
    private static final long serialVersionUID;

    public ProtocolCommandEvent(Object object0, int v, String s) {
    }

    public ProtocolCommandEvent(Object object0, String s, String s1) {
    }

    public String getCommand() {
        return this.__command;
    }

    public String getMessage() {
    }

    public int getReplyCode() {
        return this.__replyCode;
    }

    public boolean isCommand() {
    }

    public boolean isReply() {
    }
}

