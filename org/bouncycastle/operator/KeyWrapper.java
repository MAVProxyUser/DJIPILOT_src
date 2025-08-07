package org.bouncycastle.operator;

import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public interface KeyWrapper {
    byte[] generateWrappedKey(GenericKey arg1) throws OperatorException;

    AlgorithmIdentifier getAlgorithmIdentifier();
}

