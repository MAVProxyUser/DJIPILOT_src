package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.math.BigInteger;
import java.security.cert.CRLException;
import java.security.cert.X509CRLEntry;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.TBSCertList.CRLEntry;

class X509CRLEntryObject extends X509CRLEntry {
    private CRLEntry c;
    private X500Name certificateIssuer;
    private int hashValue;
    private boolean isHashValueSet;

    protected X509CRLEntryObject(CRLEntry tBSCertList$CRLEntry0) {
    }

    protected X509CRLEntryObject(CRLEntry tBSCertList$CRLEntry0, boolean z, X500Name x500Name0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public X500Principal getCertificateIssuer() {
    }

    @Override
    public Set getCriticalExtensionOIDs() {
    }

    @Override
    public byte[] getEncoded() throws CRLException {
    }

    private Extension getExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    private Set getExtensionOIDs(boolean z) {
        Extensions extensions0 = this.c.getExtensions();
        if(extensions0 != null) {
            Set set0 = new HashSet();
            Enumeration enumeration0 = extensions0.oids();
            while(enumeration0.hasMoreElements()) {
                ASN1ObjectIdentifier aSN1ObjectIdentifier0 = (ASN1ObjectIdentifier)enumeration0.nextElement();
                if(z != extensions0.getExtension(aSN1ObjectIdentifier0).isCritical()) {
                    continue;
                }
                set0.add(aSN1ObjectIdentifier0.getId());
            }
            return set0;
        }
        return null;
    }

    @Override
    public byte[] getExtensionValue(String s) {
        Extension extension0 = this.getExtension(new ASN1ObjectIdentifier(s));
        if(extension0 != null) {
            try {
                return extension0.getExtnValue().getEncoded();
            }
            catch(Exception exception0) {
                throw new IllegalStateException("Exception encoding: " + exception0.toString());
            }
        }
        return null;
    }

    @Override
    public Set getNonCriticalExtensionOIDs() {
    }

    @Override
    public Date getRevocationDate() {
    }

    @Override
    public BigInteger getSerialNumber() {
    }

    @Override
    public boolean hasExtensions() {
    }

    @Override
    public boolean hasUnsupportedCriticalExtension() {
        Set set0 = this.getCriticalExtensionOIDs();
        return set0 != null && !set0.isEmpty();
    }

    @Override
    public int hashCode() {
    }

    private X500Name loadCertificateIssuer(boolean z, X500Name x500Name0) {
    }

    @Override
    public String toString() {
    }
}

