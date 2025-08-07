package org.bouncycastle.operator.bc;

import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.crypto.Signer;
import org.bouncycastle.operator.OperatorCreationException;

public class BcDSAContentSignerBuilder extends BcContentSignerBuilder {
    public BcDSAContentSignerBuilder(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1) {
        super(algorithmIdentifier0, algorithmIdentifier1);
    }

    @Override  // org.bouncycastle.operator.bc.BcContentSignerBuilder
    protected Signer createSigner(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1) throws OperatorCreationException {
    }
}

