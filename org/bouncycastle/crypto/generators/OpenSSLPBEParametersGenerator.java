package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.PBEParametersGenerator;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

public class OpenSSLPBEParametersGenerator extends PBEParametersGenerator {
    private Digest digest;

    private byte[] generateDerivedKey(int v) {
    }

    @Override  // org.bouncycastle.crypto.PBEParametersGenerator
    public CipherParameters generateDerivedMacParameters(int v) {
    }

    @Override  // org.bouncycastle.crypto.PBEParametersGenerator
    public CipherParameters generateDerivedParameters(int v) {
    }

    @Override  // org.bouncycastle.crypto.PBEParametersGenerator
    public CipherParameters generateDerivedParameters(int v, int v1) {
        int v2 = v / 8;
        int v3 = v1 / 8;
        byte[] arr_b = this.generateDerivedKey(v2 + v3);
        return new ParametersWithIV(new KeyParameter(arr_b, 0, v2), arr_b, v2, v3);
    }

    public void init(byte[] arr_b, byte[] arr_b1) {
    }
}

