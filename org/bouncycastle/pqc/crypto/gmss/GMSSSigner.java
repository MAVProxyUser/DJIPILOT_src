package org.bouncycastle.pqc.crypto.gmss;

import java.security.SecureRandom;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.pqc.crypto.MessageSigner;
import org.bouncycastle.pqc.crypto.gmss.util.GMSSRandom;
import org.bouncycastle.pqc.crypto.gmss.util.GMSSUtil;
import org.bouncycastle.pqc.crypto.gmss.util.WinternitzOTSignature;

public class GMSSSigner implements MessageSigner {
    private byte[][][] currentAuthPaths;
    private GMSSDigestProvider digestProvider;
    private GMSSParameters gmssPS;
    private GMSSRandom gmssRandom;
    private GMSSUtil gmssUtil;
    private int[] index;
    GMSSKeyParameters key;
    private int mdLength;
    private Digest messDigestOTS;
    private Digest messDigestTrees;
    private int numLayer;
    private WinternitzOTSignature ots;
    private byte[] pubKeyBytes;
    private SecureRandom random;
    private byte[][] subtreeRootSig;

    public GMSSSigner(GMSSDigestProvider gMSSDigestProvider0) {
    }

    @Override  // org.bouncycastle.pqc.crypto.MessageSigner
    public byte[] generateSignature(byte[] arr_b) {
        new byte[this.mdLength];
        byte[] arr_b1 = this.ots.getSignature(arr_b);
        byte[] arr_b2 = this.gmssUtil.concatenateArray(this.currentAuthPaths[this.numLayer - 1]);
        byte[] arr_b3 = this.gmssUtil.intToBytesLittleEndian(this.index[this.numLayer - 1]);
        byte[] arr_b4 = new byte[arr_b3.length + arr_b1.length + arr_b2.length];
        System.arraycopy(arr_b3, 0, arr_b4, 0, arr_b3.length);
        System.arraycopy(arr_b1, 0, arr_b4, arr_b3.length, arr_b1.length);
        System.arraycopy(arr_b2, 0, arr_b4, arr_b3.length + arr_b1.length, arr_b2.length);
        byte[] arr_b5 = new byte[0];
        for(int v = this.numLayer - 2; v >= 0; --v) {
            byte[] arr_b6 = this.gmssUtil.concatenateArray(this.currentAuthPaths[v]);
            byte[] arr_b7 = this.gmssUtil.intToBytesLittleEndian(this.index[v]);
            byte[] arr_b8 = new byte[arr_b5.length];
            System.arraycopy(arr_b5, 0, arr_b8, 0, arr_b5.length);
            arr_b5 = new byte[arr_b8.length + arr_b7.length + this.subtreeRootSig[v].length + arr_b6.length];
            System.arraycopy(arr_b8, 0, arr_b5, 0, arr_b8.length);
            System.arraycopy(arr_b7, 0, arr_b5, arr_b8.length, arr_b7.length);
            System.arraycopy(this.subtreeRootSig[v], 0, arr_b5, arr_b8.length + arr_b7.length, this.subtreeRootSig[v].length);
            System.arraycopy(arr_b6, 0, arr_b5, arr_b8.length + arr_b7.length + this.subtreeRootSig[v].length, arr_b6.length);
        }
        byte[] arr_b9 = new byte[arr_b4.length + arr_b5.length];
        System.arraycopy(arr_b4, 0, arr_b9, 0, arr_b4.length);
        System.arraycopy(arr_b5, 0, arr_b9, arr_b4.length, arr_b5.length);
        return arr_b9;
    }

    @Override  // org.bouncycastle.pqc.crypto.MessageSigner
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    private void initSign() {
    }

    private void initVerify() {
    }

    @Override  // org.bouncycastle.pqc.crypto.MessageSigner
    public boolean verifySignature(byte[] arr_b, byte[] arr_b1) {
    }
}

