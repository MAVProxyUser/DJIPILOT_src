package org.bouncycastle.jcajce.provider.asymmetric.util;

import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.cryptopro.ECGOST3410NamedCurves;
import org.bouncycastle.asn1.nist.NISTNamedCurves;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.sec.SECNamedCurves;
import org.bouncycastle.asn1.teletrust.TeleTrusTNamedCurves;
import org.bouncycastle.asn1.x9.X962NamedCurves;
import org.bouncycastle.asn1.x9.X962Parameters;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jce.interfaces.ECPrivateKey;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.spec.ECParameterSpec;

public class ECUtil {
    static int[] convertMidTerms(int[] arr_v) {
    }

    public static AsymmetricKeyParameter generatePrivateKeyParameter(PrivateKey privateKey0) throws InvalidKeyException {
        if((privateKey0 instanceof ECPrivateKey)) {
            ECParameterSpec eCParameterSpec0 = ((ECPrivateKey)privateKey0).getParameters();
            if(eCParameterSpec0 == null) {
                eCParameterSpec0 = BouncyCastleProvider.CONFIGURATION.getEcImplicitlyCa();
            }
            return new ECPrivateKeyParameters(((ECPrivateKey)privateKey0).getD(), new ECDomainParameters(eCParameterSpec0.getCurve(), eCParameterSpec0.getG(), eCParameterSpec0.getN(), eCParameterSpec0.getH(), eCParameterSpec0.getSeed()));
        }
        if((privateKey0 instanceof java.security.interfaces.ECPrivateKey)) {
            ECParameterSpec eCParameterSpec1 = EC5Util.convertSpec(((java.security.interfaces.ECPrivateKey)privateKey0).getParams(), false);
            return new ECPrivateKeyParameters(((java.security.interfaces.ECPrivateKey)privateKey0).getS(), new ECDomainParameters(eCParameterSpec1.getCurve(), eCParameterSpec1.getG(), eCParameterSpec1.getN(), eCParameterSpec1.getH(), eCParameterSpec1.getSeed()));
        }
        try {
            byte[] arr_b = privateKey0.getEncoded();
            if(arr_b == null) {
                throw new InvalidKeyException("no encoding for EC private key");
            }
            PrivateKey privateKey1 = BouncyCastleProvider.getPrivateKey(PrivateKeyInfo.getInstance(arr_b));
            if(!(privateKey1 instanceof java.security.interfaces.ECPrivateKey)) {
                throw new InvalidKeyException("can\'t identify EC private key.");
            }
            return ECUtil.generatePrivateKeyParameter(privateKey1);
        }
        catch(Exception exception0) {
            throw new InvalidKeyException("cannot identify EC private key: " + exception0.toString());
        }
        throw new InvalidKeyException("can\'t identify EC private key.");
    }

    public static AsymmetricKeyParameter generatePublicKeyParameter(PublicKey publicKey0) throws InvalidKeyException {
    }

    public static String getCurveName(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
        String s = X962NamedCurves.getName(aSN1ObjectIdentifier0);
        if(s == null) {
            s = SECNamedCurves.getName(aSN1ObjectIdentifier0);
            if(s == null) {
                s = NISTNamedCurves.getName(aSN1ObjectIdentifier0);
            }
            if(s == null) {
                s = TeleTrusTNamedCurves.getName(aSN1ObjectIdentifier0);
            }
            return s == null ? ECGOST3410NamedCurves.getName(aSN1ObjectIdentifier0) : s;
        }
        return s;
    }

    public static ECDomainParameters getDomainParameters(ProviderConfiguration providerConfiguration0, X962Parameters x962Parameters0) {
    }

    public static ECDomainParameters getDomainParameters(ProviderConfiguration providerConfiguration0, ECParameterSpec eCParameterSpec0) {
    }

    public static X9ECParameters getNamedCurveByName(String s) {
    }

    public static X9ECParameters getNamedCurveByOid(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public static ASN1ObjectIdentifier getNamedCurveOid(String s) {
    }

    public static ASN1ObjectIdentifier getNamedCurveOid(ECParameterSpec eCParameterSpec0) {
    }

    public static int getOrderBitLength(ProviderConfiguration providerConfiguration0, BigInteger bigInteger0, BigInteger bigInteger1) {
    }

    private static ASN1ObjectIdentifier lookupOidByName(String s) {
    }
}

