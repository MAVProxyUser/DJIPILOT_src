package org.bouncycastle.asn1.pkcs;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class PBKDF2Params extends ASN1Object {
    private static final AlgorithmIdentifier algid_hmacWithSHA1;
    private final ASN1Integer iterationCount;
    private final ASN1Integer keyLength;
    private final ASN1OctetString octStr;
    private final AlgorithmIdentifier prf;

    static {
    }

    private PBKDF2Params(ASN1Sequence aSN1Sequence0) {
        Object object1;
        Enumeration enumeration0 = aSN1Sequence0.getObjects();
        this.octStr = (ASN1OctetString)enumeration0.nextElement();
        this.iterationCount = (ASN1Integer)enumeration0.nextElement();
        if(enumeration0.hasMoreElements()) {
            Object object0 = enumeration0.nextElement();
            if((object0 instanceof ASN1Integer)) {
                this.keyLength = ASN1Integer.getInstance(object0);
                object1 = enumeration0.hasMoreElements() ? enumeration0.nextElement() : null;
            }
            else {
                this.keyLength = null;
                object1 = object0;
            }
            if(object1 != null) {
                this.prf = AlgorithmIdentifier.getInstance(object1);
                return;
            }
        }
        else {
            this.keyLength = null;
        }
        this.prf = null;
    }

    public PBKDF2Params(byte[] arr_b, int v) {
    }

    public PBKDF2Params(byte[] arr_b, int v, int v1) {
    }

    public PBKDF2Params(byte[] arr_b, int v, int v1, AlgorithmIdentifier algorithmIdentifier0) {
    }

    public PBKDF2Params(byte[] arr_b, int v, AlgorithmIdentifier algorithmIdentifier0) {
    }

    public static PBKDF2Params getInstance(Object object0) {
        if((object0 instanceof PBKDF2Params)) {
            return (PBKDF2Params)object0;
        }
        return object0 == null ? null : new PBKDF2Params(ASN1Sequence.getInstance(object0));
    }

    public BigInteger getIterationCount() {
    }

    public BigInteger getKeyLength() {
    }

    public AlgorithmIdentifier getPrf() {
        return this.prf == null ? PBKDF2Params.algid_hmacWithSHA1 : this.prf;
    }

    public byte[] getSalt() {
    }

    public boolean isDefaultPrf() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

