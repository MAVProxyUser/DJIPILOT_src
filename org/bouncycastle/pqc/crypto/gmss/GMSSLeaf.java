package org.bouncycastle.pqc.crypto.gmss;

import org.bouncycastle.crypto.Digest;
import org.bouncycastle.pqc.crypto.gmss.util.GMSSRandom;
import org.bouncycastle.util.Arrays;

public class GMSSLeaf {
    private byte[] concHashs;
    private GMSSRandom gmssRandom;
    private int i;
    private int j;
    private int keysize;
    private byte[] leaf;
    private int mdsize;
    private Digest messDigestOTS;
    byte[] privateKeyOTS;
    private byte[] seed;
    private int steps;
    private int two_power_w;
    private int w;

    GMSSLeaf(Digest digest0, int v, int v1) {
        this.w = v;
        this.messDigestOTS = digest0;
        this.gmssRandom = new GMSSRandom(this.messDigestOTS);
        this.mdsize = this.messDigestOTS.getDigestSize();
        double f = (double)v;
        int v2 = (int)Math.ceil(((double)(this.mdsize << 3)) / f);
        this.keysize = v2 + ((int)Math.ceil(((double)this.getLog((v2 << v) + 1)) / f));
        int v3 = 1 << v;
        this.two_power_w = v3;
        this.steps = (int)Math.ceil(((double)((v3 - 1) * this.keysize + 1 + this.keysize)) / ((double)v1));
        int v4 = this.mdsize;
        this.seed = new byte[v4];
        this.leaf = new byte[v4];
        this.privateKeyOTS = new byte[v4];
        this.concHashs = new byte[v4 * this.keysize];
    }

    public GMSSLeaf(Digest digest0, int v, int v1, byte[] arr_b) {
        this.w = v;
        this.messDigestOTS = digest0;
        this.gmssRandom = new GMSSRandom(this.messDigestOTS);
        this.mdsize = this.messDigestOTS.getDigestSize();
        double f = (double)v;
        int v2 = (int)Math.ceil(((double)(this.mdsize << 3)) / f);
        this.keysize = v2 + ((int)Math.ceil(((double)this.getLog((v2 << v) + 1)) / f));
        int v3 = 1 << v;
        this.two_power_w = v3;
        this.steps = (int)Math.ceil(((double)((v3 - 1) * this.keysize + 1 + this.keysize)) / ((double)v1));
        int v4 = this.mdsize;
        this.seed = new byte[v4];
        this.leaf = new byte[v4];
        this.privateKeyOTS = new byte[v4];
        this.concHashs = new byte[v4 * this.keysize];
        this.initLeafCalc(arr_b);
    }

    public GMSSLeaf(Digest digest0, byte[][] arr2_b, int[] arr_v) {
    }

    private GMSSLeaf(GMSSLeaf gMSSLeaf0) {
    }

    public byte[] getLeaf() {
        return Arrays.clone(this.leaf);
    }

    private int getLog(int v) {
    }

    public byte[][] getStatByte() {
    }

    public int[] getStatInt() {
    }

    void initLeafCalc(byte[] arr_b) {
    }

    GMSSLeaf nextLeaf() {
    }

    @Override
    public String toString() {
    }

    private void updateLeafCalc() {
    }
}

