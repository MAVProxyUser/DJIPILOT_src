package org.bouncycastle.pkcs.jcajce;

import java.io.IOException;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import org.bouncycastle.asn1.x509.Certificate;
import org.bouncycastle.operator.OutputEncryptor;
import org.bouncycastle.pkcs.PKCS12SafeBagBuilder;

public class JcaPKCS12SafeBagBuilder extends PKCS12SafeBagBuilder {
    public JcaPKCS12SafeBagBuilder(PrivateKey privateKey0) {
    }

    public JcaPKCS12SafeBagBuilder(PrivateKey privateKey0, OutputEncryptor outputEncryptor0) {
    }

    public JcaPKCS12SafeBagBuilder(X509Certificate x509Certificate0) throws IOException {
    }

    private static Certificate convertCert(X509Certificate x509Certificate0) throws IOException {
    }
}

