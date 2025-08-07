package org.bouncycastle.pqc.crypto.gmss;

import java.util.Vector;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.pqc.crypto.gmss.util.GMSSRandom;
import org.bouncycastle.pqc.crypto.gmss.util.WinternitzOTSignature;

public class GMSSPrivateKeyParameters extends GMSSKeyParameters {
    private int[] K;
    private byte[][][] currentAuthPaths;
    private Vector[][] currentRetain;
    private byte[][] currentRootSig;
    private byte[][] currentSeeds;
    private Vector[] currentStack;
    private Treehash[][] currentTreehash;
    private GMSSDigestProvider digestProvider;
    private GMSSParameters gmssPS;
    private GMSSRandom gmssRandom;
    private int[] heightOfTrees;
    private int[] index;
    private byte[][][] keep;
    private int mdLength;
    private Digest messDigestTrees;
    private int[] minTreehash;
    private byte[][][] nextAuthPaths;
    private GMSSLeaf[] nextNextLeaf;
    private GMSSRootCalc[] nextNextRoot;
    private byte[][] nextNextSeeds;
    private Vector[][] nextRetain;
    private byte[][] nextRoot;
    private GMSSRootSig[] nextRootSig;
    private Vector[] nextStack;
    private Treehash[][] nextTreehash;
    private int numLayer;
    private int[] numLeafs;
    private int[] otsIndex;
    private GMSSLeaf[] upperLeaf;
    private GMSSLeaf[] upperTreehashLeaf;
    private boolean used;

    private GMSSPrivateKeyParameters(GMSSPrivateKeyParameters gMSSPrivateKeyParameters0) {
    }

    public GMSSPrivateKeyParameters(int[] arr_v, byte[][] arr2_b, byte[][] arr2_b1, byte[][][] arr3_b, byte[][][] arr3_b1, byte[][][] arr3_b2, Treehash[][] arr2_treehash, Treehash[][] arr2_treehash1, Vector[] arr_vector, Vector[] arr_vector1, Vector[][] arr2_vector, Vector[][] arr2_vector1, GMSSLeaf[] arr_gMSSLeaf, GMSSLeaf[] arr_gMSSLeaf1, GMSSLeaf[] arr_gMSSLeaf2, int[] arr_v1, byte[][] arr2_b2, GMSSRootCalc[] arr_gMSSRootCalc, byte[][] arr2_b3, GMSSRootSig[] arr_gMSSRootSig, GMSSParameters gMSSParameters0, GMSSDigestProvider gMSSDigestProvider0) {
    }

    public GMSSPrivateKeyParameters(byte[][] arr2_b, byte[][] arr2_b1, byte[][][] arr3_b, byte[][][] arr3_b1, Treehash[][] arr2_treehash, Treehash[][] arr2_treehash1, Vector[] arr_vector, Vector[] arr_vector1, Vector[][] arr2_vector, Vector[][] arr2_vector1, byte[][] arr2_b2, byte[][] arr2_b3, GMSSParameters gMSSParameters0, GMSSDigestProvider gMSSDigestProvider0) {
    }

    private void computeAuthPaths(int v) {
    }

    public byte[][][] getCurrentAuthPaths() {
    }

    public byte[][] getCurrentSeeds() {
    }

    public int getIndex(int v) {
    }

    public int[] getIndex() {
    }

    private int getMinTreehashIndex(int v) {
    }

    public GMSSDigestProvider getName() {
    }

    public int getNumLeafs(int v) {
        return this.numLeafs[v];
    }

    public byte[] getSubtreeRootSig(int v) {
    }

    private int heightOfPhi(int v) {
    }

    public boolean isUsed() {
    }

    public void markUsed() {
    }

    private void nextKey(int v) {
    }

    public GMSSPrivateKeyParameters nextKey() {
    }

    private void nextTree(int v) {
        if(v > 0) {
            ++this.index[v - 1];
            int v1 = v;
            int v2 = 1;
            do {
                --v1;
                if(this.index[v1] < this.numLeafs[v1]) {
                    v2 = 0;
                }
            }
            while(v2 != 0 && v1 > 0);
            if(v2 == 0) {
                this.gmssRandom.nextSeed(this.currentSeeds[v]);
                this.nextRootSig[v - 1].updateSign();
                if(v > 1) {
                    GMSSLeaf[] arr_gMSSLeaf = this.nextNextLeaf;
                    int v3 = v - 2;
                    arr_gMSSLeaf[v3] = arr_gMSSLeaf[v3].nextLeaf();
                }
                GMSSLeaf[] arr_gMSSLeaf1 = this.upperLeaf;
                arr_gMSSLeaf1[v - 1] = arr_gMSSLeaf1[v - 1].nextLeaf();
                if(this.minTreehash[v - 1] >= 0) {
                    GMSSLeaf[] arr_gMSSLeaf2 = this.upperTreehashLeaf;
                    arr_gMSSLeaf2[v - 1] = arr_gMSSLeaf2[v - 1].nextLeaf();
                    byte[] arr_b = this.upperTreehashLeaf[v - 1].getLeaf();
                    try {
                        this.currentTreehash[v - 1][this.minTreehash[v - 1]].update(this.gmssRandom, arr_b);
                        Treehash treehash0 = this.currentTreehash[v - 1][this.minTreehash[v - 1]];
                    }
                    catch(Exception exception0) {
                        System.out.println(exception0);
                    }
                }
                this.updateNextNextAuthRoot(v);
                this.currentRootSig[v - 1] = this.nextRootSig[v - 1].getSig();
                for(int v4 = 0; v4 < this.heightOfTrees[v] - this.K[v]; ++v4) {
                    Treehash[][] arr2_treehash = this.nextTreehash;
                    this.currentTreehash[v][v4] = arr2_treehash[v - 1][v4];
                    Treehash[] arr_treehash = arr2_treehash[v - 1];
                    arr_treehash[v4] = this.nextNextRoot[v - 1].getTreehash()[v4];
                }
                for(int v5 = 0; v5 < this.heightOfTrees[v]; ++v5) {
                    System.arraycopy(this.nextAuthPaths[v - 1][v5], 0, this.currentAuthPaths[v][v5], 0, this.mdLength);
                    System.arraycopy(this.nextNextRoot[v - 1].getAuthPath()[v5], 0, this.nextAuthPaths[v - 1][v5], 0, this.mdLength);
                }
                for(int v6 = 0; v6 < this.K[v] - 1; ++v6) {
                    Vector[][] arr2_vector = this.nextRetain;
                    this.currentRetain[v][v6] = arr2_vector[v - 1][v6];
                    Vector[] arr_vector = arr2_vector[v - 1];
                    arr_vector[v6] = this.nextNextRoot[v - 1].getRetain()[v6];
                }
                Vector[] arr_vector1 = this.nextStack;
                this.currentStack[v] = arr_vector1[v - 1];
                arr_vector1[v - 1] = this.nextNextRoot[v - 1].getStack();
                byte[][] arr2_b = this.nextRoot;
                arr2_b[v - 1] = this.nextNextRoot[v - 1].getRoot();
                int v7 = this.mdLength;
                new byte[v7];
                byte[] arr_b1 = new byte[v7];
                System.arraycopy(this.currentSeeds[v - 1], 0, arr_b1, 0, v7);
                this.gmssRandom.nextSeed(arr_b1);
                this.gmssRandom.nextSeed(arr_b1);
                byte[] arr_b2 = this.gmssRandom.nextSeed(arr_b1);
                this.nextRootSig[v - 1].initSign(arr_b2, this.nextRoot[v - 1]);
                this.nextKey(v - 1);
            }
        }
    }

    private void updateKey(int v) {
    }

    private void updateNextNextAuthRoot(int v) {
        new byte[this.mdLength];
        byte[] arr_b = this.gmssRandom.nextSeed(this.nextNextSeeds[v - 1]);
        if(v == this.numLayer - 1) {
            WinternitzOTSignature winternitzOTSignature0 = new WinternitzOTSignature(arr_b, this.digestProvider.get(), this.otsIndex[v]);
            this.nextNextRoot[v - 1].update(this.nextNextSeeds[v - 1], winternitzOTSignature0.getPublicKey());
            return;
        }
        this.nextNextRoot[v - 1].update(this.nextNextSeeds[v - 1], this.nextNextLeaf[v - 1].getLeaf());
        this.nextNextLeaf[v - 1].initLeafCalc(this.nextNextSeeds[v - 1]);
    }
}

