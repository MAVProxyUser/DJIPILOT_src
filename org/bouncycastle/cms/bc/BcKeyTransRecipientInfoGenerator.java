package org.bouncycastle.cms.bc;

import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.cms.KeyTransRecipientInfoGenerator;
import org.bouncycastle.operator.bc.BcAsymmetricKeyWrapper;

public abstract class BcKeyTransRecipientInfoGenerator extends KeyTransRecipientInfoGenerator {
    public BcKeyTransRecipientInfoGenerator(X509CertificateHolder x509CertificateHolder0, BcAsymmetricKeyWrapper bcAsymmetricKeyWrapper0) {
    }

    public BcKeyTransRecipientInfoGenerator(byte[] arr_b, BcAsymmetricKeyWrapper bcAsymmetricKeyWrapper0) {
        super(arr_b, bcAsymmetricKeyWrapper0);
    }
}

