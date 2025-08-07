package org.bouncycastle.cms.jcajce;

import java.security.Provider;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.PasswordRecipientInfoGenerator;
import org.bouncycastle.operator.GenericKey;

public class JcePasswordRecipientInfoGenerator extends PasswordRecipientInfoGenerator {
    private EnvelopedDataHelper helper;

    public JcePasswordRecipientInfoGenerator(ASN1ObjectIdentifier aSN1ObjectIdentifier0, char[] arr_c) {
    }

    @Override  // org.bouncycastle.cms.PasswordRecipientInfoGenerator
    public byte[] calculateDerivedKey(int v, AlgorithmIdentifier algorithmIdentifier0, int v1) throws CMSException {
    }

    @Override  // org.bouncycastle.cms.PasswordRecipientInfoGenerator
    public byte[] generateEncryptedBytes(AlgorithmIdentifier algorithmIdentifier0, byte[] arr_b, GenericKey genericKey0) throws CMSException {
    }

    public JcePasswordRecipientInfoGenerator setProvider(String s) {
    }

    public JcePasswordRecipientInfoGenerator setProvider(Provider provider0) {
        this.helper = new EnvelopedDataHelper(new ProviderJcaJceExtHelper(provider0));
        return this;
    }
}

