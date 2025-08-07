package org.bouncycastle.cms.bc;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.operator.GenericKey;

class CMSUtils {
    static CipherParameters getBcKey(GenericKey genericKey0) {
        if((genericKey0.getRepresentation() instanceof CipherParameters)) {
            return (CipherParameters)genericKey0.getRepresentation();
        }
        if((genericKey0.getRepresentation() instanceof byte[])) {
            return new KeyParameter(((byte[])genericKey0.getRepresentation()));
        }
        throw new IllegalArgumentException("unknown generic key type");
    }
}

