package org.bouncycastle.operator.bc;

import java.security.SecureRandom;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.crypto.Wrapper;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.OperatorException;
import org.bouncycastle.operator.SymmetricKeyUnwrapper;

public class BcSymmetricKeyUnwrapper extends SymmetricKeyUnwrapper {
    private SecureRandom random;
    private Wrapper wrapper;
    private KeyParameter wrappingKey;

    public BcSymmetricKeyUnwrapper(AlgorithmIdentifier algorithmIdentifier0, Wrapper wrapper0, KeyParameter keyParameter0) {
        super(algorithmIdentifier0);
        this.wrapper = wrapper0;
        this.wrappingKey = keyParameter0;
    }

    @Override  // org.bouncycastle.operator.KeyUnwrapper
    public GenericKey generateUnwrappedKey(AlgorithmIdentifier algorithmIdentifier0, byte[] arr_b) throws OperatorException {
    }

    public BcSymmetricKeyUnwrapper setSecureRandom(SecureRandom secureRandom0) {
    }
}

