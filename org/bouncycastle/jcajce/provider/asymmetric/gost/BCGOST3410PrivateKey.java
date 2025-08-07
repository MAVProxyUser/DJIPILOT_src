package org.bouncycastle.jcajce.provider.asymmetric.gost;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.crypto.params.GOST3410PrivateKeyParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import org.bouncycastle.jce.interfaces.GOST3410Params;
import org.bouncycastle.jce.interfaces.GOST3410PrivateKey;
import org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;
import org.bouncycastle.jce.spec.GOST3410ParameterSpec;
import org.bouncycastle.jce.spec.GOST3410PrivateKeySpec;
import org.bouncycastle.jce.spec.GOST3410PublicKeyParameterSetSpec;

public class BCGOST3410PrivateKey implements GOST3410PrivateKey, PKCS12BagAttributeCarrier {
    private transient PKCS12BagAttributeCarrier attrCarrier;
    private transient GOST3410Params gost3410Spec;
    static final long serialVersionUID;
    private BigInteger x;

    protected BCGOST3410PrivateKey() {
    }

    BCGOST3410PrivateKey(PrivateKeyInfo privateKeyInfo0) throws IOException {
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        GOST3410PublicKeyAlgParameters gOST3410PublicKeyAlgParameters0 = new GOST3410PublicKeyAlgParameters(((ASN1Sequence)privateKeyInfo0.getAlgorithmId().getParameters()));
        byte[] arr_b = ASN1OctetString.getInstance(privateKeyInfo0.parsePrivateKey()).getOctets();
        byte[] arr_b1 = new byte[arr_b.length];
        for(int v = 0; v != arr_b.length; ++v) {
            arr_b1[v] = arr_b[arr_b.length - 1 - v];
        }
        this.x = new BigInteger(1, arr_b1);
        this.gost3410Spec = GOST3410ParameterSpec.fromPublicKeyAlg(gOST3410PublicKeyAlgParameters0);
    }

    BCGOST3410PrivateKey(GOST3410PrivateKeyParameters gOST3410PrivateKeyParameters0, GOST3410ParameterSpec gOST3410ParameterSpec0) {
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.x = gOST3410PrivateKeyParameters0.getX();
        this.gost3410Spec = gOST3410ParameterSpec0;
        if(gOST3410ParameterSpec0 != null) {
            return;
        }
        throw new IllegalArgumentException("spec is null");
    }

    BCGOST3410PrivateKey(GOST3410PrivateKey gOST3410PrivateKey0) {
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.x = gOST3410PrivateKey0.getX();
        this.gost3410Spec = gOST3410PrivateKey0.getParameters();
    }

    BCGOST3410PrivateKey(GOST3410PrivateKeySpec gOST3410PrivateKeySpec0) {
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.x = gOST3410PrivateKeySpec0.getX();
        this.gost3410Spec = new GOST3410ParameterSpec(new GOST3410PublicKeyParameterSetSpec(gOST3410PrivateKeySpec0.getP(), gOST3410PrivateKeySpec0.getQ(), gOST3410PrivateKeySpec0.getA()));
    }

    private boolean compareObj(Object object0, Object object1) {
        if(object0 == object1) {
            return true;
        }
        return object0 == null ? false : object0.equals(object1);
    }

    @Override
    public boolean equals(Object object0) {
        return !(object0 instanceof GOST3410PrivateKey) ? false : (this.getX().equals(((GOST3410PrivateKey)object0).getX())) && (this.getParameters().getPublicKeyParameters().equals(((GOST3410PrivateKey)object0).getParameters().getPublicKeyParameters())) && (this.getParameters().getDigestParamSetOID().equals(((GOST3410PrivateKey)object0).getParameters().getDigestParamSetOID())) && (this.compareObj(this.getParameters().getEncryptionParamSetOID(), ((GOST3410PrivateKey)object0).getParameters().getEncryptionParamSetOID()));
    }

    @Override
    public String getAlgorithm() {
    }

    @Override  // org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier
    public ASN1Encodable getBagAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
        return this.attrCarrier.getBagAttribute(aSN1ObjectIdentifier0);
    }

    @Override  // org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier
    public Enumeration getBagAttributeKeys() {
    }

    @Override
    public byte[] getEncoded() {
    }

    @Override
    public String getFormat() {
    }

    @Override  // org.bouncycastle.jce.interfaces.GOST3410Key
    public GOST3410Params getParameters() {
    }

    @Override  // org.bouncycastle.jce.interfaces.GOST3410PrivateKey
    public BigInteger getX() {
    }

    @Override
    public int hashCode() {
    }

    private void readObject(ObjectInputStream objectInputStream0) throws IOException, ClassNotFoundException {
    }

    @Override  // org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier
    public void setBagAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) {
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) throws IOException {
    }
}

