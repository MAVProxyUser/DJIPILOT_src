package org.bouncycastle.pqc.crypto.gmss;

import java.util.Vector;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.util.Arrays;

public class GMSSRootCalc {
    private byte[][] AuthPath;
    private int K;
    private GMSSDigestProvider digestProvider;
    private int heightOfNextSeed;
    private Vector heightOfNodes;
    private int heightOfTree;
    private int[] index;
    private int indexForNextSeed;
    private boolean isFinished;
    private boolean isInitialized;
    private int mdLength;
    private Digest messDigestTree;
    private Vector[] retain;
    private byte[] root;
    private Vector tailStack;
    private Treehash[] treehash;

    public GMSSRootCalc(int v, int v1, GMSSDigestProvider gMSSDigestProvider0) {
    }

    public GMSSRootCalc(Digest digest0, byte[][] arr2_b, int[] arr_v, Treehash[] arr_treehash, Vector[] arr_vector) {
    }

    public byte[][] getAuthPath() {
    }

    public Vector[] getRetain() {
    }

    public byte[] getRoot() {
        return Arrays.clone(this.root);
    }

    public Vector getStack() {
    }

    public byte[][] getStatByte() {
    }

    public int[] getStatInt() {
    }

    public Treehash[] getTreehash() {
    }

    public void initialize(Vector vector0) {
    }

    public void initializeTreehashSeed(byte[] arr_b, int v) {
    }

    @Override
    public String toString() {
    }

    public void update(byte[] arr_b) {
    }

    public void update(byte[] arr_b, byte[] arr_b1) {
    }

    public boolean wasFinished() {
    }

    public boolean wasInitialized() {
    }
}

