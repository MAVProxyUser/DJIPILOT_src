package org.bouncycastle.openssl.jcajce;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.Provider;
import java.security.cert.CertificateException;
import org.bouncycastle.cert.jcajce.JcaX509CertificateConverter;
import org.bouncycastle.pkix.jcajce.JcaPKIXIdentity;

public class JcaPKIXIdentityBuilder {
    private JcaX509CertificateConverter certConverter;
    private JcaPEMKeyConverter keyConverter;

    public JcaPKIXIdentityBuilder() {
        this.keyConverter = new JcaPEMKeyConverter();
        this.certConverter = new JcaX509CertificateConverter();
    }

    public JcaPKIXIdentity build(File file0, File file1) throws IOException, CertificateException {
    }

    public JcaPKIXIdentity build(InputStream inputStream0, InputStream inputStream1) throws IOException, CertificateException {
    }

    private void checkFile(File file0) throws IOException {
    }

    public JcaPKIXIdentityBuilder setProvider(String s) {
    }

    public JcaPKIXIdentityBuilder setProvider(Provider provider0) {
    }
}

