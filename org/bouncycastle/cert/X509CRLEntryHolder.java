package org.bouncycastle.cert;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x509.Extension;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.GeneralNames;
import org.bouncycastle.asn1.x509.TBSCertList.CRLEntry;

public class X509CRLEntryHolder {
    private GeneralNames ca;
    private CRLEntry entry;

    X509CRLEntryHolder(CRLEntry tBSCertList$CRLEntry0, boolean z, GeneralNames generalNames0) {
    }

    public GeneralNames getCertificateIssuer() {
        return this.ca;
    }

    public Set getCriticalExtensionOIDs() {
    }

    public Extension getExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public List getExtensionOIDs() {
    }

    public Extensions getExtensions() {
    }

    public Set getNonCriticalExtensionOIDs() {
    }

    public Date getRevocationDate() {
    }

    public BigInteger getSerialNumber() {
    }

    public boolean hasExtensions() {
    }
}

