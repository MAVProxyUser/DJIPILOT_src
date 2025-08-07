package org.bouncycastle.jcajce.spec;

import javax.crypto.spec.IvParameterSpec;

public class AEADParameterSpec extends IvParameterSpec {
    private final byte[] associatedData;
    private final int macSizeInBits;

    public AEADParameterSpec(byte[] arr_b, int v) {
    }

    public AEADParameterSpec(byte[] arr_b, int v, byte[] arr_b1) {
    }

    public byte[] getAssociatedData() {
    }

    public int getMacSizeInBits() {
        return this.macSizeInBits;
    }

    public byte[] getNonce() {
    }
}

