package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Vector;
import org.bouncycastle.asn1.x509.Extensions;

public class OCSPStatusRequest {
    protected Extensions requestExtensions;
    protected Vector responderIDList;

    public OCSPStatusRequest(Vector vector0, Extensions extensions0) {
        this.responderIDList = vector0;
        this.requestExtensions = extensions0;
    }

    public void encode(OutputStream outputStream0) throws IOException {
    }

    public Extensions getRequestExtensions() {
        return this.requestExtensions;
    }

    public Vector getResponderIDList() {
    }

    public static OCSPStatusRequest parse(InputStream inputStream0) throws IOException {
    }
}

