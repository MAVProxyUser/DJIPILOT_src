package org.bouncycastle.jce.provider;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.PBEParametersGenerator;
import org.bouncycastle.crypto.params.KeyParameter;

class OldPKCS12ParametersGenerator extends PBEParametersGenerator {
    public static final int IV_MATERIAL;
    public static final int KEY_MATERIAL;
    public static final int MAC_MATERIAL;
    private Digest digest;
    private int u;
    private int v;

    public OldPKCS12ParametersGenerator(Digest digest0) {
    }

    private void adjust(byte[] arr_b, int v, byte[] arr_b1) {
    }

    private byte[] generateDerivedKey(int v, int v1) {
    }

    @Override  // org.bouncycastle.crypto.PBEParametersGenerator
    public CipherParameters generateDerivedMacParameters(int v) {
    }

    @Override  // org.bouncycastle.crypto.PBEParametersGenerator
    public CipherParameters generateDerivedParameters(int v) {
        int v1 = v / 8;
        return new KeyParameter(this.generateDerivedKey(1, v1), 0, v1);
    }

    @Override  // org.bouncycastle.crypto.PBEParametersGenerator
    public CipherParameters generateDerivedParameters(int v, int v1) {
    }
}

