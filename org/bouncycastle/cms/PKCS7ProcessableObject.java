package org.bouncycastle.cms;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Sequence;

public class PKCS7ProcessableObject implements CMSTypedData {
    private final ASN1Encodable structure;
    private final ASN1ObjectIdentifier type;

    public PKCS7ProcessableObject(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) {
    }

    @Override  // org.bouncycastle.cms.CMSProcessable
    public Object getContent() {
        return this.structure;
    }

    @Override  // org.bouncycastle.cms.CMSTypedData
    public ASN1ObjectIdentifier getContentType() {
    }

    @Override  // org.bouncycastle.cms.CMSProcessable
    public void write(OutputStream outputStream0) throws IOException, CMSException {
        ASN1Encodable aSN1Encodable0 = this.structure;
        if((aSN1Encodable0 instanceof ASN1Sequence)) {
            for(Object object0: ASN1Sequence.getInstance(aSN1Encodable0)) {
                outputStream0.write(((ASN1Encodable)object0).toASN1Primitive().getEncoded("DER"));
            }
        }
        else {
            byte[] arr_b = aSN1Encodable0.toASN1Primitive().getEncoded("DER");
            int v;
            for(v = 1; (arr_b[v] & 0xFF) > 0x7F; ++v) {
            }
            outputStream0.write(arr_b, v + 1, arr_b.length - (v + 1));
        }
    }
}

