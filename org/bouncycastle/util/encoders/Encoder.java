package org.bouncycastle.util.encoders;

import java.io.IOException;
import java.io.OutputStream;

public interface Encoder {
    int decode(String arg1, OutputStream arg2) throws IOException;

    int decode(byte[] arg1, int arg2, int arg3, OutputStream arg4) throws IOException;

    int encode(byte[] arg1, int arg2, int arg3, OutputStream arg4) throws IOException;
}

