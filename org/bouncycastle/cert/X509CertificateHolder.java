package org.bouncycastle.cert;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.Certificate;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.operator.ContentVerifierProvider;
import org.bouncycastle.util.Encodable;

public class X509CertificateHolder implements Encodable {
    private Extensions extensions;
    private Certificate x509Certificate;

    public X509CertificateHolder(Certificate certificate0) {
    }

    public X509CertificateHolder(byte[] arr_b) throws IOException {
        this(X509CertificateHolder.parseBytes(arr_b));
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Set getCriticalExtensionOIDs() {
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

    public X500Name getIssuer() {
    }

    public Set getNonCriticalExtensionOIDs() {
        return CertUtils.getNonCriticalExtensionOIDs(this.extensions);
    }

    public Date getNotAfter() {
        return this.x509Certificate.getEndDate().getDate();
    }

    public Date getNotBefore() {
        return this.x509Certificate.getStartDate().getDate();
    }

    public BigInteger getSerialNumber() {
    }

    public byte[] getSignature() {
    }

    public AlgorithmIdentifier getSignatureAlgorithm() {
    }

    public X500Name getSubject() {
    }

    public SubjectPublicKeyInfo getSubjectPublicKeyInfo() {
    }

    public int getVersion() {
    }

    public int getVersionNumber() {
        return this.x509Certificate.getVersionNumber();
    }

    public boolean hasExtensions() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isSignatureValid(ContentVerifierProvider contentVerifierProvider0) throws CertException {
    }

    public boolean isValidOn(Date date0) {
    }

    private static Certificate parseBytes(byte[] arr_b) throws IOException {
    }

    public Certificate toASN1Structure() {
    }
}

