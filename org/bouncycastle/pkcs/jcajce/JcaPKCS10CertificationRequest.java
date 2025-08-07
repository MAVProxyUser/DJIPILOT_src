package org.bouncycastle.pkcs.jcajce;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.PublicKey;
import java.util.Hashtable;
import org.bouncycastle.asn1.pkcs.CertificationRequest;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.pkcs.PKCS10CertificationRequest;

public class JcaPKCS10CertificationRequest extends PKCS10CertificationRequest {
    private JcaJceHelper helper;
    private static Hashtable keyAlgorithms;

    static {
    }

    public JcaPKCS10CertificationRequest(CertificationRequest certificationRequest0) {
    }

    public JcaPKCS10CertificationRequest(PKCS10CertificationRequest pKCS10CertificationRequest0) {
    }

    public JcaPKCS10CertificationRequest(byte[] arr_b) throws IOException {
    }

    public PublicKey getPublicKey() throws InvalidKeyException, NoSuchAlgorithmException {
    }

    public JcaPKCS10CertificationRequest setProvider(String s) {
    }

    public JcaPKCS10CertificationRequest setProvider(Provider provider0) {
    }
}

