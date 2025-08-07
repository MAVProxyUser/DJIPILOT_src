package org.bouncycastle.tsp;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.teletrust.TeleTrusTObjectIdentifiers;

public interface TSPAlgorithms {
    public static final Set ALLOWED;
    public static final ASN1ObjectIdentifier GOST3411;
    public static final ASN1ObjectIdentifier MD5;
    public static final ASN1ObjectIdentifier RIPEMD128;
    public static final ASN1ObjectIdentifier RIPEMD160;
    public static final ASN1ObjectIdentifier RIPEMD256;
    public static final ASN1ObjectIdentifier SHA1;
    public static final ASN1ObjectIdentifier SHA224;
    public static final ASN1ObjectIdentifier SHA256;
    public static final ASN1ObjectIdentifier SHA384;
    public static final ASN1ObjectIdentifier SHA512;

    static {
        TSPAlgorithms.MD5 = PKCSObjectIdentifiers.md5;
        TSPAlgorithms.SHA1 = OIWObjectIdentifiers.idSHA1;
        TSPAlgorithms.SHA224 = NISTObjectIdentifiers.id_sha224;
        TSPAlgorithms.SHA256 = NISTObjectIdentifiers.id_sha256;
        TSPAlgorithms.SHA384 = NISTObjectIdentifiers.id_sha384;
        TSPAlgorithms.SHA512 = NISTObjectIdentifiers.id_sha512;
        TSPAlgorithms.RIPEMD128 = TeleTrusTObjectIdentifiers.ripemd128;
        TSPAlgorithms.RIPEMD160 = TeleTrusTObjectIdentifiers.ripemd160;
        TSPAlgorithms.RIPEMD256 = TeleTrusTObjectIdentifiers.ripemd256;
        TSPAlgorithms.GOST3411 = CryptoProObjectIdentifiers.gostR3411;
        TSPAlgorithms.ALLOWED = new HashSet(Arrays.asList(new ASN1ObjectIdentifier[]{TSPAlgorithms.GOST3411, TSPAlgorithms.MD5, TSPAlgorithms.SHA1, TSPAlgorithms.SHA224, TSPAlgorithms.SHA256, TSPAlgorithms.SHA384, TSPAlgorithms.SHA512, TSPAlgorithms.RIPEMD128, TSPAlgorithms.RIPEMD160, TSPAlgorithms.RIPEMD256}));
    }
}

