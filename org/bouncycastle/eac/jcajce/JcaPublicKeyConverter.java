package org.bouncycastle.eac.jcajce;

import java.math.BigInteger;
import java.security.Provider;
import java.security.PublicKey;
import java.security.spec.ECField;
import java.security.spec.ECParameterSpec;
import java.security.spec.EllipticCurve;
import java.security.spec.InvalidKeySpecException;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.eac.ECDSAPublicKey;
import org.bouncycastle.asn1.eac.PublicKeyDataObject;
import org.bouncycastle.eac.EACException;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECPoint;
import org.bouncycastle.math.field.FiniteField;

public class JcaPublicKeyConverter {
    private EACHelper helper;

    public JcaPublicKeyConverter() {
        this.helper = new DefaultEACHelper();
    }

    private static EllipticCurve convertCurve(ECCurve eCCurve0) {
    }

    private static ECCurve convertCurve(EllipticCurve ellipticCurve0, BigInteger bigInteger0, int v) {
    }

    private static ECField convertField(FiniteField finiteField0) {
    }

    private static ECPoint convertPoint(ECCurve eCCurve0, java.security.spec.ECPoint eCPoint0) {
    }

    private PublicKey getECPublicKeyPublicKey(ECDSAPublicKey eCDSAPublicKey0) throws EACException, InvalidKeySpecException {
    }

    public PublicKey getKey(PublicKeyDataObject publicKeyDataObject0) throws EACException, InvalidKeySpecException {
    }

    private ECParameterSpec getParams(ECDSAPublicKey eCDSAPublicKey0) {
    }

    public PublicKeyDataObject getPublicKeyDataObject(ASN1ObjectIdentifier aSN1ObjectIdentifier0, PublicKey publicKey0) {
    }

    private java.security.spec.ECPoint getPublicPoint(ECDSAPublicKey eCDSAPublicKey0) {
    }

    public JcaPublicKeyConverter setProvider(String s) {
        this.helper = new NamedEACHelper(s);
        return this;
    }

    public JcaPublicKeyConverter setProvider(Provider provider0) {
    }
}

