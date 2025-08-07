package org.bouncycastle.crypto.tls;

import java.io.IOException;

public class TlsFatalAlert extends IOException {
    protected Throwable alertCause;
    protected short alertDescription;
    private static final long serialVersionUID;

    public TlsFatalAlert(short v) {
    }

    public TlsFatalAlert(short v, Throwable throwable0) {
    }

    public short getAlertDescription() {
        return this.alertDescription;
    }

    @Override
    public Throwable getCause() {
    }
}

