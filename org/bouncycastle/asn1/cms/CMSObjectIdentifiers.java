package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;

public interface CMSObjectIdentifiers {
    public static final ASN1ObjectIdentifier authEnvelopedData;
    public static final ASN1ObjectIdentifier authenticatedData;
    public static final ASN1ObjectIdentifier compressedData;
    public static final ASN1ObjectIdentifier data;
    public static final ASN1ObjectIdentifier digestedData;
    public static final ASN1ObjectIdentifier encryptedData;
    public static final ASN1ObjectIdentifier envelopedData;
    public static final ASN1ObjectIdentifier id_ri;
    public static final ASN1ObjectIdentifier id_ri_ocsp_response;
    public static final ASN1ObjectIdentifier id_ri_scvp;
    public static final ASN1ObjectIdentifier signedAndEnvelopedData;
    public static final ASN1ObjectIdentifier signedData;
    public static final ASN1ObjectIdentifier timestampedData;

    static {
        CMSObjectIdentifiers.data = PKCSObjectIdentifiers.data;
        CMSObjectIdentifiers.signedData = PKCSObjectIdentifiers.signedData;
        CMSObjectIdentifiers.envelopedData = PKCSObjectIdentifiers.envelopedData;
        CMSObjectIdentifiers.signedAndEnvelopedData = PKCSObjectIdentifiers.signedAndEnvelopedData;
        CMSObjectIdentifiers.digestedData = PKCSObjectIdentifiers.digestedData;
        CMSObjectIdentifiers.encryptedData = PKCSObjectIdentifiers.encryptedData;
        CMSObjectIdentifiers.authenticatedData = PKCSObjectIdentifiers.id_ct_authData;
        CMSObjectIdentifiers.compressedData = PKCSObjectIdentifiers.id_ct_compressedData;
        CMSObjectIdentifiers.authEnvelopedData = PKCSObjectIdentifiers.id_ct_authEnvelopedData;
        CMSObjectIdentifiers.timestampedData = PKCSObjectIdentifiers.id_ct_timestampedData;
        CMSObjectIdentifiers.id_ri = new ASN1ObjectIdentifier("1.3.6.1.5.5.7.16");
        CMSObjectIdentifiers.id_ri_ocsp_response = CMSObjectIdentifiers.id_ri.branch("2");
        CMSObjectIdentifiers.id_ri_scvp = CMSObjectIdentifiers.id_ri.branch("4");
    }
}

