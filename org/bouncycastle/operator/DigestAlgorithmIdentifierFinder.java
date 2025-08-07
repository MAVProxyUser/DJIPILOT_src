package org.bouncycastle.operator;

import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public interface DigestAlgorithmIdentifierFinder {
    AlgorithmIdentifier find(String arg1);

    AlgorithmIdentifier find(AlgorithmIdentifier arg1);
}

