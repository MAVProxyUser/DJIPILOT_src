package org.bouncycastle.pqc.crypto.gmss;

import java.util.Vector;

class GMSSUtils {
    static Vector[] clone(Vector[] arr_vector) {
    }

    static GMSSLeaf[] clone(GMSSLeaf[] arr_gMSSLeaf) {
    }

    static GMSSRootCalc[] clone(GMSSRootCalc[] arr_gMSSRootCalc) {
    }

    static GMSSRootSig[] clone(GMSSRootSig[] arr_gMSSRootSig) {
    }

    static Treehash[] clone(Treehash[] arr_treehash) {
        if(arr_treehash == null) {
            return null;
        }
        Treehash[] arr_treehash1 = new Treehash[arr_treehash.length];
        System.arraycopy(arr_treehash, 0, arr_treehash1, 0, arr_treehash.length);
        return arr_treehash1;
    }

    static byte[][] clone(byte[][] arr2_b) {
    }

    static Vector[][] clone(Vector[][] arr2_vector) {
    }

    static Treehash[][] clone(Treehash[][] arr2_treehash) {
    }

    static byte[][][] clone(byte[][][] arr3_b) {
        if(arr3_b == null) {
            return (byte[][][])0;
        }
        byte[][][] arr3_b1 = new byte[arr3_b.length][][];
        for(int v = 0; v != arr3_b.length; ++v) {
            arr3_b1[v] = GMSSUtils.clone(arr3_b[v]);
        }
        return arr3_b1;
    }
}

