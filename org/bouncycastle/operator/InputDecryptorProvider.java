package org.bouncycastle.operator;

import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public interface InputDecryptorProvider {
    InputDecryptor get(AlgorithmIdentifier arg1) throws OperatorCreationException;
}

