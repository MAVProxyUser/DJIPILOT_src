package org.bouncycastle.util.encoders;

import java.io.IOException;
import java.io.OutputStream;

public class Base64Encoder implements Encoder {
    protected final byte[] decodingTable;
    protected final byte[] encodingTable;
    protected byte padding;

    @Override  // org.bouncycastle.util.encoders.Encoder
    public int decode(String s, OutputStream outputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.util.encoders.Encoder
    public int decode(byte[] arr_b, int v, int v1, OutputStream outputStream0) throws IOException {
    }

    private int decodeLastBlock(OutputStream outputStream0, char c, char c1, char c2, char c3) throws IOException {
    }

    @Override  // org.bouncycastle.util.encoders.Encoder
    public int encode(byte[] arr_b, int v, int v1, OutputStream outputStream0) throws IOException {
    }

    private boolean ignore(char c) {
    }

    protected void initialiseDecodingTable() {
    }

    private int nextI(String s, int v, int v1) {
    }

    private int nextI(byte[] arr_b, int v, int v1) {
    }
}

