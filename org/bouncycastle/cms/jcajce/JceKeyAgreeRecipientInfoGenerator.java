package org.bouncycastle.cms.jcajce;

import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.KeyAgreeRecipientInfoGenerator;
import org.bouncycastle.operator.DefaultSecretKeySizeProvider;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.SecretKeySizeProvider;

public class JceKeyAgreeRecipientInfoGenerator extends KeyAgreeRecipientInfoGenerator {
    private static KeyMaterialGenerator ecc_cms_Generator;
    private KeyPair ephemeralKP;
    private EnvelopedDataHelper helper;
    private SecretKeySizeProvider keySizeProvider;
    private SecureRandom random;
    private List recipientIDs;
    private List recipientKeys;
    private PrivateKey senderPrivateKey;
    private PublicKey senderPublicKey;
    private byte[] userKeyingMaterial;

    static {
        JceKeyAgreeRecipientInfoGenerator.ecc_cms_Generator = new RFC5753KeyMaterialGenerator();
    }

    public JceKeyAgreeRecipientInfoGenerator(ASN1ObjectIdentifier aSN1ObjectIdentifier0, PrivateKey privateKey0, PublicKey publicKey0, ASN1ObjectIdentifier aSN1ObjectIdentifier1) {
        super(aSN1ObjectIdentifier0, SubjectPublicKeyInfo.getInstance(publicKey0.getEncoded()), aSN1ObjectIdentifier1);
        this.keySizeProvider = new DefaultSecretKeySizeProvider();
        this.recipientIDs = new ArrayList();
        this.recipientKeys = new ArrayList();
        this.helper = new EnvelopedDataHelper(new DefaultJcaJceExtHelper());
        this.senderPublicKey = publicKey0;
        this.senderPrivateKey = privateKey0;
    }

    public JceKeyAgreeRecipientInfoGenerator addRecipient(X509Certificate x509Certificate0) throws CertificateEncodingException {
    }

    public JceKeyAgreeRecipientInfoGenerator addRecipient(byte[] arr_b, PublicKey publicKey0) throws CertificateEncodingException {
    }

    @Override  // org.bouncycastle.cms.KeyAgreeRecipientInfoGenerator
    public ASN1Sequence generateRecipientEncryptedKeys(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, GenericKey genericKey0) throws CMSException {
    }

    @Override  // org.bouncycastle.cms.KeyAgreeRecipientInfoGenerator
    public byte[] getUserKeyingMaterial(AlgorithmIdentifier algorithmIdentifier0) throws CMSException {
    }

    private void init(ASN1ObjectIdentifier aSN1ObjectIdentifier0) throws CMSException {
    }

    public JceKeyAgreeRecipientInfoGenerator setProvider(String s) {
    }

    public JceKeyAgreeRecipientInfoGenerator setProvider(Provider provider0) {
        this.helper = new EnvelopedDataHelper(new ProviderJcaJceExtHelper(provider0));
        return this;
    }

    public JceKeyAgreeRecipientInfoGenerator setSecureRandom(SecureRandom secureRandom0) {
    }

    public JceKeyAgreeRecipientInfoGenerator setUserKeyingMaterial(byte[] arr_b) {
    }
}

