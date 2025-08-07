package org.bouncycastle.operator;

import java.util.Map;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class DefaultDigestAlgorithmIdentifierFinder implements DigestAlgorithmIdentifierFinder {
    private static Map digestNameToOids;
    private static Map digestOids;

    static {
    }

    @Override  // org.bouncycastle.operator.DigestAlgorithmIdentifierFinder
    public AlgorithmIdentifier find(String s) {
    }

    @Override  // org.bouncycastle.operator.DigestAlgorithmIdentifierFinder
    public AlgorithmIdentifier find(AlgorithmIdentifier algorithmIdentifier0) {
    }
}

