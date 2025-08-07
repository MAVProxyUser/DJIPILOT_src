package org.bouncycastle.operator;

import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public interface KeyUnwrapper {
    GenericKey generateUnwrappedKey(AlgorithmIdentifier arg1, byte[] arg2) throws OperatorException;

    AlgorithmIdentifier getAlgorithmIdentifier();
}

