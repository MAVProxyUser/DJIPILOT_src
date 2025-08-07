package org.bouncycastle.tsp;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.teletrust.TeleTrusTObjectIdentifiers;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.ExtensionsGenerator;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cms.SignerInformation;
import org.bouncycastle.operator.DigestCalculatorProvider;
import org.bouncycastle.util.Integers;

public class TSPUtil {
    private static List EMPTY_LIST;
    private static final Map digestLengths;
    private static final Map digestNames;

    static {
        TSPUtil.EMPTY_LIST = Collections.unmodifiableList(new ArrayList());
        TSPUtil.digestLengths = new HashMap();
        TSPUtil.digestNames = new HashMap();
        TSPUtil.digestLengths.put(PKCSObjectIdentifiers.md5.getId(), Integers.valueOf(16));
        TSPUtil.digestLengths.put(OIWObjectIdentifiers.idSHA1.getId(), Integers.valueOf(20));
        TSPUtil.digestLengths.put(NISTObjectIdentifiers.id_sha224.getId(), Integers.valueOf(28));
        TSPUtil.digestLengths.put(NISTObjectIdentifiers.id_sha256.getId(), Integers.valueOf(0x20));
        TSPUtil.digestLengths.put(NISTObjectIdentifiers.id_sha384.getId(), Integers.valueOf(0x30));
        TSPUtil.digestLengths.put(NISTObjectIdentifiers.id_sha512.getId(), Integers.valueOf(0x40));
        TSPUtil.digestLengths.put(TeleTrusTObjectIdentifiers.ripemd128.getId(), Integers.valueOf(16));
        TSPUtil.digestLengths.put(TeleTrusTObjectIdentifiers.ripemd160.getId(), Integers.valueOf(20));
        TSPUtil.digestLengths.put(TeleTrusTObjectIdentifiers.ripemd256.getId(), Integers.valueOf(0x20));
        TSPUtil.digestLengths.put(CryptoProObjectIdentifiers.gostR3411.getId(), Integers.valueOf(0x20));
        TSPUtil.digestNames.put(PKCSObjectIdentifiers.md5.getId(), "MD5");
        TSPUtil.digestNames.put(OIWObjectIdentifiers.idSHA1.getId(), "SHA1");
        TSPUtil.digestNames.put(NISTObjectIdentifiers.id_sha224.getId(), "SHA224");
        TSPUtil.digestNames.put(NISTObjectIdentifiers.id_sha256.getId(), "SHA256");
        TSPUtil.digestNames.put(NISTObjectIdentifiers.id_sha384.getId(), "SHA384");
        TSPUtil.digestNames.put(NISTObjectIdentifiers.id_sha512.getId(), "SHA512");
        TSPUtil.digestNames.put(PKCSObjectIdentifiers.sha1WithRSAEncryption.getId(), "SHA1");
        TSPUtil.digestNames.put(PKCSObjectIdentifiers.sha224WithRSAEncryption.getId(), "SHA224");
        TSPUtil.digestNames.put(PKCSObjectIdentifiers.sha256WithRSAEncryption.getId(), "SHA256");
        TSPUtil.digestNames.put(PKCSObjectIdentifiers.sha384WithRSAEncryption.getId(), "SHA384");
        TSPUtil.digestNames.put(PKCSObjectIdentifiers.sha512WithRSAEncryption.getId(), "SHA512");
        TSPUtil.digestNames.put(TeleTrusTObjectIdentifiers.ripemd128.getId(), "RIPEMD128");
        TSPUtil.digestNames.put(TeleTrusTObjectIdentifiers.ripemd160.getId(), "RIPEMD160");
        TSPUtil.digestNames.put(TeleTrusTObjectIdentifiers.ripemd256.getId(), "RIPEMD256");
        TSPUtil.digestNames.put(CryptoProObjectIdentifiers.gostR3411.getId(), "GOST3411");
    }

    static void addExtension(ExtensionsGenerator extensionsGenerator0, ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, ASN1Encodable aSN1Encodable0) throws TSPIOException {
    }

    static int getDigestLength(String s) throws TSPException {
    }

    static List getExtensionOIDs(Extensions extensions0) {
    }

    public static Collection getSignatureTimestamps(SignerInformation signerInformation0, DigestCalculatorProvider digestCalculatorProvider0) throws TSPValidationException {
    }

    public static void validateCertificate(X509CertificateHolder x509CertificateHolder0) throws TSPValidationException {
    }
}

