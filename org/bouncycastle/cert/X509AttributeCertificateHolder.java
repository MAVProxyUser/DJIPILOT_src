package org.bouncycastle.cert;

import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.Attribute;
import org.bouncycastle.asn1.x509.AttributeCertificate;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.operator.ContentVerifierProvider;
import org.bouncycastle.util.Encodable;

public class X509AttributeCertificateHolder implements Encodable {
    private static Attribute[] EMPTY_ARRAY;
    private AttributeCertificate attrCert;
    private Extensions extensions;

    static {
    }

    public X509AttributeCertificateHolder(AttributeCertificate attributeCertificate0) {
    }

    public X509AttributeCertificateHolder(byte[] arr_b) throws IOException {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return (object0 instanceof X509AttributeCertificateHolder) ? this.attrCert.equals(((X509AttributeCertificateHolder)object0).attrCert) : false;
    }

    public Attribute[] getAttributes() {
        ASN1Sequence aSN1Sequence0 = this.attrCert.getAcinfo().getAttributes();
        Attribute[] arr_attribute = new Attribute[aSN1Sequence0.size()];
        for(int v = 0; v != aSN1Sequence0.size(); ++v) {
            arr_attribute[v] = Attribute.getInstance(aSN1Sequence0.getObjectAt(v));
        }
        return arr_attribute;
    }

    public Attribute[] getAttributes(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
        ASN1Sequence aSN1Sequence0 = this.attrCert.getAcinfo().getAttributes();
        ArrayList arrayList0 = new ArrayList();
        for(int v = 0; v != aSN1Sequence0.size(); ++v) {
            Attribute attribute0 = Attribute.getInstance(aSN1Sequence0.getObjectAt(v));
            if(attribute0.getAttrType().equals(aSN1ObjectIdentifier0)) {
                arrayList0.add(attribute0);
            }
        }
        return arrayList0.size() == 0 ? X509AttributeCertificateHolder.EMPTY_ARRAY : ((Attribute[])arrayList0.toArray(new Attribute[arrayList0.size()]));
    }

    public Set getCriticalExtensionOIDs() {
        return CertUtils.getCriticalExtensionOIDs(this.extensions);
    }

    @Override  // org.bouncycastle.util.Encodable
    public byte[] getEncoded() throws IOException {
    }

    public Extension getExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public List getExtensionOIDs() {
    }

    public Extensions getExtensions() {
    }

    public AttributeCertificateHolder getHolder() {
    }

    public AttributeCertificateIssuer getIssuer() {
    }

    public boolean[] getIssuerUniqueID() {
    }

    public Set getNonCriticalExtensionOIDs() {
    }

    public Date getNotAfter() {
    }

    public Date getNotBefore() {
    }

    public BigInteger getSerialNumber() {
    }

    public byte[] getSignature() {
    }

    public AlgorithmIdentifier getSignatureAlgorithm() {
    }

    public int getVersion() {
        return this.attrCert.getAcinfo().getVersion().getValue().intValue() + 1;
    }

    public boolean hasExtensions() {
    }

    @Override
    public int hashCode() {
        return this.attrCert.hashCode();
    }

    public boolean isSignatureValid(ContentVerifierProvider contentVerifierProvider0) throws CertException {
    }

    public boolean isValidOn(Date date0) {
    }

    private static AttributeCertificate parseBytes(byte[] arr_b) throws IOException {
    }

    public AttributeCertificate toASN1Structure() {
        return this.attrCert;
    }
}

