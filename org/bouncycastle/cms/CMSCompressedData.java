package org.bouncycastle.cms;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.cms.CompressedData;
import org.bouncycastle.asn1.cms.ContentInfo;
import org.bouncycastle.operator.InputExpanderProvider;
import org.bouncycastle.util.Encodable;

public class CMSCompressedData implements Encodable {
    CompressedData comData;
    ContentInfo contentInfo;

    public CMSCompressedData(InputStream inputStream0) throws CMSException {
    }

    public CMSCompressedData(ContentInfo contentInfo0) throws CMSException {
    }

    public CMSCompressedData(byte[] arr_b) throws CMSException {
    }

    public byte[] getContent(InputExpanderProvider inputExpanderProvider0) throws CMSException {
    }

    public ASN1ObjectIdentifier getContentType() {
        return this.contentInfo.getContentType();
    }

    @Override  // org.bouncycastle.util.Encodable
    public byte[] getEncoded() throws IOException {
    }

    public ContentInfo toASN1Structure() {
    }
}

