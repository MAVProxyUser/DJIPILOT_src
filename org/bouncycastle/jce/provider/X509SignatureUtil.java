package org.bouncycastle.jce.provider;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.security.SignatureException;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Null;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

class X509SignatureUtil {
    private static final ASN1Null derNull;

    static {
    }

    private static String getDigestAlgName(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    static String getSignatureName(AlgorithmIdentifier algorithmIdentifier0) {
    }

    static void setSignatureParameters(Signature signature0, ASN1Encodable aSN1Encodable0) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
    }
}

