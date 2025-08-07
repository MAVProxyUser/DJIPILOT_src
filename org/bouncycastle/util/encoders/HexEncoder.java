package org.bouncycastle.util.encoders;

import java.io.IOException;
import java.io.OutputStream;

public class HexEncoder implements Encoder {
    protected final byte[] decodingTable;
    protected final byte[] encodingTable;

    @Override  // org.bouncycastle.util.encoders.Encoder
    public int decode(String s, OutputStream outputStream0) throws IOException {
        int v;
        for(v = s.length(); v > 0 && (HexEncoder.ignore(s.charAt(v - 1))); --v) {
        }
        int v1 = 0;
        int v2 = 0;
        while(v1 < v) {
            while(v1 < v && (HexEncoder.ignore(s.charAt(v1)))) {
                ++v1;
            }
            int v3 = v1 + 1;
            int v4 = this.decodingTable[s.charAt(v1)];
            while(v3 < v && (HexEncoder.ignore(s.charAt(v3)))) {
                ++v3;
            }
            int v5 = this.decodingTable[s.charAt(v3)];
            if((v4 | v5) >= 0) {
                outputStream0.write(v4 << 4 | v5);
                ++v2;
                v1 = v3 + 1;
                continue;
            }
            throw new IOException("invalid characters encountered in Hex string");
        }
        return v2;
    }

    @Override  // org.bouncycastle.util.encoders.Encoder
    public int decode(byte[] arr_b, int v, int v1, OutputStream outputStream0) throws IOException {
    }

    @Override  // org.bouncycastle.util.encoders.Encoder
    public int encode(byte[] arr_b, int v, int v1, OutputStream outputStream0) throws IOException {
    }

    private static boolean ignore(char c) {
    }

    protected void initialiseDecodingTable() {
    }
}

