package org.bouncycastle.cms;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.cms.ContentInfo;
import org.bouncycastle.asn1.cms.DigestedData;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.operator.DigestCalculatorProvider;
import org.bouncycastle.util.Encodable;

public class CMSDigestedData implements Encodable {
    private ContentInfo contentInfo;
    private DigestedData digestedData;

    public CMSDigestedData(InputStream inputStream0) throws CMSException {
    }

    public CMSDigestedData(ContentInfo contentInfo0) throws CMSException {
    }

    public CMSDigestedData(byte[] arr_b) throws CMSException {
    }

    public ASN1ObjectIdentifier getContentType() {
    }

    public AlgorithmIdentifier getDigestAlgorithm() {
    }

    public CMSProcessable getDigestedContent() throws CMSException {
    }

    @Override  // org.bouncycastle.util.Encodable
    public byte[] getEncoded() throws IOException {
    }

    public ContentInfo toASN1Structure() {
    }

    public boolean verify(DigestCalculatorProvider digestCalculatorProvider0) throws CMSException {
    }
}

