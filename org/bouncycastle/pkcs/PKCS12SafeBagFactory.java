package org.bouncycastle.pkcs;

import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.pkcs.ContentInfo;
import org.bouncycastle.operator.InputDecryptorProvider;

public class PKCS12SafeBagFactory {
    private ASN1Sequence safeBagSeq;

    public PKCS12SafeBagFactory(ContentInfo contentInfo0) {
    }

    public PKCS12SafeBagFactory(ContentInfo contentInfo0, InputDecryptorProvider inputDecryptorProvider0) throws PKCSException {
    }

    public PKCS12SafeBag[] getSafeBags() {
    }
}

