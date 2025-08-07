package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;

public interface CMSAttributes {
    public static final ASN1ObjectIdentifier cmsAlgorithmProtect;
    public static final ASN1ObjectIdentifier contentHint;
    public static final ASN1ObjectIdentifier contentType;
    public static final ASN1ObjectIdentifier counterSignature;
    public static final ASN1ObjectIdentifier messageDigest;
    public static final ASN1ObjectIdentifier signingTime;

    static {
    }
}

