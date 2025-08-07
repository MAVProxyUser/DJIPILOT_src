package org.bouncycastle.jcajce.provider.asymmetric.ecgost;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.cryptopro.ECGOST3410NamedCurves;
import org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jce.ECGOST3410NamedCurveTable;
import org.bouncycastle.jce.interfaces.ECPointEncoder;
import org.bouncycastle.jce.spec.ECNamedCurveParameterSpec;
import org.bouncycastle.jce.spec.ECNamedCurveSpec;
import org.bouncycastle.math.ec.ECCurve;

public class BCECGOST3410PublicKey implements ECPublicKey, ECPointEncoder, org.bouncycastle.jce.interfaces.ECPublicKey {
    private String algorithm;
    private transient ECPublicKeyParameters ecPublicKey;
    private transient ECParameterSpec ecSpec;
    private transient GOST3410PublicKeyAlgParameters gostParams;
    static final long serialVersionUID;
    private boolean withCompression;

    public BCECGOST3410PublicKey(String s, ECPublicKeyParameters eCPublicKeyParameters0) {
        this.algorithm = "ECGOST3410";
        this.algorithm = s;
        this.ecPublicKey = eCPublicKeyParameters0;
        this.ecSpec = null;
    }

    public BCECGOST3410PublicKey(String s, ECPublicKeyParameters eCPublicKeyParameters0, ECParameterSpec eCParameterSpec0) {
    }

    public BCECGOST3410PublicKey(String s, ECPublicKeyParameters eCPublicKeyParameters0, org.bouncycastle.jce.spec.ECParameterSpec eCParameterSpec0) {
    }

    public BCECGOST3410PublicKey(ECPublicKey eCPublicKey0) {
    }

    public BCECGOST3410PublicKey(ECPublicKeySpec eCPublicKeySpec0) {
    }

    BCECGOST3410PublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
        this.algorithm = "ECGOST3410";
        this.populateFromPubKeyInfo(subjectPublicKeyInfo0);
    }

    public BCECGOST3410PublicKey(BCECGOST3410PublicKey bCECGOST3410PublicKey0) {
    }

    public BCECGOST3410PublicKey(org.bouncycastle.jce.spec.ECPublicKeySpec eCPublicKeySpec0, ProviderConfiguration providerConfiguration0) {
        this.algorithm = "ECGOST3410";
        if(eCPublicKeySpec0.getParams() != null) {
            EllipticCurve ellipticCurve0 = EC5Util.convertCurve(eCPublicKeySpec0.getParams().getCurve(), eCPublicKeySpec0.getParams().getSeed());
            this.ecPublicKey = new ECPublicKeyParameters(eCPublicKeySpec0.getQ(), ECUtil.getDomainParameters(providerConfiguration0, eCPublicKeySpec0.getParams()));
            this.ecSpec = EC5Util.convertSpec(ellipticCurve0, eCPublicKeySpec0.getParams());
            return;
        }
        this.ecPublicKey = new ECPublicKeyParameters(providerConfiguration0.getEcImplicitlyCa().getCurve().createPoint(eCPublicKeySpec0.getQ().getAffineXCoord().toBigInteger(), eCPublicKeySpec0.getQ().getAffineYCoord().toBigInteger()), EC5Util.getDomainParameters(providerConfiguration0, ((ECParameterSpec)0)));
        this.ecSpec = null;
    }

    private ECParameterSpec createSpec(EllipticCurve ellipticCurve0, ECDomainParameters eCDomainParameters0) {
        return new ECParameterSpec(ellipticCurve0, new ECPoint(eCDomainParameters0.getG().getAffineXCoord().toBigInteger(), eCDomainParameters0.getG().getAffineYCoord().toBigInteger()), eCDomainParameters0.getN(), eCDomainParameters0.getH().intValue());
    }

    ECPublicKeyParameters engineGetKeyParameters() {
    }

    org.bouncycastle.jce.spec.ECParameterSpec engineGetSpec() {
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
    }

    public GOST3410PublicKeyAlgParameters getGostParams() {
    }

    @Override  // org.bouncycastle.jce.interfaces.ECKey
    public org.bouncycastle.jce.spec.ECParameterSpec getParameters() {
    }

    @Override
    public ECParameterSpec getParams() {
    }

    @Override  // org.bouncycastle.jce.interfaces.ECPublicKey
    public org.bouncycastle.math.ec.ECPoint getQ() {
    }

    @Override
    public ECPoint getW() {
    }

    @Override
    public int hashCode() {
        return this.ecPublicKey.getQ().hashCode() ^ this.engineGetSpec().hashCode();
    }

    private void populateFromPubKeyInfo(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
        ASN1OctetString aSN1OctetString0;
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
        for(int v1 = 0; v1 != 0x20; ++v1) {
            arr_b1[v1] = arr_b[0x1F - v1];
        }
        for(int v = 0; v != 0x20; ++v) {
            arr_b2[v] = arr_b[0x3F - v];
        }
        this.gostParams = GOST3410PublicKeyAlgParameters.getInstance(subjectPublicKeyInfo0.getAlgorithm().getParameters());
        ECNamedCurveParameterSpec eCNamedCurveParameterSpec0 = ECGOST3410NamedCurveTable.getParameterSpec(ECGOST3410NamedCurves.getName(this.gostParams.getPublicKeyParamSet()));
        ECCurve eCCurve0 = eCNamedCurveParameterSpec0.getCurve();
        EllipticCurve ellipticCurve0 = EC5Util.convertCurve(eCCurve0, eCNamedCurveParameterSpec0.getSeed());
        this.ecPublicKey = new ECPublicKeyParameters(eCCurve0.createPoint(new BigInteger(1, arr_b1), new BigInteger(1, arr_b2)), ECUtil.getDomainParameters(null, eCNamedCurveParameterSpec0));
        this.ecSpec = new ECNamedCurveSpec(ECGOST3410NamedCurves.getName(this.gostParams.getPublicKeyParamSet()), ellipticCurve0, new ECPoint(eCNamedCurveParameterSpec0.getG().getAffineXCoord().toBigInteger(), eCNamedCurveParameterSpec0.getG().getAffineYCoord().toBigInteger()), eCNamedCurveParameterSpec0.getN(), eCNamedCurveParameterSpec0.getH());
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

