package org.bouncycastle.est;

import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.est.CsrAttrs;
import org.bouncycastle.util.Encodable;

public class CSRAttributesResponse implements Encodable {
    private final CsrAttrs csrAttrs;
    private final HashMap index;

    public CSRAttributesResponse(CsrAttrs csrAttrs0) throws ESTException {
    }

    public CSRAttributesResponse(byte[] arr_b) throws ESTException {
    }

    @Override  // org.bouncycastle.util.Encodable
    public byte[] getEncoded() throws IOException {
    }

    public Collection getRequirements() {
        return this.index.keySet();
    }

    public boolean hasRequirement(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public boolean isAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public boolean isEmpty() {
    }

    private static CsrAttrs parseBytes(byte[] arr_b) throws ESTException {
    }
}

