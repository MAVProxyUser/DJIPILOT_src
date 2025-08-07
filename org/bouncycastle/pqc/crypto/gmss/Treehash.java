package org.bouncycastle.pqc.crypto.gmss;

import java.util.Vector;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.pqc.crypto.gmss.util.GMSSRandom;
import org.bouncycastle.util.Integers;

public class Treehash {
    private byte[] firstNode;
    private int firstNodeHeight;
    private Vector heightOfNodes;
    private boolean isFinished;
    private boolean isInitialized;
    private int maxHeight;
    private Digest messDigestTree;
    private byte[] seedActive;
    private boolean seedInitialized;
    private byte[] seedNext;
    private int tailLength;
    private Vector tailStack;

    public Treehash(Vector vector0, int v, Digest digest0) {
        this.tailStack = vector0;
        this.maxHeight = v;
        this.firstNode = null;
        this.isInitialized = false;
        this.isFinished = false;
        this.seedInitialized = false;
        this.messDigestTree = digest0;
        this.seedNext = new byte[this.messDigestTree.getDigestSize()];
        this.seedActive = new byte[this.messDigestTree.getDigestSize()];
    }

    public Treehash(Digest digest0, byte[][] arr2_b, int[] arr_v) {
        this.messDigestTree = digest0;
        this.maxHeight = arr_v[0];
        this.tailLength = arr_v[1];
        this.firstNodeHeight = arr_v[2];
        this.isFinished = arr_v[3] == 1;
        this.isInitialized = arr_v[4] == 1;
        this.seedInitialized = arr_v[5] == 1;
        this.heightOfNodes = new Vector();
        for(int v1 = 0; v1 < this.tailLength; ++v1) {
            this.heightOfNodes.addElement(Integers.valueOf(arr_v[v1 + 6]));
        }
        this.firstNode = arr2_b[0];
        this.seedActive = arr2_b[1];
        this.seedNext = arr2_b[2];
        this.tailStack = new Vector();
        for(int v = 0; v < this.tailLength; ++v) {
            this.tailStack.addElement(arr2_b[v + 3]);
        }
    }

    public void destroy() {
    }

    public byte[] getFirstNode() {
        return this.firstNode;
    }

    public int getFirstNodeHeight() {
    }

    public int getLowestNodeHeight() {
    }

    public byte[] getSeedActive() {
        return this.seedActive;
    }

    public byte[][] getStatByte() {
    }

    public int[] getStatInt() {
    }

    public Vector getTailStack() {
    }

    public void initialize() {
    }

    public void initializeSeed(byte[] arr_b) {
    }

    public void setFirstNode(byte[] arr_b) {
    }

    @Override
    public String toString() {
    }

    public void update(GMSSRandom gMSSRandom0, byte[] arr_b) {
    }

    public void updateNextSeed(GMSSRandom gMSSRandom0) {
    }

    public boolean wasFinished() {
    }

    public boolean wasInitialized() {
    }
}

