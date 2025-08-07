package org.bouncycastle.cms;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;

public class CMSProcessableByteArray implements CMSReadable, CMSTypedData {
    private final byte[] bytes;
    private final ASN1ObjectIdentifier type;

    public CMSProcessableByteArray(ASN1ObjectIdentifier aSN1ObjectIdentifier0, byte[] arr_b) {
    }

    public CMSProcessableByteArray(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.cms.CMSProcessable
    public Object getContent() {
    }

    @Override  // org.bouncycastle.cms.CMSTypedData
    public ASN1ObjectIdentifier getContentType() {
    }

    @Override  // org.bouncycastle.cms.CMSReadable
    public InputStream getInputStream() {
    }

    @Override  // org.bouncycastle.cms.CMSProcessable
    public void write(OutputStream outputStream0) throws IOException, CMSException {
    }
}

