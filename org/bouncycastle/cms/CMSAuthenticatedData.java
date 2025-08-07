package org.bouncycastle.cms;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.cms.AttributeTable;
import org.bouncycastle.asn1.cms.ContentInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.operator.DigestCalculatorProvider;
import org.bouncycastle.util.Encodable;

public class CMSAuthenticatedData implements Encodable {
    private ASN1Set authAttrs;
    ContentInfo contentInfo;
    private byte[] mac;
    private AlgorithmIdentifier macAlg;
    private OriginatorInformation originatorInfo;
    RecipientInformationStore recipientInfoStore;
    private ASN1Set unauthAttrs;

    public CMSAuthenticatedData(InputStream inputStream0) throws CMSException {
    }

    public CMSAuthenticatedData(InputStream inputStream0, DigestCalculatorProvider digestCalculatorProvider0) throws CMSException {
        this(CMSUtils.readContentInfo(inputStream0), digestCalculatorProvider0);
    }

    public CMSAuthenticatedData(ContentInfo contentInfo0) throws CMSException {
    }

    public CMSAuthenticatedData(ContentInfo contentInfo0, DigestCalculatorProvider digestCalculatorProvider0) throws CMSException {

        class org.bouncycastle.cms.CMSAuthenticatedData.1 implements AuthAttributesProvider {
            org.bouncycastle.cms.CMSAuthenticatedData.1() {
                CMSAuthenticatedData.this = cMSAuthenticatedData0;
                super();
            }

            @Override  // org.bouncycastle.cms.AuthAttributesProvider
            public ASN1Set getAuthAttributes() {
            }
        }

    }

    public CMSAuthenticatedData(byte[] arr_b) throws CMSException {
    }

    public CMSAuthenticatedData(byte[] arr_b, DigestCalculatorProvider digestCalculatorProvider0) throws CMSException {
    }

    static ASN1Set access$000(CMSAuthenticatedData cMSAuthenticatedData0) {
        return cMSAuthenticatedData0.authAttrs;
    }

    private byte[] encodeObj(ASN1Encodable aSN1Encodable0) throws IOException {
    }

    public AttributeTable getAuthAttrs() {
    }

    public byte[] getContentDigest() {
    }

    public ContentInfo getContentInfo() {
    }

    @Override  // org.bouncycastle.util.Encodable
    public byte[] getEncoded() throws IOException {
    }

    public byte[] getMac() {
    }

    public String getMacAlgOID() {
    }

    public byte[] getMacAlgParams() {
    }

    public AlgorithmIdentifier getMacAlgorithm() {
    }

    public OriginatorInformation getOriginatorInfo() {
    }

    public RecipientInformationStore getRecipientInfos() {
    }

    public AttributeTable getUnauthAttrs() {
    }

    public ContentInfo toASN1Structure() {
        return this.contentInfo;
    }
}

