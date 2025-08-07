package dji.thirdparty.okhttp3.internal.tls;

import java.security.PublicKey;
import java.security.cert.X509Certificate;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

public final class BasicTrustRootIndex implements TrustRootIndex {
    private final Map subjectToCaCerts;

    public BasicTrustRootIndex(X509Certificate[] arr_x509Certificate) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // dji.thirdparty.okhttp3.internal.tls.TrustRootIndex
    public X509Certificate findByIssuerAndSignature(X509Certificate x509Certificate0) {
        X500Principal x500Principal0 = x509Certificate0.getIssuerX500Principal();
        Set set0 = (Set)this.subjectToCaCerts.get(x500Principal0);
        if(set0 == null) {
            return null;
        }
        for(Object object0: set0) {
            X509Certificate x509Certificate1 = (X509Certificate)object0;
            PublicKey publicKey0 = x509Certificate1.getPublicKey();
            try {
                x509Certificate0.verify(publicKey0);
                return x509Certificate1;
            }
            catch(Exception unused_ex) {
            }
        }
        return null;
    }

    @Override
    public int hashCode() {
    }
}

