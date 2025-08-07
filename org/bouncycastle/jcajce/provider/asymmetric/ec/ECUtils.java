package org.bouncycastle.jcajce.provider.asymmetric.ec;

import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.PublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.x9.X962Parameters;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jce.spec.ECNamedCurveSpec;
import org.bouncycastle.math.ec.ECCurve;

class ECUtils {
    static AsymmetricKeyParameter generatePublicKeyParameter(PublicKey publicKey0) throws InvalidKeyException {
    }

    static X9ECParameters getDomainParametersFromGenSpec(ECGenParameterSpec eCGenParameterSpec0) {
    }

    static X962Parameters getDomainParametersFromName(ECParameterSpec eCParameterSpec0, boolean z) {
        if((eCParameterSpec0 instanceof ECNamedCurveSpec)) {
            ASN1ObjectIdentifier aSN1ObjectIdentifier0 = ECUtil.getNamedCurveOid(((ECNamedCurveSpec)eCParameterSpec0).getName());
            if(aSN1ObjectIdentifier0 == null) {
                aSN1ObjectIdentifier0 = new ASN1ObjectIdentifier(((ECNamedCurveSpec)eCParameterSpec0).getName());
            }
            return new X962Parameters(aSN1ObjectIdentifier0);
        }
        if(eCParameterSpec0 == null) {
            return new X962Parameters(DERNull.INSTANCE);
        }
        ECCurve eCCurve0 = EC5Util.convertCurve(eCParameterSpec0.getCurve());
        return new X962Parameters(new X9ECParameters(eCCurve0, EC5Util.convertPoint(eCCurve0, eCParameterSpec0.getGenerator(), z), eCParameterSpec0.getOrder(), BigInteger.valueOf(eCParameterSpec0.getCofactor()), eCParameterSpec0.getCurve().getSeed()));
    }

    static X9ECParameters getDomainParametersFromName(String s) {
        try {
            if(s.charAt(0) >= 0x30 && s.charAt(0) <= 50) {
                return ECUtil.getNamedCurveByOid(new ASN1ObjectIdentifier(s));
            }
            if(s.indexOf(0x20) > 0) {
                s = s.substring(s.indexOf(0x20) + 1);
            }
            return ECUtil.getNamedCurveByName(s);
        }
        catch(IllegalArgumentException unused_ex) {
            return ECUtil.getNamedCurveByName(s);
        }
    }
}

