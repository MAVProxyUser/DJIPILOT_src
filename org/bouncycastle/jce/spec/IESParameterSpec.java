package org.bouncycastle.jce.spec;

import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.util.Arrays;

public class IESParameterSpec implements AlgorithmParameterSpec {
    private int cipherKeySize;
    private byte[] derivation;
    private byte[] encoding;
    private int macKeySize;
    private byte[] nonce;
    private boolean usePointCompression;

    public IESParameterSpec(byte[] arr_b, byte[] arr_b1, int v) {
    }

    public IESParameterSpec(byte[] arr_b, byte[] arr_b1, int v, int v1, byte[] arr_b2) {
    }

    public IESParameterSpec(byte[] arr_b, byte[] arr_b1, int v, int v1, byte[] arr_b2, boolean z) {
    }

    public int getCipherKeySize() {
    }

    public byte[] getDerivationV() {
        return Arrays.clone(this.derivation);
    }

    public byte[] getEncodingV() {
    }

    public int getMacKeySize() {
    }

    public byte[] getNonce() {
    }

    public boolean getPointCompression() {
    }

    public void setPointCompression(boolean z) {
    }
}

