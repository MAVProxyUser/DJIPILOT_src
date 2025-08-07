package org.bouncycastle.mozilla.jcajce;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.jcajce.util.JcaJceHelper;
import org.bouncycastle.mozilla.SignedPublicKeyAndChallenge;

public class JcaSignedPublicKeyAndChallenge extends SignedPublicKeyAndChallenge {
    JcaJceHelper helper;

    private JcaSignedPublicKeyAndChallenge(org.bouncycastle.asn1.mozilla.SignedPublicKeyAndChallenge signedPublicKeyAndChallenge0, JcaJceHelper jcaJceHelper0) {
    }

    public JcaSignedPublicKeyAndChallenge(byte[] arr_b) {
    }

    public PublicKey getPublicKey() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException {
        try {
            SubjectPublicKeyInfo subjectPublicKeyInfo0 = this.spkacSeq.getPublicKeyAndChallenge().getSubjectPublicKeyInfo();
            X509EncodedKeySpec x509EncodedKeySpec0 = new X509EncodedKeySpec(subjectPublicKeyInfo0.getEncoded());
            return this.helper.createKeyFactory(subjectPublicKeyInfo0.getAlgorithm().getAlgorithm().getId()).generatePublic(x509EncodedKeySpec0);
        }
        catch(Exception unused_ex) {
            throw new InvalidKeyException("error encoding public key");
        }
    }

    public JcaSignedPublicKeyAndChallenge setProvider(String s) {
    }

    public JcaSignedPublicKeyAndChallenge setProvider(Provider provider0) {
    }
}

