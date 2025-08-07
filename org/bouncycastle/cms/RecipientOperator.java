package org.bouncycastle.cms;

import java.io.InputStream;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.operator.InputDecryptor;
import org.bouncycastle.operator.MacCalculator;

public class RecipientOperator {
    private final AlgorithmIdentifier algorithmIdentifier;
    private final Object operator;

    public RecipientOperator(InputDecryptor inputDecryptor0) {
    }

    public RecipientOperator(MacCalculator macCalculator0) {
    }

    public InputStream getInputStream(InputStream inputStream0) {
    }

    public byte[] getMac() {
        return ((MacCalculator)this.operator).getMac();
    }

    public boolean isMacBased() {
    }
}

