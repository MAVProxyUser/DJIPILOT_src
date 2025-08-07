package org.bouncycastle.cms;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;

public class CMSAbsentContent implements CMSReadable, CMSTypedData {
    private final ASN1ObjectIdentifier type;

    public CMSAbsentContent() {
    }

    public CMSAbsentContent(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    @Override  // org.bouncycastle.cms.CMSProcessable
    public Object getContent() {
    }

    @Override  // org.bouncycastle.cms.CMSTypedData
    public ASN1ObjectIdentifier getContentType() {
        return this.type;
    }

    @Override  // org.bouncycastle.cms.CMSReadable
    public InputStream getInputStream() {
    }

    @Override  // org.bouncycastle.cms.CMSProcessable
    public void write(OutputStream outputStream0) throws IOException, CMSException {
    }
}

