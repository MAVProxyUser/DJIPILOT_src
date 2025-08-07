package org.bouncycastle.cms;

import java.util.Map;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class DefaultCMSSignatureAlgorithmNameGenerator implements CMSSignatureAlgorithmNameGenerator {
    private final Map digestAlgs;
    private final Map encryptionAlgs;

    private void addEntries(ASN1ObjectIdentifier aSN1ObjectIdentifier0, String s, String s1) {
    }

    private String getDigestAlgName(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    private String getEncryptionAlgName(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    @Override  // org.bouncycastle.cms.CMSSignatureAlgorithmNameGenerator
    public String getSignatureName(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1) {
    }

    protected void setSigningDigestAlgorithmMapping(ASN1ObjectIdentifier aSN1ObjectIdentifier0, String s) {
        this.digestAlgs.put(aSN1ObjectIdentifier0, s);
    }

    protected void setSigningEncryptionAlgorithmMapping(ASN1ObjectIdentifier aSN1ObjectIdentifier0, String s) {
        this.encryptionAlgs.put(aSN1ObjectIdentifier0, s);
    }
}

