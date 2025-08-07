package org.bouncycastle.cms.jcajce;

import java.security.Key;
import java.security.Provider;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.KEKRecipient;

public abstract class JceKEKRecipient implements KEKRecipient {
    protected EnvelopedDataHelper contentHelper;
    protected EnvelopedDataHelper helper;
    private SecretKey recipientKey;
    protected boolean validateKeySize;

    public JceKEKRecipient(SecretKey secretKey0) {
    }

    protected Key extractSecretKey(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, byte[] arr_b) throws CMSException {
    }

    public JceKEKRecipient setContentProvider(String s) {
        this.contentHelper = new EnvelopedDataHelper(new NamedJcaJceExtHelper(s));
        return this;
    }

    public JceKEKRecipient setContentProvider(Provider provider0) {
    }

    public JceKEKRecipient setKeySizeValidation(boolean z) {
    }

    public JceKEKRecipient setProvider(String s) {
        this.helper = new EnvelopedDataHelper(new NamedJcaJceExtHelper(s));
        this.contentHelper = this.helper;
        return this;
    }

    public JceKEKRecipient setProvider(Provider provider0) {
    }
}

