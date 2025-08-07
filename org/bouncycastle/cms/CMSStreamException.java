package org.bouncycastle.cms;

import java.io.IOException;

public class CMSStreamException extends IOException {
    private final Throwable underlying;

    CMSStreamException(String s) {
    }

    CMSStreamException(String s, Throwable throwable0) {
    }

    @Override
    public Throwable getCause() {
    }
}

