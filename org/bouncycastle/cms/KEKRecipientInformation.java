package org.bouncycastle.cms;

import java.io.IOException;
import org.bouncycastle.asn1.cms.KEKRecipientInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class KEKRecipientInformation extends RecipientInformation {
    private KEKRecipientInfo info;

    KEKRecipientInformation(KEKRecipientInfo kEKRecipientInfo0, AlgorithmIdentifier algorithmIdentifier0, CMSSecureReadable cMSSecureReadable0, AuthAttributesProvider authAttributesProvider0) {
    }

    @Override  // org.bouncycastle.cms.RecipientInformation
    protected RecipientOperator getRecipientOperator(Recipient recipient0) throws CMSException, IOException {
    }
}

