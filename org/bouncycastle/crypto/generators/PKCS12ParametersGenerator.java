package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.PBEParametersGenerator;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

public class PKCS12ParametersGenerator extends PBEParametersGenerator {
    public static final int IV_MATERIAL;
    public static final int KEY_MATERIAL;
    public static final int MAC_MATERIAL;
    private Digest digest;
    private int u;
    private int v;

    public PKCS12ParametersGenerator(Digest digest0) {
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
    }

    @Override  // org.bouncycastle.crypto.PBEParametersGenerator
    public CipherParameters generateDerivedParameters(int v, int v1) {
        int v2 = v / 8;
        int v3 = v1 / 8;
        byte[] arr_b = this.generateDerivedKey(1, v2);
        byte[] arr_b1 = this.generateDerivedKey(2, v3);
        return new ParametersWithIV(new KeyParameter(arr_b, 0, v2), arr_b1, 0, v3);
    }
}

