package org.bouncycastle.operator.jcajce;

import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.jcajce.util.DefaultJcaJceHelper;
import org.bouncycastle.operator.AsymmetricKeyWrapper;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.OperatorException;

public class JceAsymmetricKeyWrapper extends AsymmetricKeyWrapper {
    private static final Map digests;
    private Map extraMappings;
    private OperatorHelper helper;
    private PublicKey publicKey;
    private SecureRandom random;

    static {
        JceAsymmetricKeyWrapper.digests = new HashMap();
        AlgorithmIdentifier algorithmIdentifier0 = new AlgorithmIdentifier(OIWObjectIdentifiers.idSHA1, DERNull.INSTANCE);
        JceAsymmetricKeyWrapper.digests.put("SHA-1", algorithmIdentifier0);
        AlgorithmIdentifier algorithmIdentifier1 = new AlgorithmIdentifier(OIWObjectIdentifiers.idSHA1, DERNull.INSTANCE);
        JceAsymmetricKeyWrapper.digests.put("SHA-1", algorithmIdentifier1);
        AlgorithmIdentifier algorithmIdentifier2 = new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha224, DERNull.INSTANCE);
        JceAsymmetricKeyWrapper.digests.put("SHA224", algorithmIdentifier2);
        AlgorithmIdentifier algorithmIdentifier3 = new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha224, DERNull.INSTANCE);
        JceAsymmetricKeyWrapper.digests.put("SHA-224", algorithmIdentifier3);
        AlgorithmIdentifier algorithmIdentifier4 = new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha256, DERNull.INSTANCE);
        JceAsymmetricKeyWrapper.digests.put("SHA256", algorithmIdentifier4);
        AlgorithmIdentifier algorithmIdentifier5 = new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha256, DERNull.INSTANCE);
        JceAsymmetricKeyWrapper.digests.put("SHA-256", algorithmIdentifier5);
        AlgorithmIdentifier algorithmIdentifier6 = new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha384, DERNull.INSTANCE);
        JceAsymmetricKeyWrapper.digests.put("SHA384", algorithmIdentifier6);
        AlgorithmIdentifier algorithmIdentifier7 = new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha384, DERNull.INSTANCE);
        JceAsymmetricKeyWrapper.digests.put("SHA-384", algorithmIdentifier7);
        AlgorithmIdentifier algorithmIdentifier8 = new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha512, DERNull.INSTANCE);
        JceAsymmetricKeyWrapper.digests.put("SHA512", algorithmIdentifier8);
        AlgorithmIdentifier algorithmIdentifier9 = new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha512, DERNull.INSTANCE);
        JceAsymmetricKeyWrapper.digests.put("SHA-512", algorithmIdentifier9);
        AlgorithmIdentifier algorithmIdentifier10 = new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha512_224, DERNull.INSTANCE);
        JceAsymmetricKeyWrapper.digests.put("SHA512/224", algorithmIdentifier10);
        AlgorithmIdentifier algorithmIdentifier11 = new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha512_224, DERNull.INSTANCE);
        JceAsymmetricKeyWrapper.digests.put("SHA-512/224", algorithmIdentifier11);
        AlgorithmIdentifier algorithmIdentifier12 = new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha512_224, DERNull.INSTANCE);
        JceAsymmetricKeyWrapper.digests.put("SHA-512(224)", algorithmIdentifier12);
        AlgorithmIdentifier algorithmIdentifier13 = new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha512_256, DERNull.INSTANCE);
        JceAsymmetricKeyWrapper.digests.put("SHA512/256", algorithmIdentifier13);
        AlgorithmIdentifier algorithmIdentifier14 = new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha512_256, DERNull.INSTANCE);
        JceAsymmetricKeyWrapper.digests.put("SHA-512/256", algorithmIdentifier14);
        AlgorithmIdentifier algorithmIdentifier15 = new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha512_256, DERNull.INSTANCE);
        JceAsymmetricKeyWrapper.digests.put("SHA-512(256)", algorithmIdentifier15);
    }

    public JceAsymmetricKeyWrapper(PublicKey publicKey0) {
    }

    public JceAsymmetricKeyWrapper(X509Certificate x509Certificate0) {
    }

    public JceAsymmetricKeyWrapper(AlgorithmParameterSpec algorithmParameterSpec0, PublicKey publicKey0) {
    }

    public JceAsymmetricKeyWrapper(AlgorithmIdentifier algorithmIdentifier0, PublicKey publicKey0) {
        super(algorithmIdentifier0);
        this.helper = new OperatorHelper(new DefaultJcaJceHelper());
        this.extraMappings = new HashMap();
        this.publicKey = publicKey0;
    }

    private static AlgorithmIdentifier extractFromSpec(AlgorithmParameterSpec algorithmParameterSpec0) {
    }

    @Override  // org.bouncycastle.operator.KeyWrapper
    public byte[] generateWrappedKey(GenericKey genericKey0) throws OperatorException {
    }

    private static AlgorithmIdentifier getDigest(String s) {
    }

    public JceAsymmetricKeyWrapper setAlgorithmMapping(ASN1ObjectIdentifier aSN1ObjectIdentifier0, String s) {
    }

    public JceAsymmetricKeyWrapper setProvider(String s) {
    }

    public JceAsymmetricKeyWrapper setProvider(Provider provider0) {
    }

    public JceAsymmetricKeyWrapper setSecureRandom(SecureRandom secureRandom0) {
    }
}

