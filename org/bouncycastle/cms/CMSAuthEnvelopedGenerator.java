package org.bouncycastle.cms;

import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;

class CMSAuthEnvelopedGenerator {
    public static final String AES128_CCM;
    public static final String AES128_GCM;
    public static final String AES192_CCM;
    public static final String AES192_GCM;
    public static final String AES256_CCM;
    public static final String AES256_GCM;

    static {
        CMSAuthEnvelopedGenerator.AES128_CCM = NISTObjectIdentifiers.id_aes128_CCM.getId();
        CMSAuthEnvelopedGenerator.AES192_CCM = NISTObjectIdentifiers.id_aes192_CCM.getId();
        CMSAuthEnvelopedGenerator.AES256_CCM = NISTObjectIdentifiers.id_aes256_CCM.getId();
        CMSAuthEnvelopedGenerator.AES128_GCM = NISTObjectIdentifiers.id_aes128_GCM.getId();
        CMSAuthEnvelopedGenerator.AES192_GCM = NISTObjectIdentifiers.id_aes192_GCM.getId();
        CMSAuthEnvelopedGenerator.AES256_GCM = NISTObjectIdentifiers.id_aes256_GCM.getId();
    }
}

