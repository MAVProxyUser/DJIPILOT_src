package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.DSAParams;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.DSAParameters;

public class DSAUtil {
    public static final ASN1ObjectIdentifier[] dsaOids;

    static {
    }

    public static AsymmetricKeyParameter generatePrivateKeyParameter(PrivateKey privateKey0) throws InvalidKeyException {
    }

    public static AsymmetricKeyParameter generatePublicKeyParameter(PublicKey publicKey0) throws InvalidKeyException {
    }

    public static boolean isDsaOid(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    static DSAParameters toDSAParameters(DSAParams dSAParams0) {
    }
}

