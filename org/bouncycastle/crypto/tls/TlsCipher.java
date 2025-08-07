package org.bouncycastle.crypto.tls;

import java.io.IOException;

public interface TlsCipher {
    byte[] decodeCiphertext(long arg1, short arg2, byte[] arg3, int arg4, int arg5) throws IOException;

    byte[] encodePlaintext(long arg1, short arg2, byte[] arg3, int arg4, int arg5) throws IOException;

    int getPlaintextLimit(int arg1);
}

