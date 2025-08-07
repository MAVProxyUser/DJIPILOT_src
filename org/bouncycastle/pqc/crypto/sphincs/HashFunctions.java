package org.bouncycastle.pqc.crypto.sphincs;

import org.bouncycastle.crypto.Digest;

class HashFunctions {
    private final Digest dig256;
    private final Digest dig512;
    private static final byte[] hashc;
    private final Permute perm;

    static {
    }

    HashFunctions(Digest digest0) {
    }

    HashFunctions(Digest digest0, Digest digest1) {
    }

    Digest getMessageHash() {
        return this.dig512;
    }

    int hash_2n_n(byte[] arr_b, int v, byte[] arr_b1, int v1) {
        byte[] arr_b2 = new byte[0x40];
        for(int v2 = 0; v2 < 0x20; ++v2) {
            arr_b2[v2] = arr_b1[v1 + v2];
            arr_b2[v2 + 0x20] = HashFunctions.hashc[v2];
        }
        this.perm.chacha_permute(arr_b2, arr_b2);
        for(int v3 = 0; v3 < 0x20; ++v3) {
            arr_b2[v3] = (byte)(arr_b2[v3] ^ arr_b1[v1 + v3 + 0x20]);
        }
        this.perm.chacha_permute(arr_b2, arr_b2);
        for(int v4 = 0; v4 < 0x20; ++v4) {
            arr_b[v + v4] = arr_b2[v4];
        }
        return 0;
    }

    int hash_2n_n_mask(byte[] arr_b, int v, byte[] arr_b1, int v1, byte[] arr_b2, int v2) {
    }

    int hash_n_n(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    int hash_n_n_mask(byte[] arr_b, int v, byte[] arr_b1, int v1, byte[] arr_b2, int v2) {
    }

    int varlen_hash(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }
}

