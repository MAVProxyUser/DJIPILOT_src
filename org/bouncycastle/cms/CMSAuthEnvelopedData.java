package org.bouncycastle.cms;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.cms.ContentInfo;
import org.bouncycastle.asn1.cms.OriginatorInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

class CMSAuthEnvelopedData {
    private ASN1Set authAttrs;
    private AlgorithmIdentifier authEncAlg;
    ContentInfo contentInfo;
    private byte[] mac;
    private OriginatorInfo originator;
    RecipientInformationStore recipientInfoStore;
    private ASN1Set unauthAttrs;

    public CMSAuthEnvelopedData(InputStream inputStream0) throws CMSException {
    }

    public CMSAuthEnvelopedData(ContentInfo contentInfo0) throws CMSException {

        class org.bouncycastle.cms.CMSAuthEnvelopedData.1 implements CMSSecureReadable {
            org.bouncycastle.cms.CMSAuthEnvelopedData.1(CMSAuthEnvelopedData cMSAuthEnvelopedData0) {
            }

            @Override  // org.bouncycastle.cms.CMSSecureReadable
            public InputStream getInputStream() throws IOException, CMSException {
            }
        }

    }

    public CMSAuthEnvelopedData(byte[] arr_b) throws CMSException {
    }
}

