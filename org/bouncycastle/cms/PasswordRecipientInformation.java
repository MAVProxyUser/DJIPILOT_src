package org.bouncycastle.cms;

import java.io.IOException;
import java.util.Map;
import org.bouncycastle.asn1.cms.PasswordRecipientInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class PasswordRecipientInformation extends RecipientInformation {
    static Map BLOCKSIZES;
    static Map KEYSIZES;
    private PasswordRecipientInfo info;

    static {
    }

    PasswordRecipientInformation(PasswordRecipientInfo passwordRecipientInfo0, AlgorithmIdentifier algorithmIdentifier0, CMSSecureReadable cMSSecureReadable0, AuthAttributesProvider authAttributesProvider0) {
        super(passwordRecipientInfo0.getKeyEncryptionAlgorithm(), algorithmIdentifier0, cMSSecureReadable0, authAttributesProvider0);
        this.info = passwordRecipientInfo0;
        this.rid = new PasswordRecipientId();
    }

    public String getKeyDerivationAlgOID() {
    }

    public byte[] getKeyDerivationAlgParams() {
    }

    public AlgorithmIdentifier getKeyDerivationAlgorithm() {
    }

    @Override  // org.bouncycastle.cms.RecipientInformation
    protected RecipientOperator getRecipientOperator(Recipient recipient0) throws CMSException, IOException {
    }
}

