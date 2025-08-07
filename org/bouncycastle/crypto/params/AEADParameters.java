package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.CipherParameters;

public class AEADParameters implements CipherParameters {
    private byte[] associatedText;
    private KeyParameter key;
    private int macSize;
    private byte[] nonce;

    public AEADParameters(KeyParameter keyParameter0, int v, byte[] arr_b) {
    }

    public AEADParameters(KeyParameter keyParameter0, int v, byte[] arr_b, byte[] arr_b1) {
    }

    public byte[] getAssociatedText() {
        return this.associatedText;
    }

    public KeyParameter getKey() {
    }

    public int getMacSize() {
    }

    public byte[] getNonce() {
    }
}

