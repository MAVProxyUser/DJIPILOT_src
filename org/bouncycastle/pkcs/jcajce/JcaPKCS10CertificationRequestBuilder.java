package org.bouncycastle.pkcs.jcajce;

import java.security.PublicKey;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.pkcs.PKCS10CertificationRequestBuilder;

public class JcaPKCS10CertificationRequestBuilder extends PKCS10CertificationRequestBuilder {
    public JcaPKCS10CertificationRequestBuilder(X500Principal x500Principal0, PublicKey publicKey0) {
    }

    public JcaPKCS10CertificationRequestBuilder(X500Name x500Name0, PublicKey publicKey0) {
    }
}

