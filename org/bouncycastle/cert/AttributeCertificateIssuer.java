package org.bouncycastle.cert;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.AttCertIssuer;
import org.bouncycastle.asn1.x509.GeneralNames;
import org.bouncycastle.asn1.x509.V2Form;
import org.bouncycastle.util.Selector;

public class AttributeCertificateIssuer implements Selector {
    final ASN1Encodable form;

    public AttributeCertificateIssuer(X500Name x500Name0) {
    }

    public AttributeCertificateIssuer(AttCertIssuer attCertIssuer0) {
    }

    @Override  // org.bouncycastle.util.Selector
    public Object clone() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public X500Name[] getNames() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // org.bouncycastle.util.Selector
    public boolean match(Object object0) {
        if(!(object0 instanceof X509CertificateHolder)) {
            return false;
        }
        ASN1Encodable aSN1Encodable0 = this.form;
        if((aSN1Encodable0 instanceof V2Form)) {
            if(((V2Form)aSN1Encodable0).getBaseCertificateID() != null) {
                return (((V2Form)aSN1Encodable0).getBaseCertificateID().getSerial().getValue().equals(((X509CertificateHolder)object0).getSerialNumber())) && (this.matchesDN(((X509CertificateHolder)object0).getIssuer(), ((V2Form)aSN1Encodable0).getBaseCertificateID().getIssuer()));
            }
            GeneralNames generalNames0 = ((V2Form)aSN1Encodable0).getIssuerName();
            return this.matchesDN(((X509CertificateHolder)object0).getSubject(), generalNames0);
        }
        return this.matchesDN(((X509CertificateHolder)object0).getSubject(), ((GeneralNames)aSN1Encodable0));
    }

    private boolean matchesDN(X500Name x500Name0, GeneralNames generalNames0) {
    }
}

