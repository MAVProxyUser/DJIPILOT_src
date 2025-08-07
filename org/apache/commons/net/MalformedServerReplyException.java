package org.apache.commons.net;

import java.io.IOException;

public class MalformedServerReplyException extends IOException {
    private static final long serialVersionUID;

    public MalformedServerReplyException() {
    }

    public MalformedServerReplyException(String s) {
        super(s);
    }
}

