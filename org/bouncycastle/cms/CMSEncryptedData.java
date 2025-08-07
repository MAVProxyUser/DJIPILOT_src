package org.bouncycastle.cms;

import org.bouncycastle.asn1.cms.ContentInfo;
import org.bouncycastle.asn1.cms.EncryptedData;
import org.bouncycastle.operator.InputDecryptorProvider;

public class CMSEncryptedData {
    private ContentInfo contentInfo;
    private EncryptedData encryptedData;

    public CMSEncryptedData(ContentInfo contentInfo0) {
    }

    public byte[] getContent(InputDecryptorProvider inputDecryptorProvider0) throws CMSException {
    }

    public CMSTypedStream getContentStream(InputDecryptorProvider inputDecryptorProvider0) throws CMSException {
    }

    public ContentInfo toASN1Structure() {
        return this.contentInfo;
    }
}

