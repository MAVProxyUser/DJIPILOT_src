package org.bouncycastle.cert;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.CertificateList;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.GeneralNames;
import org.bouncycastle.asn1.x509.IssuingDistributionPoint;
import org.bouncycastle.operator.ContentVerifierProvider;
import org.bouncycastle.util.Encodable;

public class X509CRLHolder implements Encodable {
    private Extensions extensions;
    private boolean isIndirect;
    private GeneralNames issuerName;
    private CertificateList x509CRL;

    public X509CRLHolder(InputStream inputStream0) throws IOException {
    }

    public X509CRLHolder(CertificateList certificateList0) {
    }

    public X509CRLHolder(byte[] arr_b) throws IOException {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Set getCriticalExtensionOIDs() {
        return CertUtils.getCriticalExtensionOIDs(this.extensions);
    }

    @Override  // org.bouncycastle.util.Encodable
    public byte[] getEncoded() throws IOException {
    }

    public Extension getExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
        return this.extensions == null ? null : this.extensions.getExtension(aSN1ObjectIdentifier0);
    }

    public List getExtensionOIDs() {
        return CertUtils.getExtensionOIDs(this.extensions);
    }

    public Extensions getExtensions() {
    }

    public X500Name getIssuer() {
    }

    public Set getNonCriticalExtensionOIDs() {
    }

    public X509CRLEntryHolder getRevokedCertificate(BigInteger bigInteger0) {
    }

    public Collection getRevokedCertificates() {
    }

    public boolean hasExtensions() {
    }

    @Override
    public int hashCode() {
    }

    private static boolean isIndirectCRL(Extensions extensions0) {
        if(extensions0 == null) {
            return false;
        }
        Extension extension0 = extensions0.getExtension(Extension.issuingDistributionPoint);
        return extension0 != null && (IssuingDistributionPoint.getInstance(extension0.getParsedValue()).isIndirectCRL());
    }

    public boolean isSignatureValid(ContentVerifierProvider contentVerifierProvider0) throws CertException {
    }

    private static CertificateList parseStream(InputStream inputStream0) throws IOException {
    }

    public CertificateList toASN1Structure() {
        return this.x509CRL;
    }
}

