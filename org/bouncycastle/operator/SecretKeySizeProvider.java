package org.bouncycastle.operator;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public interface SecretKeySizeProvider {
    int getKeySize(ASN1ObjectIdentifier arg1);

    int getKeySize(AlgorithmIdentifier arg1);
}

