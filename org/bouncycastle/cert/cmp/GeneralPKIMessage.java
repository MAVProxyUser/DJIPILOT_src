package org.bouncycastle.cert.cmp;

import java.io.IOException;
import org.bouncycastle.asn1.cmp.PKIBody;
import org.bouncycastle.asn1.cmp.PKIHeader;
import org.bouncycastle.asn1.cmp.PKIMessage;

public class GeneralPKIMessage {
    private final PKIMessage pkiMessage;

    public GeneralPKIMessage(PKIMessage pKIMessage0) {
    }

    public GeneralPKIMessage(byte[] arr_b) throws IOException {
    }

    public PKIBody getBody() {
    }

    public PKIHeader getHeader() {
    }

    public boolean hasProtection() {
    }

    private static PKIMessage parseBytes(byte[] arr_b) throws IOException {
    }

    public PKIMessage toASN1Structure() {
    }
}

