package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.PBEParametersGenerator;

public class PKCS5S1ParametersGenerator extends PBEParametersGenerator {
    private Digest digest;

    public PKCS5S1ParametersGenerator(Digest digest0) {
        this.digest = digest0;
    }

    private byte[] generateDerivedKey() {
    }

    @Override  // org.bouncycastle.crypto.PBEParametersGenerator
    public CipherParameters generateDerivedMacParameters(int v) {
        return this.generateDerivedParameters(v);
    }

    @Override  // org.bouncycastle.crypto.PBEParametersGenerator
    public CipherParameters generateDerivedParameters(int v) {
    }

    @Override  // org.bouncycastle.crypto.PBEParametersGenerator
    public CipherParameters generateDerivedParameters(int v, int v1) {
    }
}

