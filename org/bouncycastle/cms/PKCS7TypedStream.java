package org.bouncycastle.cms;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;

public class PKCS7TypedStream extends CMSTypedStream {
    private final ASN1Encodable content;

    public PKCS7TypedStream(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) throws IOException {
        super(aSN1ObjectIdentifier0);
        this.content = aSN1Encodable0;
    }

    @Override  // org.bouncycastle.cms.CMSTypedStream
    public void drain() throws IOException {
    }

    public ASN1Encodable getContent() {
    }

    private InputStream getContentStream(ASN1Encodable aSN1Encodable0) throws IOException {
    }

    @Override  // org.bouncycastle.cms.CMSTypedStream
    public InputStream getContentStream() {
        try {
            return this.getContentStream(this.content);
        }
        catch(IOException iOException0) {
            throw new CMSRuntimeException("unable to convert content to stream: " + iOException0.getMessage(), iOException0);
        }
    }
}

