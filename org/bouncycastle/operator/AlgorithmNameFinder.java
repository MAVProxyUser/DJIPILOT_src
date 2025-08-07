package org.bouncycastle.operator;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public interface AlgorithmNameFinder {
    String getAlgorithmName(ASN1ObjectIdentifier arg1);

    String getAlgorithmName(AlgorithmIdentifier arg1);

    boolean hasAlgorithmName(ASN1ObjectIdentifier arg1);
}

