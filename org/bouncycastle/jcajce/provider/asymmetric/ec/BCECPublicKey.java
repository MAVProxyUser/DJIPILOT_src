package org.bouncycastle.jcajce.provider.asymmetric.ec;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jce.interfaces.ECPointEncoder;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECPoint;
import org.bouncycastle.util.Strings;

public class BCECPublicKey implements ECPublicKey, ECPointEncoder, org.bouncycastle.jce.interfaces.ECPublicKey {
    private String algorithm;
    private transient ProviderConfiguration configuration;
    private transient ECPublicKeyParameters ecPublicKey;
    private transient ECParameterSpec ecSpec;
    static final long serialVersionUID;
    private boolean withCompression;

    public BCECPublicKey(String s, ECPublicKeySpec eCPublicKeySpec0, ProviderConfiguration providerConfiguration0) {
    }

    BCECPublicKey(String s, SubjectPublicKeyInfo subjectPublicKeyInfo0, ProviderConfiguration providerConfiguration0) {
        this.algorithm = "EC";
        this.algorithm = s;
        this.configuration = providerConfiguration0;
        this.populateFromPubKeyInfo(subjectPublicKeyInfo0);
    }

    public BCECPublicKey(String s, ECPublicKeyParameters eCPublicKeyParameters0, ECParameterSpec eCParameterSpec0, ProviderConfiguration providerConfiguration0) {
        this.algorithm = "EC";
        ECDomainParameters eCDomainParameters0 = eCPublicKeyParameters0.getParameters();
        this.algorithm = s;
        this.ecPublicKey = eCPublicKeyParameters0;
        this.ecSpec = eCParameterSpec0 == null ? this.createSpec(EC5Util.convertCurve(eCDomainParameters0.getCurve(), eCDomainParameters0.getSeed()), eCDomainParameters0) : eCParameterSpec0;
        this.configuration = providerConfiguration0;
    }

    public BCECPublicKey(String s, ECPublicKeyParameters eCPublicKeyParameters0, ProviderConfiguration providerConfiguration0) {
    }

    public BCECPublicKey(String s, ECPublicKeyParameters eCPublicKeyParameters0, org.bouncycastle.jce.spec.ECParameterSpec eCParameterSpec0, ProviderConfiguration providerConfiguration0) {
    }

    public BCECPublicKey(String s, BCECPublicKey bCECPublicKey0) {
        this.algorithm = "EC";
        this.algorithm = s;
        this.ecPublicKey = bCECPublicKey0.ecPublicKey;
        this.ecSpec = bCECPublicKey0.ecSpec;
        this.withCompression = bCECPublicKey0.withCompression;
        this.configuration = bCECPublicKey0.configuration;
    }

    public BCECPublicKey(String s, org.bouncycastle.jce.spec.ECPublicKeySpec eCPublicKeySpec0, ProviderConfiguration providerConfiguration0) {
        this.algorithm = "EC";
        this.algorithm = s;
        if(eCPublicKeySpec0.getParams() == null) {
            ECCurve eCCurve0 = providerConfiguration0.getEcImplicitlyCa().getCurve();
            ECDomainParameters eCDomainParameters0 = EC5Util.getDomainParameters(providerConfiguration0, ((ECParameterSpec)0));
            this.ecPublicKey = new ECPublicKeyParameters(eCCurve0.createPoint(eCPublicKeySpec0.getQ().getAffineXCoord().toBigInteger(), eCPublicKeySpec0.getQ().getAffineYCoord().toBigInteger()), eCDomainParameters0);
            this.ecSpec = null;
        }
        else {
            EllipticCurve ellipticCurve0 = EC5Util.convertCurve(eCPublicKeySpec0.getParams().getCurve(), eCPublicKeySpec0.getParams().getSeed());
            this.ecPublicKey = new ECPublicKeyParameters(eCPublicKeySpec0.getQ(), ECUtil.getDomainParameters(providerConfiguration0, eCPublicKeySpec0.getParams()));
            this.ecSpec = EC5Util.convertSpec(ellipticCurve0, eCPublicKeySpec0.getParams());
        }
        this.configuration = providerConfiguration0;
    }

    public BCECPublicKey(ECPublicKey eCPublicKey0, ProviderConfiguration providerConfiguration0) {
    }

    private ECParameterSpec createSpec(EllipticCurve ellipticCurve0, ECDomainParameters eCDomainParameters0) {
    }

    ECPublicKeyParameters engineGetKeyParameters() {
    }

    org.bouncycastle.jce.spec.ECParameterSpec engineGetSpec() {
    }

    @Override
    public boolean equals(Object object0) {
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
    }

    @Override
    public int hashCode() {
        return this.ecPublicKey.getQ().hashCode() ^ this.engineGetSpec().hashCode();
    }

    private void populateFromPubKeyInfo(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }

    private void readObject(ObjectInputStream objectInputStream0) throws IOException, ClassNotFoundException {
    }

    @Override  // org.bouncycastle.jce.interfaces.ECPointEncoder
    public void setPointFormat(String s) {
    }

    @Override
    public String toString() {
        String s = Strings.lineSeparator();
        ECPoint eCPoint0 = this.ecPublicKey.getQ();
        return "EC Public Key" + s + "            X: " + eCPoint0.getAffineXCoord().toBigInteger().toString(16) + s + "            Y: " + eCPoint0.getAffineYCoord().toBigInteger().toString(16) + s;
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) throws IOException {
    }
}

