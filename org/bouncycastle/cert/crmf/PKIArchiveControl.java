package org.bouncycastle.cert.crmf;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.crmf.EncryptedKey;
import org.bouncycastle.asn1.crmf.PKIArchiveOptions;
import org.bouncycastle.cms.CMSEnvelopedData;

public class PKIArchiveControl implements Control {
    public static final int archiveRemGenPrivKey;
    public static final int encryptedPrivKey;
    public static final int keyGenParameters;
    private final PKIArchiveOptions pkiArchiveOptions;
    private static final ASN1ObjectIdentifier type;

    static {
    }

    public PKIArchiveControl(PKIArchiveOptions pKIArchiveOptions0) {
    }

    public int getArchiveType() {
    }

    public CMSEnvelopedData getEnvelopedData() throws CRMFException {
    }

    @Override  // org.bouncycastle.cert.crmf.Control
    public ASN1ObjectIdentifier getType() {
    }

    @Override  // org.bouncycastle.cert.crmf.Control
    public ASN1Encodable getValue() {
        return this.pkiArchiveOptions;
    }

    public boolean isEnvelopedData() {
        return EncryptedKey.getInstance(this.pkiArchiveOptions.getValue()).isEncryptedValue() ^ 1;
    }
}

