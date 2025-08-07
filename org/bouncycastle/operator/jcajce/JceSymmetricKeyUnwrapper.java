package org.bouncycastle.operator.jcajce;

import java.security.Provider;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.OperatorException;
import org.bouncycastle.operator.SymmetricKeyUnwrapper;

public class JceSymmetricKeyUnwrapper extends SymmetricKeyUnwrapper {
    private OperatorHelper helper;
    private SecretKey secretKey;

    public JceSymmetricKeyUnwrapper(AlgorithmIdentifier algorithmIdentifier0, SecretKey secretKey0) {
    }

    @Override  // org.bouncycastle.operator.KeyUnwrapper
    public GenericKey generateUnwrappedKey(AlgorithmIdentifier algorithmIdentifier0, byte[] arr_b) throws OperatorException {
    }

    public JceSymmetricKeyUnwrapper setProvider(String s) {
    }

    public JceSymmetricKeyUnwrapper setProvider(Provider provider0) {
    }
}

