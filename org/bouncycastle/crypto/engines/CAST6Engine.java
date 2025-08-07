package org.bouncycastle.crypto.engines;

public final class CAST6Engine extends CAST5Engine {
    protected static final int BLOCK_SIZE;
    protected static final int ROUNDS;
    protected int[] _Km;
    protected int[] _Kr;
    protected int[] _Tm;
    protected int[] _Tr;
    private int[] _workingKey;

    public CAST6Engine() {
        this._Kr = new int[0x30];
        this._Km = new int[0x30];
        this._Tr = new int[0xC0];
        this._Tm = new int[0xC0];
        this._workingKey = new int[8];
    }

    protected final void CAST_Decipher(int v, int v1, int v2, int v3, int[] arr_v) {
    }

    protected final void CAST_Encipher(int v, int v1, int v2, int v3, int[] arr_v) {
    }

    @Override  // org.bouncycastle.crypto.engines.CAST5Engine
    protected int decryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    @Override  // org.bouncycastle.crypto.engines.CAST5Engine
    protected int encryptBlock(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    @Override  // org.bouncycastle.crypto.engines.CAST5Engine
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.engines.CAST5Engine
    public int getBlockSize() {
    }

    @Override  // org.bouncycastle.crypto.engines.CAST5Engine
    public void reset() {
    }

    @Override  // org.bouncycastle.crypto.engines.CAST5Engine
    protected void setKey(byte[] arr_b) {
    }
}

