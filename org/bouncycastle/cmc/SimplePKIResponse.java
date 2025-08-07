package org.bouncycastle.cmc;

import java.io.IOException;
import org.bouncycastle.asn1.cms.ContentInfo;
import org.bouncycastle.cms.CMSSignedData;
import org.bouncycastle.util.Encodable;
import org.bouncycastle.util.Store;

public class SimplePKIResponse implements Encodable {
    private final CMSSignedData certificateResponse;

    public SimplePKIResponse(ContentInfo contentInfo0) throws CMCException {
    }

    public SimplePKIResponse(byte[] arr_b) throws CMCException {
    }

    public Store getCRLs() {
    }

    public Store getCertificates() {
        return this.certificateResponse.getCertificates();
    }

    @Override  // org.bouncycastle.util.Encodable
    public byte[] getEncoded() throws IOException {
    }

    private static ContentInfo parseBytes(byte[] arr_b) throws CMCException {
    }
}

