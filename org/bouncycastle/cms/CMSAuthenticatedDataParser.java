package org.bouncycastle.cms;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.cms.AttributeTable;
import org.bouncycastle.asn1.cms.AuthenticatedDataParser;
import org.bouncycastle.asn1.cms.CMSAttributes;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.operator.DigestCalculatorProvider;
import org.bouncycastle.util.Arrays;

public class CMSAuthenticatedDataParser extends CMSContentInfoParser {
    private boolean authAttrNotRead;
    private ASN1Set authAttrSet;
    private AttributeTable authAttrs;
    AuthenticatedDataParser authData;
    private byte[] mac;
    private AlgorithmIdentifier macAlg;
    private OriginatorInformation originatorInfo;
    RecipientInformationStore recipientInfoStore;
    private boolean unauthAttrNotRead;
    private AttributeTable unauthAttrs;

    public CMSAuthenticatedDataParser(InputStream inputStream0) throws CMSException, IOException {
    }

    public CMSAuthenticatedDataParser(InputStream inputStream0, DigestCalculatorProvider digestCalculatorProvider0) throws CMSException, IOException {

        class org.bouncycastle.cms.CMSAuthenticatedDataParser.1 implements AuthAttributesProvider {
            org.bouncycastle.cms.CMSAuthenticatedDataParser.1(CMSAuthenticatedDataParser cMSAuthenticatedDataParser0) {
            }

            @Override  // org.bouncycastle.cms.AuthAttributesProvider
            public ASN1Set getAuthAttributes() {
            }
        }

    }

    public CMSAuthenticatedDataParser(byte[] arr_b) throws CMSException, IOException {
    }

    public CMSAuthenticatedDataParser(byte[] arr_b, DigestCalculatorProvider digestCalculatorProvider0) throws CMSException, IOException {
    }

    static ASN1Set access$000(CMSAuthenticatedDataParser cMSAuthenticatedDataParser0) throws IOException {
        return cMSAuthenticatedDataParser0.getAuthAttrSet();
    }

    private byte[] encodeObj(ASN1Encodable aSN1Encodable0) throws IOException {
    }

    private ASN1Set getAuthAttrSet() throws IOException {
    }

    public AttributeTable getAuthAttrs() throws IOException {
    }

    public byte[] getContentDigest() {
        return this.authAttrs == null ? null : ASN1OctetString.getInstance(this.authAttrs.get(CMSAttributes.messageDigest).getAttrValues().getObjectAt(0)).getOctets();
    }

    public byte[] getMac() throws IOException {
        if(this.mac == null) {
            this.getAuthAttrs();
            this.mac = this.authData.getMac().getOctets();
        }
        return Arrays.clone(this.mac);
    }

    public String getMacAlgOID() {
    }

    public byte[] getMacAlgParams() {
    }

    public AlgorithmIdentifier getMacAlgorithm() {
        return this.macAlg;
    }

    public OriginatorInformation getOriginatorInfo() {
    }

    public RecipientInformationStore getRecipientInfos() {
    }

    public AttributeTable getUnauthAttrs() throws IOException {
    }
}

