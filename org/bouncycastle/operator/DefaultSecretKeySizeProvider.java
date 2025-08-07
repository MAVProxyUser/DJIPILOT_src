package org.bouncycastle.operator;

import java.util.Map;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class DefaultSecretKeySizeProvider implements SecretKeySizeProvider {
    public static final SecretKeySizeProvider INSTANCE;
    private static final Map KEY_SIZES;

    static {
    }

    @Override  // org.bouncycastle.operator.SecretKeySizeProvider
    public int getKeySize(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    @Override  // org.bouncycastle.operator.SecretKeySizeProvider
    public int getKeySize(AlgorithmIdentifier algorithmIdentifier0) {
        int v = this.getKeySize(algorithmIdentifier0.getAlgorithm());
        return v <= 0 ? -1 : v;
    }
}

