package dji.thirdparty.okhttp3.internal.http2;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import okio.BufferedSink;
import okio.ByteString;

class Huffman {
    static final class Node {
        final Node[] children;
        final int symbol;
        final int terminalBits;

        Node() {
        }

        Node(int v, int v1) {
        }
    }

    private static final int[] CODES;
    private static final byte[] CODE_LENGTHS;
    private static final Huffman INSTANCE;
    private final Node root;

    static {
    }

    private Huffman() {
        this.root = new Node();
        this.buildTree();
    }

    private void addCode(int v, int v1, byte b) {
        Node huffman$Node0 = new Node(v, ((int)b));
        Node huffman$Node1 = this.root;
        while(b > 8) {
            b = (byte)(b - 8);
            int v2 = v1 >>> b & 0xFF;
            if(huffman$Node1.children != null) {
                if(huffman$Node1.children[v2] == null) {
                    huffman$Node1.children[v2] = new Node();
                }
                huffman$Node1 = huffman$Node1.children[v2];
                continue;
            }
            throw new IllegalStateException("invalid dictionary: prefix not unique");
        }
        int v3 = v1 << 8 - b & 0xFF;
        for(int v4 = v3; v4 < v3 + (1 << 8 - b); ++v4) {
            huffman$Node1.children[v4] = huffman$Node0;
        }
    }

    private void buildTree() {
    }

    byte[] decode(byte[] arr_b) {
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        int v = 0;
        Node huffman$Node0 = this.root;
        int v1 = 0;
        int v2 = 0;
        while(v < arr_b.length) {
            v1 = v1 << 8 | arr_b[v] & 0xFF;
            v2 += 8;
            while(v2 >= 8) {
                huffman$Node0 = huffman$Node0.children[v1 >>> v2 - 8 & 0xFF];
                if(huffman$Node0.children == null) {
                    byteArrayOutputStream0.write(huffman$Node0.symbol);
                    v2 -= huffman$Node0.terminalBits;
                    huffman$Node0 = this.root;
                    continue;
                }
                v2 += -8;
            }
            ++v;
        }
        while(v2 > 0) {
            Node huffman$Node1 = huffman$Node0.children[v1 << 8 - v2 & 0xFF];
            if(huffman$Node1.children != null || huffman$Node1.terminalBits > v2) {
                break;
            }
            byteArrayOutputStream0.write(huffman$Node1.symbol);
            v2 -= huffman$Node1.terminalBits;
            huffman$Node0 = this.root;
        }
        return byteArrayOutputStream0.toByteArray();
    }

    void encode(ByteString byteString0, BufferedSink bufferedSink0) throws IOException {
        long v1 = 0L;
        int v2 = 0;
        for(int v = 0; v < byteString0.size(); ++v) {
            int v3 = byteString0.getByte(v) & 0xFF;
            v1 = v1 << Huffman.CODE_LENGTHS[v3] | ((long)Huffman.CODES[v3]);
            v2 += Huffman.CODE_LENGTHS[v3];
            while(v2 >= 8) {
                v2 += -8;
                bufferedSink0.writeByte(((int)(v1 >> v2)));
            }
        }
        if(v2 > 0) {
            bufferedSink0.writeByte(((int)(((long)(0xFF >>> v2)) | v1 << 8 - v2)));
        }
    }

    int encodedLength(ByteString byteString0) {
    }

    public static Huffman get() {
    }
}

