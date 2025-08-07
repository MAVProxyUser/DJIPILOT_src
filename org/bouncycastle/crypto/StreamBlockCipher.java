package org.bouncycastle.crypto;

public abstract class StreamBlockCipher implements BlockCipher, StreamCipher {
    private final BlockCipher cipher;

    protected StreamBlockCipher(BlockCipher blockCipher0) {
        this.cipher = blockCipher0;
    }

    protected abstract byte calculateByte(byte arg1);

    public BlockCipher getUnderlyingCipher() {
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public int processBytes(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) throws DataLengthException {
    }

    @Override  // org.bouncycastle.crypto.StreamCipher
    public final byte returnByte(byte b) {
    }
}

