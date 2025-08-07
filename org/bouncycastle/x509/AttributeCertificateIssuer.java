package org.bouncycastle.x509;

import java.io.IOException;
import java.security.Principal;
import java.security.cert.CertSelector;
import java.security.cert.Certificate;
import java.util.ArrayList;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.x509.AttCertIssuer;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.GeneralNames;
import org.bouncycastle.asn1.x509.V2Form;
import org.bouncycastle.jce.X509Principal;
import org.bouncycastle.util.Selector;

public class AttributeCertificateIssuer implements CertSelector, Selector {
    final ASN1Encodable form;

    public AttributeCertificateIssuer(X500Principal x500Principal0) throws IOException {
    }

    public AttributeCertificateIssuer(AttCertIssuer attCertIssuer0) {
    }

    public AttributeCertificateIssuer(X509Principal x509Principal0) {
    }

    @Override  // org.bouncycastle.util.Selector
    public Object clone() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    private Object[] getNames() {
        GeneralName[] arr_generalName = ((this.form instanceof V2Form) ? ((V2Form)this.form).getIssuerName() : ((GeneralNames)this.form)).getNames();
        ArrayList arrayList0 = new ArrayList(arr_generalName.length);
        for(int v = 0; v != arr_generalName.length; ++v) {
            if(arr_generalName[v].getTagNo() == 4) {
                try {
                    arrayList0.add(new X500Principal(arr_generalName[v].getName().toASN1Primitive().getEncoded()));
                }
                catch(IOException unused_ex) {
                    throw new RuntimeException("badly formed Name object");
                }
            }
        }
        return arrayList0.toArray(new Object[arrayList0.size()]);
    }

    public Principal[] getPrincipals() {
    }

    @Override
    public int hashCode() {
        return this.form.hashCode();
    }

    @Override  // org.bouncycastle.util.Selector
    public boolean match(Object object0) {
    }

    @Override
    public boolean match(Certificate certificate0) {
    }

    private boolean matchesDN(X500Principal x500Principal0, GeneralNames generalNames0) {
    }
}

