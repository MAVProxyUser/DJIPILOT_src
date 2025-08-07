package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.StreamCipher;

public class HC128Engine implements StreamCipher {
    private byte[] buf;
    private int cnt;
    private int idx;
    private boolean initialised;
    private byte[] iv;
    private byte[] key;
    private int[] p;
    private int[] q;

    private static int dim(int v, int v1) {
    }

    private static int f1(int v) {
    }

    private static int f2(int v) {
    }

    private int g1(int v, int v1, int v2) {
    }

    private int g2(int v, int v1, int v2) {
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public String getAlgorithmName() {
        return "HC-128";
    }

    private byte getByte() {
    }

    private int h1(int v) {
    }

    private int h2(int v) {
    }

    private void init() {
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public void init(boolean z, CipherParameters cipherParameters0) throws IllegalArgumentException {
    }

    private static int mod1024(int v) {
    }

    private static int mod512(int v) {
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public int processBytes(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws DataLengthException {
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public void reset() {
        this.init();
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public byte returnByte(byte b) {
    }

    private static int rotateLeft(int v, int v1) {
    }

    private static int rotateRight(int v, int v1) {
    }

    private int step() {
    }
}

