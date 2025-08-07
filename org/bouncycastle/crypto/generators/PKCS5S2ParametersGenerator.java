package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.PBEParametersGenerator;
import org.bouncycastle.crypto.macs.HMac;

public class PKCS5S2ParametersGenerator extends PBEParametersGenerator {
    private Mac hMac;
    private byte[] state;

    public PKCS5S2ParametersGenerator() {
    }

    public PKCS5S2ParametersGenerator(Digest digest0) {
        this.hMac = new HMac(digest0);
        this.state = new byte[this.hMac.getMacSize()];
    }

    private void F(byte[] arr_b, int v, byte[] arr_b1, byte[] arr_b2, int v1) {
    }

    private byte[] generateDerivedKey(int v) {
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

