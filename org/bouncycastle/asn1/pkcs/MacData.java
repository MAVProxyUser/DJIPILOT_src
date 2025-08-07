package org.bouncycastle.asn1.pkcs;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.DigestInfo;
import org.bouncycastle.util.Arrays;

public class MacData extends ASN1Object {
    private static final BigInteger ONE;
    DigestInfo digInfo;
    BigInteger iterationCount;
    byte[] salt;

    static {
    }

    private MacData(ASN1Sequence aSN1Sequence0) {
    }

    public MacData(DigestInfo digestInfo0, byte[] arr_b, int v) {
    }

    public static MacData getInstance(Object object0) {
        if((object0 instanceof MacData)) {
            return (MacData)object0;
        }
        return object0 == null ? null : new MacData(ASN1Sequence.getInstance(object0));
    }

    public BigInteger getIterationCount() {
    }

    public DigestInfo getMac() {
        return this.digInfo;
    }

    public byte[] getSalt() {
        return Arrays.clone(this.salt);
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

