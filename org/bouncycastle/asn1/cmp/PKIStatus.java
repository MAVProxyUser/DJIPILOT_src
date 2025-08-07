package org.bouncycastle.asn1.cmp;

import java.math.BigInteger;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;

public class PKIStatus extends ASN1Object {
    public static final int GRANTED;
    public static final int GRANTED_WITH_MODS;
    public static final int KEY_UPDATE_WARNING;
    public static final int REJECTION;
    public static final int REVOCATION_NOTIFICATION;
    public static final int REVOCATION_WARNING;
    public static final int WAITING;
    public static final PKIStatus granted;
    public static final PKIStatus grantedWithMods;
    public static final PKIStatus keyUpdateWaiting;
    public static final PKIStatus rejection;
    public static final PKIStatus revocationNotification;
    public static final PKIStatus revocationWarning;
    private ASN1Integer value;
    public static final PKIStatus waiting;

    static {
    }

    private PKIStatus(int v) {
    }

    private PKIStatus(ASN1Integer aSN1Integer0) {
    }

    public static PKIStatus getInstance(Object object0) {
        if((object0 instanceof PKIStatus)) {
            return (PKIStatus)object0;
        }
        return object0 == null ? null : new PKIStatus(ASN1Integer.getInstance(object0));
    }

    public BigInteger getValue() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

