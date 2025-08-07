package org.bouncycastle.jcajce.provider.asymmetric.dstu;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import org.bouncycastle.asn1.ua.DSTU4145Params;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPublicKeyParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jce.interfaces.ECPointEncoder;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.math.ec.ECPoint;

public class BCDSTU4145PublicKey implements ECPublicKey, ECPointEncoder, org.bouncycastle.jce.interfaces.ECPublicKey {
    private String algorithm;
    private transient DSTU4145Params dstuParams;
    private transient ECPublicKeyParameters ecPublicKey;
    private transient ECParameterSpec ecSpec;
    static final long serialVersionUID;
    private boolean withCompression;

    public BCDSTU4145PublicKey(String s, ECPublicKeyParameters eCPublicKeyParameters0) {
    }

    public BCDSTU4145PublicKey(String s, ECPublicKeyParameters eCPublicKeyParameters0, ECParameterSpec eCParameterSpec0) {
    }

    public BCDSTU4145PublicKey(String s, ECPublicKeyParameters eCPublicKeyParameters0, org.bouncycastle.jce.spec.ECParameterSpec eCParameterSpec0) {
    }

    public BCDSTU4145PublicKey(ECPublicKeySpec eCPublicKeySpec0) {
    }

    BCDSTU4145PublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }

    public BCDSTU4145PublicKey(BCDSTU4145PublicKey bCDSTU4145PublicKey0) {
    }

    public BCDSTU4145PublicKey(org.bouncycastle.jce.spec.ECPublicKeySpec eCPublicKeySpec0, ProviderConfiguration providerConfiguration0) {
    }

    private ECParameterSpec createSpec(EllipticCurve ellipticCurve0, ECDomainParameters eCDomainParameters0) {
    }

    ECPublicKeyParameters engineGetKeyParameters() {
    }

    org.bouncycastle.jce.spec.ECParameterSpec engineGetSpec() {
        ECParameterSpec eCParameterSpec0 = this.ecSpec;
        return eCParameterSpec0 == null ? BouncyCastleProvider.CONFIGURATION.getEcImplicitlyCa() : EC5Util.convertSpec(eCParameterSpec0, this.withCompression);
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
        return this.ecSpec == null ? null : EC5Util.convertSpec(this.ecSpec, this.withCompression);
    }

    @Override
    public ECParameterSpec getParams() {
    }

    @Override  // org.bouncycastle.jce.interfaces.ECPublicKey
    public ECPoint getQ() {
    }

    public byte[] getSbox() {
    }

    @Override
    public java.security.spec.ECPoint getW() {
        ECPoint eCPoint0 = this.ecPublicKey.getQ();
        return new java.security.spec.ECPoint(eCPoint0.getAffineXCoord().toBigInteger(), eCPoint0.getAffineYCoord().toBigInteger());
    }

    @Override
    public int hashCode() {
    }

    private void populateFromPubKeyInfo(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }

    private void readObject(ObjectInputStream objectInputStream0) throws IOException, ClassNotFoundException {
    }

    private void reverseBytes(byte[] arr_b) {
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

