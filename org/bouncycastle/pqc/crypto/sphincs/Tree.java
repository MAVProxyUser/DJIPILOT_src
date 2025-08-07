package org.bouncycastle.pqc.crypto.sphincs;

class Tree {
    static class leafaddr {
        int level;
        long subleaf;
        long subtree;

        public leafaddr() {
        }

        public leafaddr(leafaddr tree$leafaddr0) {
        }
    }

    static void gen_leaf_wots(HashFunctions hashFunctions0, byte[] arr_b, int v, byte[] arr_b1, int v1, byte[] arr_b2, leafaddr tree$leafaddr0) {
    }

    static void l_tree(HashFunctions hashFunctions0, byte[] arr_b, int v, byte[] arr_b1, int v1, byte[] arr_b2, int v2) {
    }

    static void treehash(HashFunctions hashFunctions0, byte[] arr_b, int v, int v1, byte[] arr_b1, leafaddr tree$leafaddr0, byte[] arr_b2, int v2) {
        leafaddr tree$leafaddr1 = new leafaddr(tree$leafaddr0);
        byte[] arr_b3 = new byte[(v1 + 1) * 0x20];
        int[] arr_v = new int[v1 + 1];
        int v3 = (int)(tree$leafaddr1.subleaf + ((long)(1 << v1)));
        int v4 = 0;
        while(tree$leafaddr1.subleaf < ((long)v3)) {
            Tree.gen_leaf_wots(hashFunctions0, arr_b3, v4 * 0x20, arr_b2, v2, arr_b1, tree$leafaddr1);
            arr_v[v4] = 0;
            int v5 = v4 + 1;
            while(v5 > 1 && arr_v[v5 - 1] == arr_v[v5 - 2]) {
                int v6 = (v5 - 2) * 0x20;
                hashFunctions0.hash_2n_n_mask(arr_b3, v6, arr_b3, v6, arr_b2, v2 + (arr_v[v5 - 1] + 7) * 2 * 0x20);
                ++arr_v[v5 - 2];
                --v5;
                v3 = v3;
                arr_v = arr_v;
            }
            ++tree$leafaddr1.subleaf;
            v4 = v5;
            v3 = v3;
            arr_v = arr_v;
        }
        for(int v7 = 0; v7 < 0x20; ++v7) {
            arr_b[v + v7] = arr_b3[v7];
        }
    }
}

