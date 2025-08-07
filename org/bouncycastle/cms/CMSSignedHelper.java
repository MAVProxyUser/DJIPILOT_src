package org.bouncycastle.cms;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Set;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.eac.EACObjectIdentifiers;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.teletrust.TeleTrusTObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.X509ObjectIdentifiers;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.util.Store;

class CMSSignedHelper {
    static final CMSSignedHelper INSTANCE;
    private static final Map digestAlgs;
    private static final Map digestAliases;
    private static final Map encryptionAlgs;

    static {
        CMSSignedHelper.INSTANCE = new CMSSignedHelper();
        CMSSignedHelper.encryptionAlgs = new HashMap();
        CMSSignedHelper.digestAlgs = new HashMap();
        CMSSignedHelper.digestAliases = new HashMap();
        CMSSignedHelper.addEntries(NISTObjectIdentifiers.dsa_with_sha224, "SHA224", "DSA");
        CMSSignedHelper.addEntries(NISTObjectIdentifiers.dsa_with_sha256, "SHA256", "DSA");
        CMSSignedHelper.addEntries(NISTObjectIdentifiers.dsa_with_sha384, "SHA384", "DSA");
        CMSSignedHelper.addEntries(NISTObjectIdentifiers.dsa_with_sha512, "SHA512", "DSA");
        CMSSignedHelper.addEntries(OIWObjectIdentifiers.dsaWithSHA1, "SHA1", "DSA");
        CMSSignedHelper.addEntries(OIWObjectIdentifiers.md4WithRSA, "MD4", "RSA");
        CMSSignedHelper.addEntries(OIWObjectIdentifiers.md4WithRSAEncryption, "MD4", "RSA");
        CMSSignedHelper.addEntries(OIWObjectIdentifiers.md5WithRSA, "MD5", "RSA");
        CMSSignedHelper.addEntries(OIWObjectIdentifiers.sha1WithRSA, "SHA1", "RSA");
        CMSSignedHelper.addEntries(PKCSObjectIdentifiers.md2WithRSAEncryption, "MD2", "RSA");
        CMSSignedHelper.addEntries(PKCSObjectIdentifiers.md4WithRSAEncryption, "MD4", "RSA");
        CMSSignedHelper.addEntries(PKCSObjectIdentifiers.md5WithRSAEncryption, "MD5", "RSA");
        CMSSignedHelper.addEntries(PKCSObjectIdentifiers.sha1WithRSAEncryption, "SHA1", "RSA");
        CMSSignedHelper.addEntries(PKCSObjectIdentifiers.sha224WithRSAEncryption, "SHA224", "RSA");
        CMSSignedHelper.addEntries(PKCSObjectIdentifiers.sha256WithRSAEncryption, "SHA256", "RSA");
        CMSSignedHelper.addEntries(PKCSObjectIdentifiers.sha384WithRSAEncryption, "SHA384", "RSA");
        CMSSignedHelper.addEntries(PKCSObjectIdentifiers.sha512WithRSAEncryption, "SHA512", "RSA");
        CMSSignedHelper.addEntries(X9ObjectIdentifiers.ecdsa_with_SHA1, "SHA1", "ECDSA");
        CMSSignedHelper.addEntries(X9ObjectIdentifiers.ecdsa_with_SHA224, "SHA224", "ECDSA");
        CMSSignedHelper.addEntries(X9ObjectIdentifiers.ecdsa_with_SHA256, "SHA256", "ECDSA");
        CMSSignedHelper.addEntries(X9ObjectIdentifiers.ecdsa_with_SHA384, "SHA384", "ECDSA");
        CMSSignedHelper.addEntries(X9ObjectIdentifiers.ecdsa_with_SHA512, "SHA512", "ECDSA");
        CMSSignedHelper.addEntries(X9ObjectIdentifiers.id_dsa_with_sha1, "SHA1", "DSA");
        CMSSignedHelper.addEntries(EACObjectIdentifiers.id_TA_ECDSA_SHA_1, "SHA1", "ECDSA");
        CMSSignedHelper.addEntries(EACObjectIdentifiers.id_TA_ECDSA_SHA_224, "SHA224", "ECDSA");
        CMSSignedHelper.addEntries(EACObjectIdentifiers.id_TA_ECDSA_SHA_256, "SHA256", "ECDSA");
        CMSSignedHelper.addEntries(EACObjectIdentifiers.id_TA_ECDSA_SHA_384, "SHA384", "ECDSA");
        CMSSignedHelper.addEntries(EACObjectIdentifiers.id_TA_ECDSA_SHA_512, "SHA512", "ECDSA");
        CMSSignedHelper.addEntries(EACObjectIdentifiers.id_TA_RSA_v1_5_SHA_1, "SHA1", "RSA");
        CMSSignedHelper.addEntries(EACObjectIdentifiers.id_TA_RSA_v1_5_SHA_256, "SHA256", "RSA");
        CMSSignedHelper.addEntries(EACObjectIdentifiers.id_TA_RSA_PSS_SHA_1, "SHA1", "RSAandMGF1");
        CMSSignedHelper.addEntries(EACObjectIdentifiers.id_TA_RSA_PSS_SHA_256, "SHA256", "RSAandMGF1");
        CMSSignedHelper.encryptionAlgs.put(X9ObjectIdentifiers.id_dsa.getId(), "DSA");
        CMSSignedHelper.encryptionAlgs.put(PKCSObjectIdentifiers.rsaEncryption.getId(), "RSA");
        CMSSignedHelper.encryptionAlgs.put(TeleTrusTObjectIdentifiers.teleTrusTRSAsignatureAlgorithm, "RSA");
        CMSSignedHelper.encryptionAlgs.put(X509ObjectIdentifiers.id_ea_rsa.getId(), "RSA");
        CMSSignedHelper.encryptionAlgs.put(CMSSignedDataGenerator.ENCRYPTION_RSA_PSS, "RSAandMGF1");
        CMSSignedHelper.encryptionAlgs.put(CryptoProObjectIdentifiers.gostR3410_94.getId(), "GOST3410");
        CMSSignedHelper.encryptionAlgs.put(CryptoProObjectIdentifiers.gostR3410_2001.getId(), "ECGOST3410");
        CMSSignedHelper.encryptionAlgs.put("1.3.6.1.4.1.5849.1.6.2", "ECGOST3410");
        CMSSignedHelper.encryptionAlgs.put("1.3.6.1.4.1.5849.1.1.5", "GOST3410");
        CMSSignedHelper.encryptionAlgs.put(CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_2001.getId(), "ECGOST3410");
        CMSSignedHelper.encryptionAlgs.put(CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_94.getId(), "GOST3410");
        CMSSignedHelper.digestAlgs.put(PKCSObjectIdentifiers.md2.getId(), "MD2");
        CMSSignedHelper.digestAlgs.put(PKCSObjectIdentifiers.md4.getId(), "MD4");
        CMSSignedHelper.digestAlgs.put(PKCSObjectIdentifiers.md5.getId(), "MD5");
        CMSSignedHelper.digestAlgs.put(OIWObjectIdentifiers.idSHA1.getId(), "SHA1");
        CMSSignedHelper.digestAlgs.put(NISTObjectIdentifiers.id_sha224.getId(), "SHA224");
        CMSSignedHelper.digestAlgs.put(NISTObjectIdentifiers.id_sha256.getId(), "SHA256");
        CMSSignedHelper.digestAlgs.put(NISTObjectIdentifiers.id_sha384.getId(), "SHA384");
        CMSSignedHelper.digestAlgs.put(NISTObjectIdentifiers.id_sha512.getId(), "SHA512");
        CMSSignedHelper.digestAlgs.put(TeleTrusTObjectIdentifiers.ripemd128.getId(), "RIPEMD128");
        CMSSignedHelper.digestAlgs.put(TeleTrusTObjectIdentifiers.ripemd160.getId(), "RIPEMD160");
        CMSSignedHelper.digestAlgs.put(TeleTrusTObjectIdentifiers.ripemd256.getId(), "RIPEMD256");
        CMSSignedHelper.digestAlgs.put(CryptoProObjectIdentifiers.gostR3411.getId(), "GOST3411");
        CMSSignedHelper.digestAlgs.put("1.3.6.1.4.1.5849.1.2.1", "GOST3411");
        CMSSignedHelper.digestAliases.put("SHA1", new String[]{"SHA-1"});
        CMSSignedHelper.digestAliases.put("SHA224", new String[]{"SHA-224"});
        CMSSignedHelper.digestAliases.put("SHA256", new String[]{"SHA-256"});
        CMSSignedHelper.digestAliases.put("SHA384", new String[]{"SHA-384"});
        CMSSignedHelper.digestAliases.put("SHA512", new String[]{"SHA-512"});
    }

    private static void addEntries(ASN1ObjectIdentifier aSN1ObjectIdentifier0, String s, String s1) {
    }

    AlgorithmIdentifier fixAlgID(AlgorithmIdentifier algorithmIdentifier0) {
    }

    Store getAttributeCertificates(ASN1Set aSN1Set0) {
    }

    Store getCRLs(ASN1Set aSN1Set0) {
    }

    Store getCertificates(ASN1Set aSN1Set0) {
    }

    String getEncryptionAlgName(String s) {
    }

    Store getOtherRevocationInfo(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Set aSN1Set0) {
    }

    void setSigningDigestAlgorithmMapping(ASN1ObjectIdentifier aSN1ObjectIdentifier0, String s) {
    }

    void setSigningEncryptionAlgorithmMapping(ASN1ObjectIdentifier aSN1ObjectIdentifier0, String s) {
        CMSSignedHelper.encryptionAlgs.put(aSN1ObjectIdentifier0.getId(), s);
    }
}

