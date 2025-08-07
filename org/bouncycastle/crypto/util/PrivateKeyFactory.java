package org.bouncycastle.crypto.util;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.oiw.ElGamalParameter;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.DHParameter;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.pkcs.RSAPrivateKey;
import org.bouncycastle.asn1.sec.ECPrivateKey;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.DSAParameter;
import org.bouncycastle.asn1.x9.ECNamedCurveTable;
import org.bouncycastle.asn1.x9.X962Parameters;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.crypto.ec.CustomNamedCurves;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.DHParameters;
import org.bouncycastle.crypto.params.DHPrivateKeyParameters;
import org.bouncycastle.crypto.params.DSAParameters;
import org.bouncycastle.crypto.params.DSAPrivateKeyParameters;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECNamedDomainParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.crypto.params.ElGamalParameters;
import org.bouncycastle.crypto.params.ElGamalPrivateKeyParameters;
import org.bouncycastle.crypto.params.RSAPrivateCrtKeyParameters;

public class PrivateKeyFactory {
    public static AsymmetricKeyParameter createKey(InputStream inputStream0) throws IOException {
    }

    public static AsymmetricKeyParameter createKey(PrivateKeyInfo privateKeyInfo0) throws IOException {
        AlgorithmIdentifier algorithmIdentifier0 = privateKeyInfo0.getPrivateKeyAlgorithm();
        if(algorithmIdentifier0.getAlgorithm().equals(PKCSObjectIdentifiers.rsaEncryption)) {
            RSAPrivateKey rSAPrivateKey0 = RSAPrivateKey.getInstance(privateKeyInfo0.parsePrivateKey());
            return new RSAPrivateCrtKeyParameters(rSAPrivateKey0.getModulus(), rSAPrivateKey0.getPublicExponent(), rSAPrivateKey0.getPrivateExponent(), rSAPrivateKey0.getPrime1(), rSAPrivateKey0.getPrime2(), rSAPrivateKey0.getExponent1(), rSAPrivateKey0.getExponent2(), rSAPrivateKey0.getCoefficient());
        }
        DSAParameters dSAParameters0 = null;
        if(algorithmIdentifier0.getAlgorithm().equals(PKCSObjectIdentifiers.dhKeyAgreement)) {
            DHParameter dHParameter0 = DHParameter.getInstance(algorithmIdentifier0.getParameters());
            ASN1Integer aSN1Integer0 = (ASN1Integer)privateKeyInfo0.parsePrivateKey();
            BigInteger bigInteger0 = dHParameter0.getL();
            int v = bigInteger0 == null ? 0 : bigInteger0.intValue();
            DHParameters dHParameters0 = new DHParameters(dHParameter0.getP(), dHParameter0.getG(), null, v);
            return new DHPrivateKeyParameters(aSN1Integer0.getValue(), dHParameters0);
        }
        if(algorithmIdentifier0.getAlgorithm().equals(OIWObjectIdentifiers.elGamalAlgorithm)) {
            ElGamalParameter elGamalParameter0 = ElGamalParameter.getInstance(algorithmIdentifier0.getParameters());
            return new ElGamalPrivateKeyParameters(((ASN1Integer)privateKeyInfo0.parsePrivateKey()).getValue(), new ElGamalParameters(elGamalParameter0.getP(), elGamalParameter0.getG()));
        }
        if(algorithmIdentifier0.getAlgorithm().equals(X9ObjectIdentifiers.id_dsa)) {
            ASN1Integer aSN1Integer1 = (ASN1Integer)privateKeyInfo0.parsePrivateKey();
            ASN1Encodable aSN1Encodable0 = algorithmIdentifier0.getParameters();
            if(aSN1Encodable0 != null) {
                DSAParameter dSAParameter0 = DSAParameter.getInstance(aSN1Encodable0.toASN1Primitive());
                dSAParameters0 = new DSAParameters(dSAParameter0.getP(), dSAParameter0.getQ(), dSAParameter0.getG());
            }
            return new DSAPrivateKeyParameters(aSN1Integer1.getValue(), dSAParameters0);
        }
        if(algorithmIdentifier0.getAlgorithm().equals(X9ObjectIdentifiers.id_ecPublicKey)) {
            X962Parameters x962Parameters0 = new X962Parameters(((ASN1Primitive)algorithmIdentifier0.getParameters()));
            if(x962Parameters0.isNamedCurve()) {
                ASN1ObjectIdentifier aSN1ObjectIdentifier0 = (ASN1ObjectIdentifier)x962Parameters0.getParameters();
                X9ECParameters x9ECParameters0 = CustomNamedCurves.getByOID(aSN1ObjectIdentifier0);
                if(x9ECParameters0 == null) {
                    x9ECParameters0 = ECNamedCurveTable.getByOID(aSN1ObjectIdentifier0);
                }
                return new ECPrivateKeyParameters(ECPrivateKey.getInstance(privateKeyInfo0.parsePrivateKey()).getKey(), new ECNamedDomainParameters(aSN1ObjectIdentifier0, x9ECParameters0.getCurve(), x9ECParameters0.getG(), x9ECParameters0.getN(), x9ECParameters0.getH(), x9ECParameters0.getSeed()));
            }
            X9ECParameters x9ECParameters1 = X9ECParameters.getInstance(x962Parameters0.getParameters());
            return new ECPrivateKeyParameters(ECPrivateKey.getInstance(privateKeyInfo0.parsePrivateKey()).getKey(), new ECDomainParameters(x9ECParameters1.getCurve(), x9ECParameters1.getG(), x9ECParameters1.getN(), x9ECParameters1.getH(), x9ECParameters1.getSeed()));
        }
        throw new RuntimeException("algorithm identifier in key not recognised");
    }

    public static AsymmetricKeyParameter createKey(byte[] arr_b) throws IOException {
    }
}

