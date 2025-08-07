package org.apache.commons.net.smtp;

import java.io.IOException;

public final class SMTPConnectionClosedException extends IOException {
    private static final long serialVersionUID;

    public SMTPConnectionClosedException() {
    }

    public SMTPConnectionClosedException(String s) {
        super(s);
    }
}

