package org.bouncycastle.crypto.util;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.pkcs.RSAPrivateKey;
import org.bouncycastle.asn1.sec.ECPrivateKey;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.DSAParameter;
import org.bouncycastle.asn1.x9.X962Parameters;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.DSAParameters;
import org.bouncycastle.crypto.params.DSAPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECNamedDomainParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.RSAKeyParameters;
import org.bouncycastle.crypto.params.RSAPrivateCrtKeyParameters;

public class PrivateKeyInfoFactory {
    public static PrivateKeyInfo createPrivateKeyInfo(AsymmetricKeyParameter asymmetricKeyParameter0) throws IOException {
        X962Parameters x962Parameters0;
        if((asymmetricKeyParameter0 instanceof RSAKeyParameters)) {
            return new PrivateKeyInfo(new AlgorithmIdentifier(PKCSObjectIdentifiers.rsaEncryption, DERNull.INSTANCE), new RSAPrivateKey(((RSAPrivateCrtKeyParameters)asymmetricKeyParameter0).getModulus(), ((RSAPrivateCrtKeyParameters)asymmetricKeyParameter0).getPublicExponent(), ((RSAPrivateCrtKeyParameters)asymmetricKeyParameter0).getExponent(), ((RSAPrivateCrtKeyParameters)asymmetricKeyParameter0).getP(), ((RSAPrivateCrtKeyParameters)asymmetricKeyParameter0).getQ(), ((RSAPrivateCrtKeyParameters)asymmetricKeyParameter0).getDP(), ((RSAPrivateCrtKeyParameters)asymmetricKeyParameter0).getDQ(), ((RSAPrivateCrtKeyParameters)asymmetricKeyParameter0).getQInv()));
        }
        if((asymmetricKeyParameter0 instanceof DSAPrivateKeyParameters)) {
            DSAParameters dSAParameters0 = ((DSAPrivateKeyParameters)asymmetricKeyParameter0).getParameters();
            return new PrivateKeyInfo(new AlgorithmIdentifier(X9ObjectIdentifiers.id_dsa, new DSAParameter(dSAParameters0.getP(), dSAParameters0.getQ(), dSAParameters0.getG())), new ASN1Integer(((DSAPrivateKeyParameters)asymmetricKeyParameter0).getX()));
        }
        if((asymmetricKeyParameter0 instanceof ECPrivateKeyParameters)) {
            ECDomainParameters eCDomainParameters0 = ((ECPrivateKeyParameters)asymmetricKeyParameter0).getParameters();
            if(eCDomainParameters0 == null) {
                x962Parameters0 = new X962Parameters(DERNull.INSTANCE);
                int v = ((ECPrivateKeyParameters)asymmetricKeyParameter0).getD().bitLength();
                return new PrivateKeyInfo(new AlgorithmIdentifier(X9ObjectIdentifiers.id_ecPublicKey, x962Parameters0), new ECPrivateKey(v, ((ECPrivateKeyParameters)asymmetricKeyParameter0).getD(), x962Parameters0));
            }
            if((eCDomainParameters0 instanceof ECNamedDomainParameters)) {
                X962Parameters x962Parameters1 = new X962Parameters(((ECNamedDomainParameters)eCDomainParameters0).getName());
                return new PrivateKeyInfo(new AlgorithmIdentifier(X9ObjectIdentifiers.id_ecPublicKey, x962Parameters1), new ECPrivateKey(eCDomainParameters0.getN().bitLength(), ((ECPrivateKeyParameters)asymmetricKeyParameter0).getD(), x962Parameters1));
            }
            x962Parameters0 = new X962Parameters(new X9ECParameters(eCDomainParameters0.getCurve(), eCDomainParameters0.getG(), eCDomainParameters0.getN(), eCDomainParameters0.getH(), eCDomainParameters0.getSeed()));
            return new PrivateKeyInfo(new AlgorithmIdentifier(X9ObjectIdentifiers.id_ecPublicKey, x962Parameters0), new ECPrivateKey(eCDomainParameters0.getN().bitLength(), ((ECPrivateKeyParameters)asymmetricKeyParameter0).getD(), x962Parameters0));
        }
        throw new IOException("key parameters not recognised.");
    }
}

