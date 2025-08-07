package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.cryptopro.CryptoProObjectIdentifiers;
import org.bouncycastle.asn1.cryptopro.ECGOST3410NamedCurves;
import org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x9.X962Parameters;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.asn1.x9.X9ECPoint;
import org.bouncycastle.asn1.x9.X9IntegerConverter;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jce.ECGOST3410NamedCurveTable;
import org.bouncycastle.jce.interfaces.ECPointEncoder;
import org.bouncycastle.jce.spec.ECNamedCurveParameterSpec;
import org.bouncycastle.jce.spec.ECNamedCurveSpec;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECPoint;

public class JCEECPublicKey implements ECPublicKey, ECPointEncoder, org.bouncycastle.jce.interfaces.ECPublicKey {
    private String algorithm;
    private ECParameterSpec ecSpec;
    private GOST3410PublicKeyAlgParameters gostParams;
    private ECPoint q;
    private boolean withCompression;

    public JCEECPublicKey(String s, ECPublicKeySpec eCPublicKeySpec0) {
    }

    public JCEECPublicKey(String s, ECPublicKeyParameters eCPublicKeyParameters0) {
    }

    public JCEECPublicKey(String s, ECPublicKeyParameters eCPublicKeyParameters0, ECParameterSpec eCParameterSpec0) {
    }

    public JCEECPublicKey(String s, ECPublicKeyParameters eCPublicKeyParameters0, org.bouncycastle.jce.spec.ECParameterSpec eCParameterSpec0) {
    }

    public JCEECPublicKey(String s, JCEECPublicKey jCEECPublicKey0) {
    }

    public JCEECPublicKey(String s, org.bouncycastle.jce.spec.ECPublicKeySpec eCPublicKeySpec0) {
        ECParameterSpec eCParameterSpec0;
        this.algorithm = "EC";
        this.algorithm = s;
        this.q = eCPublicKeySpec0.getQ();
        if(eCPublicKeySpec0.getParams() == null) {
            if(this.q.getCurve() == null) {
                this.q = BouncyCastleProvider.CONFIGURATION.getEcImplicitlyCa().getCurve().createPoint(this.q.getAffineXCoord().toBigInteger(), this.q.getAffineYCoord().toBigInteger(), false);
            }
            eCParameterSpec0 = null;
        }
        else {
            eCParameterSpec0 = EC5Util.convertSpec(EC5Util.convertCurve(eCPublicKeySpec0.getParams().getCurve(), eCPublicKeySpec0.getParams().getSeed()), eCPublicKeySpec0.getParams());
        }
        this.ecSpec = eCParameterSpec0;
    }

    public JCEECPublicKey(ECPublicKey eCPublicKey0) {
    }

    JCEECPublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }

    private ECParameterSpec createSpec(EllipticCurve ellipticCurve0, ECDomainParameters eCDomainParameters0) {
    }

    public ECPoint engineGetQ() {
    }

    org.bouncycastle.jce.spec.ECParameterSpec engineGetSpec() {
        ECParameterSpec eCParameterSpec0 = this.ecSpec;
        return eCParameterSpec0 == null ? BouncyCastleProvider.CONFIGURATION.getEcImplicitlyCa() : EC5Util.convertSpec(eCParameterSpec0, this.withCompression);
    }

    @Override
    public boolean equals(Object object0) {
    }

    private void extractBytes(byte[] arr_b, int v, BigInteger bigInteger0) {
    }

    @Override
    public String getAlgorithm() {
    }

    @Override
    public byte[] getEncoded() {
    }

    @Override
    public String getFormat() {
        return "X.509";
    }

    @Override  // org.bouncycastle.jce.interfaces.ECKey
    public org.bouncycastle.jce.spec.ECParameterSpec getParameters() {
    }

    @Override
    public ECParameterSpec getParams() {
    }

    @Override  // org.bouncycastle.jce.interfaces.ECPublicKey
    public ECPoint getQ() {
    }

    @Override
    public java.security.spec.ECPoint getW() {
        return new java.security.spec.ECPoint(this.q.getAffineXCoord().toBigInteger(), this.q.getAffineYCoord().toBigInteger());
    }

    @Override
    public int hashCode() {
    }

    private void populateFromPubKeyInfo(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
        ECCurve eCCurve1;
        ASN1OctetString aSN1OctetString0;
        if(subjectPublicKeyInfo0.getAlgorithmId().getAlgorithm().equals(CryptoProObjectIdentifiers.gostR3410_2001)) {
            this.algorithm = "ECGOST3410";
            try {
                aSN1OctetString0 = (ASN1OctetString)ASN1Primitive.fromByteArray(subjectPublicKeyInfo0.getPublicKeyData().getBytes());
            }
            catch(IOException unused_ex) {
                throw new IllegalArgumentException("error recovering public key");
            }
            byte[] arr_b = aSN1OctetString0.getOctets();
            byte[] arr_b1 = new byte[0x20];
            byte[] arr_b2 = new byte[0x20];
            for(int v = 0; v != 0x20; ++v) {
                arr_b1[v] = arr_b[0x1F - v];
            }
            for(int v1 = 0; v1 != 0x20; ++v1) {
                arr_b2[v1] = arr_b[0x3F - v1];
            }
            this.gostParams = new GOST3410PublicKeyAlgParameters(((ASN1Sequence)subjectPublicKeyInfo0.getAlgorithmId().getParameters()));
            ECNamedCurveParameterSpec eCNamedCurveParameterSpec0 = ECGOST3410NamedCurveTable.getParameterSpec(ECGOST3410NamedCurves.getName(this.gostParams.getPublicKeyParamSet()));
            ECCurve eCCurve0 = eCNamedCurveParameterSpec0.getCurve();
            EllipticCurve ellipticCurve0 = EC5Util.convertCurve(eCCurve0, eCNamedCurveParameterSpec0.getSeed());
            this.q = eCCurve0.createPoint(new BigInteger(1, arr_b1), new BigInteger(1, arr_b2), false);
            this.ecSpec = new ECNamedCurveSpec(ECGOST3410NamedCurves.getName(this.gostParams.getPublicKeyParamSet()), ellipticCurve0, new java.security.spec.ECPoint(eCNamedCurveParameterSpec0.getG().getAffineXCoord().toBigInteger(), eCNamedCurveParameterSpec0.getG().getAffineYCoord().toBigInteger()), eCNamedCurveParameterSpec0.getN(), eCNamedCurveParameterSpec0.getH());
            return;
        }
        X962Parameters x962Parameters0 = new X962Parameters(((ASN1Primitive)subjectPublicKeyInfo0.getAlgorithmId().getParameters()));
        if(x962Parameters0.isNamedCurve()) {
            ASN1ObjectIdentifier aSN1ObjectIdentifier0 = (ASN1ObjectIdentifier)x962Parameters0.getParameters();
            X9ECParameters x9ECParameters0 = ECUtil.getNamedCurveByOid(aSN1ObjectIdentifier0);
            eCCurve1 = x9ECParameters0.getCurve();
            this.ecSpec = new ECNamedCurveSpec(ECUtil.getCurveName(aSN1ObjectIdentifier0), EC5Util.convertCurve(eCCurve1, x9ECParameters0.getSeed()), new java.security.spec.ECPoint(x9ECParameters0.getG().getAffineXCoord().toBigInteger(), x9ECParameters0.getG().getAffineYCoord().toBigInteger()), x9ECParameters0.getN(), x9ECParameters0.getH());
        }
        else if(x962Parameters0.isImplicitlyCA()) {
            this.ecSpec = null;
            eCCurve1 = BouncyCastleProvider.CONFIGURATION.getEcImplicitlyCa().getCurve();
        }
        else {
            X9ECParameters x9ECParameters1 = X9ECParameters.getInstance(x962Parameters0.getParameters());
            eCCurve1 = x9ECParameters1.getCurve();
            this.ecSpec = new ECParameterSpec(EC5Util.convertCurve(eCCurve1, x9ECParameters1.getSeed()), new java.security.spec.ECPoint(x9ECParameters1.getG().getAffineXCoord().toBigInteger(), x9ECParameters1.getG().getAffineYCoord().toBigInteger()), x9ECParameters1.getN(), x9ECParameters1.getH().intValue());
        }
        byte[] arr_b3 = subjectPublicKeyInfo0.getPublicKeyData().getBytes();
        ASN1OctetString aSN1OctetString1 = new DEROctetString(arr_b3);
        if(arr_b3[0] == 4 && arr_b3[1] == arr_b3.length - 2) {
            switch(arr_b3[2]) {
                case 2: 
                case 3: {
                    if(new X9IntegerConverter().getByteLength(eCCurve1) >= arr_b3.length - 3) {
                        try {
                            aSN1OctetString1 = (ASN1OctetString)ASN1Primitive.fromByteArray(arr_b3);
                        }
                        catch(IOException unused_ex) {
                            throw new IllegalArgumentException("error recovering public key");
                        }
                    }
                }
            }
        }
        this.q = new X9ECPoint(eCCurve1, aSN1OctetString1).getPoint();
    }

    private void readObject(ObjectInputStream objectInputStream0) throws IOException, ClassNotFoundException {
    }

    @Override  // org.bouncycastle.jce.interfaces.ECPointEncoder
    public void setPointFormat(String s) {
    }

    @Override
    public String toString() {
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) throws IOException {
    }
}

