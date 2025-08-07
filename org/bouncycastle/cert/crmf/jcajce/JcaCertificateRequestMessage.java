package org.bouncycastle.cert.crmf.jcajce;

import java.security.Provider;
import java.security.PublicKey;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.crmf.CertReqMsg;
import org.bouncycastle.cert.crmf.CRMFException;
import org.bouncycastle.cert.crmf.CertificateRequestMessage;
import org.bouncycastle.jcajce.util.ProviderJcaJceHelper;

public class JcaCertificateRequestMessage extends CertificateRequestMessage {
    private CRMFHelper helper;

    public JcaCertificateRequestMessage(CertReqMsg certReqMsg0) {
    }

    public JcaCertificateRequestMessage(CertificateRequestMessage certificateRequestMessage0) {
    }

    public JcaCertificateRequestMessage(byte[] arr_b) {
    }

    public PublicKey getPublicKey() throws CRMFException {
    }

    public X500Principal getSubjectX500Principal() {
    }

    public JcaCertificateRequestMessage setProvider(String s) {
    }

    public JcaCertificateRequestMessage setProvider(Provider provider0) {
        this.helper = new CRMFHelper(new ProviderJcaJceHelper(provider0));
        return this;
    }
}

