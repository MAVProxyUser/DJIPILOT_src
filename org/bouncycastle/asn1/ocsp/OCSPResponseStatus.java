package org.bouncycastle.asn1.ocsp;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Enumerated;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;

public class OCSPResponseStatus extends ASN1Object {
    public static final int INTERNAL_ERROR;
    public static final int MALFORMED_REQUEST;
    public static final int SIG_REQUIRED;
    public static final int SUCCESSFUL;
    public static final int TRY_LATER;
    public static final int UNAUTHORIZED;
    private ASN1Enumerated value;

    public OCSPResponseStatus(int v) {
    }

    private OCSPResponseStatus(ASN1Enumerated aSN1Enumerated0) {
        this.value = aSN1Enumerated0;
    }

    public static OCSPResponseStatus getInstance(Object object0) {
    }

    public BigInteger getValue() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

