package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.DerivationParameters;
import org.bouncycastle.util.Arrays;

public class HKDFParameters implements DerivationParameters {
    private final byte[] ikm;
    private final byte[] info;
    private final byte[] salt;
    private final boolean skipExpand;

    private HKDFParameters(byte[] arr_b, boolean z, byte[] arr_b1, byte[] arr_b2) {
    }

    public HKDFParameters(byte[] arr_b, byte[] arr_b1, byte[] arr_b2) {
    }

    public static HKDFParameters defaultParameters(byte[] arr_b) {
    }

    public byte[] getIKM() {
    }

    public byte[] getInfo() {
        return Arrays.clone(this.info);
    }

    public byte[] getSalt() {
    }

    public boolean skipExtract() {
    }

    public static HKDFParameters skipExtractParameters(byte[] arr_b, byte[] arr_b1) {
    }
}

