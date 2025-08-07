package org.bouncycastle.cms.bc;

import java.io.IOException;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;

public class BcRSAKeyTransRecipientInfoGenerator extends BcKeyTransRecipientInfoGenerator {
    public BcRSAKeyTransRecipientInfoGenerator(X509CertificateHolder x509CertificateHolder0) throws IOException {
    }

    public BcRSAKeyTransRecipientInfoGenerator(byte[] arr_b, AlgorithmIdentifier algorithmIdentifier0, AsymmetricKeyParameter asymmetricKeyParameter0) {
    }
}

