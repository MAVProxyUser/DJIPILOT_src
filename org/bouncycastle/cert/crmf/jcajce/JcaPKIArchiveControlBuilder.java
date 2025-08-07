package org.bouncycastle.cert.crmf.jcajce;

import java.security.PrivateKey;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.cert.crmf.PKIArchiveControlBuilder;

public class JcaPKIArchiveControlBuilder extends PKIArchiveControlBuilder {
    public JcaPKIArchiveControlBuilder(PrivateKey privateKey0, X500Principal x500Principal0) {
    }

    public JcaPKIArchiveControlBuilder(PrivateKey privateKey0, X500Name x500Name0) {
    }

    public JcaPKIArchiveControlBuilder(PrivateKey privateKey0, GeneralName generalName0) {
    }
}

