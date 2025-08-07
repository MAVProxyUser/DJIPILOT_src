package org.bouncycastle.jcajce.util;

import java.io.IOException;
import java.security.AlgorithmParameters;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;

public class JcaJceUtils {
    public static ASN1Encodable extractParameters(AlgorithmParameters algorithmParameters0) throws IOException {
    }

    public static String getDigestAlgName(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public static void loadParameters(AlgorithmParameters algorithmParameters0, ASN1Encodable aSN1Encodable0) throws IOException {
        try {
            algorithmParameters0.init(aSN1Encodable0.toASN1Primitive().getEncoded(), "ASN.1");
        }
        catch(Exception unused_ex) {
            algorithmParameters0.init(aSN1Encodable0.toASN1Primitive().getEncoded());
        }
    }
}

