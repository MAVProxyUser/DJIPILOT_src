package org.bouncycastle.jce.provider;

import java.math.BigInteger;
import java.security.cert.CRLException;
import java.security.cert.X509CRLEntry;
import java.util.Date;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.GeneralNames;
import org.bouncycastle.asn1.x509.TBSCertList.CRLEntry;

public class X509CRLEntryObject extends X509CRLEntry {
    private CRLEntry c;
    private X500Name certificateIssuer;
    private int hashValue;
    private boolean isHashValueSet;

    public X509CRLEntryObject(CRLEntry tBSCertList$CRLEntry0) {
        this.c = tBSCertList$CRLEntry0;
        this.certificateIssuer = null;
    }

    public X509CRLEntryObject(CRLEntry tBSCertList$CRLEntry0, boolean z, X500Name x500Name0) {
        this.c = tBSCertList$CRLEntry0;
        this.certificateIssuer = this.loadCertificateIssuer(z, x500Name0);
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
    }

    @Override
    public byte[] getExtensionValue(String s) {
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
    }

    @Override
    public int hashCode() {
    }

    private X500Name loadCertificateIssuer(boolean z, X500Name x500Name0) {
        if(!z) {
            return null;
        }
        Extension extension0 = this.getExtension(Extension.certificateIssuer);
        if(extension0 == null) {
            return x500Name0;
        }
        try {
            GeneralName[] arr_generalName = GeneralNames.getInstance(extension0.getParsedValue()).getNames();
            for(int v = 0; true; ++v) {
                if(v >= arr_generalName.length) {
                    return null;
                }
                if(arr_generalName[v].getTagNo() == 4) {
                    return X500Name.getInstance(arr_generalName[v].getName());
                }
            }
        }
        catch(Exception unused_ex) {
            return null;
        }
    }

    @Override
    public String toString() {
    }
}

