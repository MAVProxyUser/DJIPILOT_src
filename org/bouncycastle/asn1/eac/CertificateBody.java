package org.bouncycastle.asn1.eac;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1ApplicationSpecific;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.DERApplicationSpecific;

public class CertificateBody extends ASN1Object {
    private static final int CAR;
    private static final int CEfD;
    private static final int CExD;
    private static final int CHA;
    private static final int CHR;
    private static final int CPI;
    private static final int PK;
    private DERApplicationSpecific certificateEffectiveDate;
    private DERApplicationSpecific certificateExpirationDate;
    private CertificateHolderAuthorization certificateHolderAuthorization;
    private DERApplicationSpecific certificateHolderReference;
    private DERApplicationSpecific certificateProfileIdentifier;
    private int certificateType;
    private DERApplicationSpecific certificationAuthorityReference;
    public static final int profileType;
    private PublicKeyDataObject publicKey;
    public static final int requestType;
    ASN1InputStream seq;

    private CertificateBody(ASN1ApplicationSpecific aSN1ApplicationSpecific0) throws IOException {
    }

    public CertificateBody(DERApplicationSpecific dERApplicationSpecific0, CertificationAuthorityReference certificationAuthorityReference0, PublicKeyDataObject publicKeyDataObject0, CertificateHolderReference certificateHolderReference0, CertificateHolderAuthorization certificateHolderAuthorization0, PackedDate packedDate0, PackedDate packedDate1) {
    }

    public PackedDate getCertificateEffectiveDate() {
    }

    public PackedDate getCertificateExpirationDate() throws IOException {
        if((this.certificateType & 0x40) == 0x40) {
            return new PackedDate(this.certificateExpirationDate.getContents());
        }
        throw new IOException("certificate Expiration Date not set");
    }

    public CertificateHolderAuthorization getCertificateHolderAuthorization() throws IOException {
    }

    public CertificateHolderReference getCertificateHolderReference() {
        return new CertificateHolderReference(this.certificateHolderReference.getContents());
    }

    public DERApplicationSpecific getCertificateProfileIdentifier() {
    }

    public int getCertificateType() {
    }

    public CertificationAuthorityReference getCertificationAuthorityReference() throws IOException {
    }

    public static CertificateBody getInstance(Object object0) throws IOException {
        if((object0 instanceof CertificateBody)) {
            return (CertificateBody)object0;
        }
        return object0 == null ? null : new CertificateBody(ASN1ApplicationSpecific.getInstance(object0));
    }

    public PublicKeyDataObject getPublicKey() {
    }

    private ASN1Primitive profileToASN1Object() throws IOException {
    }

    private ASN1Primitive requestToASN1Object() throws IOException {
    }

    private void setCertificateEffectiveDate(DERApplicationSpecific dERApplicationSpecific0) throws IllegalArgumentException {
    }

    private void setCertificateExpirationDate(DERApplicationSpecific dERApplicationSpecific0) throws IllegalArgumentException {
    }

    private void setCertificateHolderAuthorization(CertificateHolderAuthorization certificateHolderAuthorization0) {
    }

    private void setCertificateHolderReference(DERApplicationSpecific dERApplicationSpecific0) throws IllegalArgumentException {
    }

    private void setCertificateProfileIdentifier(DERApplicationSpecific dERApplicationSpecific0) throws IllegalArgumentException {
        if(dERApplicationSpecific0.getApplicationTag() == 41) {
            this.certificateProfileIdentifier = dERApplicationSpecific0;
            this.certificateType |= 1;
            return;
        }
        throw new IllegalArgumentException("Not an Iso7816Tags.INTERCHANGE_PROFILE tag :" + EACTags.encodeTag(dERApplicationSpecific0));
    }

    private void setCertificationAuthorityReference(DERApplicationSpecific dERApplicationSpecific0) throws IllegalArgumentException {
        if(dERApplicationSpecific0.getApplicationTag() == 2) {
            this.certificationAuthorityReference = dERApplicationSpecific0;
            this.certificateType |= 2;
            return;
        }
        throw new IllegalArgumentException("Not an Iso7816Tags.ISSUER_IDENTIFICATION_NUMBER tag");
    }

    private void setIso7816CertificateBody(ASN1ApplicationSpecific aSN1ApplicationSpecific0) throws IOException {
    }

    private void setPublicKey(PublicKeyDataObject publicKeyDataObject0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

