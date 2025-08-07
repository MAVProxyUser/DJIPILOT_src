package org.bouncycastle.pqc.crypto.sphincs;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.pqc.crypto.MessageSigner;
import org.bouncycastle.util.Pack;

public class SPHINCS256Signer implements MessageSigner {
    private final HashFunctions hashFunctions;
    private byte[] keyData;

    public SPHINCS256Signer(Digest digest0, Digest digest1) {
    }

    static void compute_authpath_wots(HashFunctions hashFunctions0, byte[] arr_b, byte[] arr_b1, int v, leafaddr tree$leafaddr0, byte[] arr_b2, byte[] arr_b3, int v1) {
    }

    byte[] crypto_sign(HashFunctions hashFunctions0, byte[] arr_b, byte[] arr_b1) {
        byte[] arr_b2 = new byte[41000];
        byte[] arr_b3 = new byte[0x20];
        byte[] arr_b4 = new byte[0x40];
        long[] arr_v = new long[8];
        byte[] arr_b5 = new byte[0x440];
        for(int v = 0; v < 0x440; ++v) {
            arr_b5[v] = arr_b1[v];
        }
        System.arraycopy(arr_b5, 0x420, arr_b2, 0xA008, 0x20);
        Digest digest0 = hashFunctions0.getMessageHash();
        byte[] arr_b6 = new byte[digest0.getDigestSize()];
        digest0.update(arr_b2, 0xA008, 0x20);
        digest0.update(arr_b, 0, arr_b.length);
        digest0.doFinal(arr_b6, 0);
        this.zerobytes(arr_b2, 0xA008, 0x20);
        for(int v1 = 0; v1 != 8; ++v1) {
            arr_v[v1] = Pack.littleEndianToLong(arr_b6, v1 * 8);
        }
        long v2 = arr_v[0] & 0xFFFFFFFFFFFFFFFL;
        System.arraycopy(arr_b6, 16, arr_b3, 0, 0x20);
        System.arraycopy(arr_b3, 0, arr_b2, 0x9BE8, 0x20);
        leafaddr tree$leafaddr0 = new leafaddr();
        tree$leafaddr0.level = 11;
        tree$leafaddr0.subtree = 0L;
        tree$leafaddr0.subleaf = 0L;
        System.arraycopy(arr_b5, 0x20, arr_b2, 0x9C08, 0x400);
        byte[] arr_b7 = new byte[0x20];
        Tree.treehash(hashFunctions0, arr_b2, 0xA008, 5, arr_b5, tree$leafaddr0, arr_b2, 0x9C08);
        Digest digest1 = hashFunctions0.getMessageHash();
        digest1.update(arr_b2, 0x9BE8, 0x440);
        digest1.update(arr_b, 0, arr_b.length);
        digest1.doFinal(arr_b4, 0);
        leafaddr tree$leafaddr1 = new leafaddr();
        tree$leafaddr1.level = 12;
        tree$leafaddr1.subleaf = (long)(((int)(v2 & 0x1FL)));
        tree$leafaddr1.subtree = v2 >>> 5;
        for(int v3 = 0; v3 < 0x20; ++v3) {
            arr_b2[v3] = arr_b3[v3];
        }
        byte[] arr_b8 = new byte[0x400];
        System.arraycopy(arr_b5, 0x20, arr_b8, 0, 0x400);
        for(int v4 = 0; v4 < 8; ++v4) {
            arr_b2[0x20 + v4] = (byte)(((int)(v2 >>> v4 * 8 & 0xFFL)));
        }
        byte[] arr_b9 = new byte[0x20];
        Seed.get_seed(hashFunctions0, arr_b9, 0, arr_b5, tree$leafaddr1);
        byte[] arr_b10 = arr_b5;
        int v5 = 40 + Horst.horst_sign(hashFunctions0, arr_b2, 40, arr_b7, arr_b9, arr_b8, arr_b4);
        Wots wots0 = new Wots();
        int v6 = v5;
        int v7 = 0;
        while(v7 < 12) {
            tree$leafaddr1.level = v7;
            Seed.get_seed(hashFunctions0, arr_b9, 0, arr_b10, tree$leafaddr1);
            wots0.wots_sign(hashFunctions0, arr_b2, v6, arr_b7, arr_b9, arr_b8);
            SPHINCS256Signer.compute_authpath_wots(hashFunctions0, arr_b7, arr_b2, v6 + 0x860, tree$leafaddr1, arr_b10, arr_b8, 5);
            v6 += 0x900;
            tree$leafaddr1.subleaf = (long)(((int)(tree$leafaddr1.subtree & 0x1FL)));
            tree$leafaddr1.subtree >>>= 5;
            ++v7;
            arr_b8 = arr_b8;
            arr_b10 = arr_b10;
        }
        this.zerobytes(arr_b10, 0, 0x440);
        return arr_b2;
    }

    @Override  // org.bouncycastle.pqc.crypto.MessageSigner
    public byte[] generateSignature(byte[] arr_b) {
    }

    @Override  // org.bouncycastle.pqc.crypto.MessageSigner
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    static void validate_authpath(HashFunctions hashFunctions0, byte[] arr_b, byte[] arr_b1, int v, byte[] arr_b2, int v1, byte[] arr_b3, int v2) {
    }

    boolean verify(HashFunctions hashFunctions0, byte[] arr_b, byte[] arr_b1, byte[] arr_b2) {
    }

    @Override  // org.bouncycastle.pqc.crypto.MessageSigner
    public boolean verifySignature(byte[] arr_b, byte[] arr_b1) {
    }

    private void zerobytes(byte[] arr_b, int v, int v1) {
    }
}

