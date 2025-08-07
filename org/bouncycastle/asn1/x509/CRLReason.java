package org.bouncycastle.asn1.x509;

import java.math.BigInteger;
import java.util.Hashtable;
import org.bouncycastle.asn1.ASN1Enumerated;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;

public class CRLReason extends ASN1Object {
    public static final int AA_COMPROMISE;
    public static final int AFFILIATION_CHANGED;
    public static final int CA_COMPROMISE;
    public static final int CERTIFICATE_HOLD;
    public static final int CESSATION_OF_OPERATION;
    public static final int KEY_COMPROMISE;
    public static final int PRIVILEGE_WITHDRAWN;
    public static final int REMOVE_FROM_CRL;
    public static final int SUPERSEDED;
    public static final int UNSPECIFIED;
    public static final int aACompromise;
    public static final int affiliationChanged;
    public static final int cACompromise;
    public static final int certificateHold;
    public static final int cessationOfOperation;
    public static final int keyCompromise;
    public static final int privilegeWithdrawn;
    private static final String[] reasonString;
    public static final int removeFromCRL;
    public static final int superseded;
    private static final Hashtable table;
    public static final int unspecified;
    private ASN1Enumerated value;

    static {
        CRLReason.reasonString = new String[]{"unspecified", "keyCompromise", "cACompromise", "affiliationChanged", "superseded", "cessationOfOperation", "certificateHold", "unknown", "removeFromCRL", "privilegeWithdrawn", "aACompromise"};
        CRLReason.table = new Hashtable();
    }

    private CRLReason(int v) {
    }

    public static CRLReason getInstance(Object object0) {
    }

    public BigInteger getValue() {
    }

    public static CRLReason lookup(int v) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        return this.value;
    }

    @Override
    public String toString() {
    }
}

