package org.bouncycastle.asn1.eac;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1ApplicationSpecific;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;

public class CVCertificate extends ASN1Object {
    private static int bodyValid;
    private CertificateBody certificateBody;
    private static int signValid;
    private byte[] signature;
    private int valid;

    static {
    }

    private CVCertificate(ASN1ApplicationSpecific aSN1ApplicationSpecific0) throws IOException {
    }

    public CVCertificate(ASN1InputStream aSN1InputStream0) throws IOException {
    }

    public CVCertificate(CertificateBody certificateBody0, byte[] arr_b) throws IOException {
    }

    public CertificationAuthorityReference getAuthorityReference() throws IOException {
    }

    public CertificateBody getBody() {
    }

    public int getCertificateType() {
    }

    public PackedDate getEffectiveDate() throws IOException {
    }

    public PackedDate getExpirationDate() throws IOException {
    }

    public ASN1ObjectIdentifier getHolderAuthorization() throws IOException {
    }

    public Flags getHolderAuthorizationRights() throws IOException {
    }

    public int getHolderAuthorizationRole() throws IOException {
        return this.certificateBody.getCertificateHolderAuthorization().getAccessRights() & 0xC0;
    }

    public CertificateHolderReference getHolderReference() throws IOException {
    }

    public static CVCertificate getInstance(Object object0) {
    }

    public int getRole() throws IOException {
    }

    public byte[] getSignature() {
    }

    private void initFrom(ASN1InputStream aSN1InputStream0) throws IOException {
    }

    private void setPrivateData(ASN1ApplicationSpecific aSN1ApplicationSpecific0) throws IOException {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

