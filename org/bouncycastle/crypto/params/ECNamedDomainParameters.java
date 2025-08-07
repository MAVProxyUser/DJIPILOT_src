package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECPoint;

public class ECNamedDomainParameters extends ECDomainParameters {
    private ASN1ObjectIdentifier name;

    public ECNamedDomainParameters(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ECCurve eCCurve0, ECPoint eCPoint0, BigInteger bigInteger0) {
    }

    public ECNamedDomainParameters(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ECCurve eCCurve0, ECPoint eCPoint0, BigInteger bigInteger0, BigInteger bigInteger1) {
    }

    public ECNamedDomainParameters(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ECCurve eCCurve0, ECPoint eCPoint0, BigInteger bigInteger0, BigInteger bigInteger1, byte[] arr_b) {
    }

    public ASN1ObjectIdentifier getName() {
    }
}

