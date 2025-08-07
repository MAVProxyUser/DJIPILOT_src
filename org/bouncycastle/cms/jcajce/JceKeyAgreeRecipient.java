package org.bouncycastle.cms.jcajce;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.util.Set;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.KeyAgreeRecipient;
import org.bouncycastle.operator.SecretKeySizeProvider;

public abstract class JceKeyAgreeRecipient implements KeyAgreeRecipient {
    protected EnvelopedDataHelper contentHelper;
    private static KeyMaterialGenerator ecc_cms_Generator;
    protected EnvelopedDataHelper helper;
    private SecretKeySizeProvider keySizeProvider;
    private static KeyMaterialGenerator old_ecc_cms_Generator;
    private static final Set possibleOldMessages;
    private PrivateKey recipientKey;

    static {
    }

    public JceKeyAgreeRecipient(PrivateKey privateKey0) {
    }

    private SecretKey calculateAgreedWrapKey(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, PublicKey publicKey0, ASN1OctetString aSN1OctetString0, PrivateKey privateKey0, KeyMaterialGenerator keyMaterialGenerator0) throws CMSException, GeneralSecurityException, IOException {
    }

    protected Key extractSecretKey(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, SubjectPublicKeyInfo subjectPublicKeyInfo0, ASN1OctetString aSN1OctetString0, byte[] arr_b) throws CMSException {
    }

    @Override  // org.bouncycastle.cms.KeyAgreeRecipient
    public AlgorithmIdentifier getPrivateKeyAlgorithmIdentifier() {
    }

    public JceKeyAgreeRecipient setContentProvider(String s) {
    }

    public JceKeyAgreeRecipient setContentProvider(Provider provider0) {
    }

    public JceKeyAgreeRecipient setProvider(String s) {
    }

    public JceKeyAgreeRecipient setProvider(Provider provider0) {
    }

    private Key unwrapSessionKey(ASN1ObjectIdentifier aSN1ObjectIdentifier0, SecretKey secretKey0, ASN1ObjectIdentifier aSN1ObjectIdentifier1, byte[] arr_b) throws CMSException, InvalidKeyException, NoSuchAlgorithmException {
    }

    final class org.bouncycastle.cms.jcajce.JceKeyAgreeRecipient.1 implements KeyMaterialGenerator {
        @Override  // org.bouncycastle.cms.jcajce.KeyMaterialGenerator
        public byte[] generateKDFMaterial(AlgorithmIdentifier algorithmIdentifier0, int v, byte[] arr_b) {
        }
    }

}

