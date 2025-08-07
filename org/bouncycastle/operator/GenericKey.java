package org.bouncycastle.operator;

import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class GenericKey {
    private AlgorithmIdentifier algorithmIdentifier;
    private Object representation;

    public GenericKey(Object object0) {
        this.algorithmIdentifier = null;
        this.representation = object0;
    }

    protected GenericKey(AlgorithmIdentifier algorithmIdentifier0, Object object0) {
    }

    public GenericKey(AlgorithmIdentifier algorithmIdentifier0, byte[] arr_b) {
    }

    public AlgorithmIdentifier getAlgorithmIdentifier() {
    }

    public Object getRepresentation() {
    }
}

