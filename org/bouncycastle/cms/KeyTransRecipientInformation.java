package org.bouncycastle.cms;

import org.bouncycastle.asn1.cms.KeyTransRecipientInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class KeyTransRecipientInformation extends RecipientInformation {
    private KeyTransRecipientInfo info;

    KeyTransRecipientInformation(KeyTransRecipientInfo keyTransRecipientInfo0, AlgorithmIdentifier algorithmIdentifier0, CMSSecureReadable cMSSecureReadable0, AuthAttributesProvider authAttributesProvider0) {
    }

    @Override  // org.bouncycastle.cms.RecipientInformation
    protected RecipientOperator getRecipientOperator(Recipient recipient0) throws CMSException {
    }
}

