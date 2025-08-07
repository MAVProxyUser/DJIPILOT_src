package org.bouncycastle.cms.jcajce;

import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.cms.KEKIdentifier;
import org.bouncycastle.cms.KEKRecipientInfoGenerator;

public class JceKEKRecipientInfoGenerator extends KEKRecipientInfoGenerator {
    public JceKEKRecipientInfoGenerator(KEKIdentifier kEKIdentifier0, SecretKey secretKey0) {
    }

    public JceKEKRecipientInfoGenerator(byte[] arr_b, SecretKey secretKey0) {
        this(new KEKIdentifier(arr_b, null, null), secretKey0);
    }

    public JceKEKRecipientInfoGenerator setProvider(String s) {
    }

    public JceKEKRecipientInfoGenerator setProvider(Provider provider0) {
    }

    public JceKEKRecipientInfoGenerator setSecureRandom(SecureRandom secureRandom0) {
    }
}

