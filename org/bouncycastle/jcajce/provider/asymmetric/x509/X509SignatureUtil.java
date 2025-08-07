package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.security.SignatureException;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Null;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.jcajce.util.MessageDigestUtils;

class X509SignatureUtil {
    private static final ASN1Null derNull;

    static {
    }

    private static String getDigestAlgName(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
        String s = MessageDigestUtils.getDigestName(aSN1ObjectIdentifier0);
        int v = s.indexOf(45);
        return v <= 0 || (s.startsWith("SHA3")) ? MessageDigestUtils.getDigestName(aSN1ObjectIdentifier0) : s.substring(0, v) + s.substring(v + 1);
    }

    static String getSignatureName(AlgorithmIdentifier algorithmIdentifier0) {
    }

    static void setSignatureParameters(Signature signature0, ASN1Encodable aSN1Encodable0) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
    }
}

