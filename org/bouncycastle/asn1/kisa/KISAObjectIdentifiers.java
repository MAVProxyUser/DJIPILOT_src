package org.bouncycastle.asn1.kisa;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;

public interface KISAObjectIdentifiers {
    public static final ASN1ObjectIdentifier id_mod_cms_seed;
    public static final ASN1ObjectIdentifier id_npki_app_cmsSeed_wrap;
    public static final ASN1ObjectIdentifier id_seedCBC;
    public static final ASN1ObjectIdentifier id_seedMAC;
    public static final ASN1ObjectIdentifier pbeWithSHA1AndSEED_CBC;

    static {
    }
}

