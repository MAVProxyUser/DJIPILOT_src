package org.bouncycastle.util.encoders;

public interface Translator {
    int decode(byte[] arg1, int arg2, int arg3, byte[] arg4, int arg5);

    int encode(byte[] arg1, int arg2, int arg3, byte[] arg4, int arg5);

    int getDecodedBlockSize();

    int getEncodedBlockSize();
}

