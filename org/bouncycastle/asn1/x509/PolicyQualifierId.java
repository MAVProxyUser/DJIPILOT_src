package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;

public class PolicyQualifierId extends ASN1ObjectIdentifier {
    private static final String id_qt;
    public static final PolicyQualifierId id_qt_cps;
    public static final PolicyQualifierId id_qt_unotice;

    static {
        PolicyQualifierId.id_qt_cps = new PolicyQualifierId("1.3.6.1.5.5.7.2.1");
        PolicyQualifierId.id_qt_unotice = new PolicyQualifierId("1.3.6.1.5.5.7.2.2");
    }

    private PolicyQualifierId(String s) {
        super(s);
    }
}

