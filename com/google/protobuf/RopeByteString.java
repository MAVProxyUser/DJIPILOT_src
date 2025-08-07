package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;

final class RopeByteString extends ByteString {
    static class Balancer {
        private final ArrayDeque prefixesStack;

        private Balancer() {
        }

        Balancer(com.google.protobuf.RopeByteString.1 ropeByteString$10) {
        }

        static ByteString access$100(Balancer ropeByteString$Balancer0, ByteString byteString0, ByteString byteString1) {
        }

        private ByteString balance(ByteString byteString0, ByteString byteString1) {
        }

        private void doBalance(ByteString byteString0) {
        }

        private int getDepthBinForLength(int v) {
        }

        private void insert(ByteString byteString0) {
        }
    }

    static final class PieceIterator implements Iterator {
        private final ArrayDeque breadCrumbs;
        private LeafByteString next;

        private PieceIterator(ByteString byteString0) {
        }

        PieceIterator(ByteString byteString0, com.google.protobuf.RopeByteString.1 ropeByteString$10) {
        }

        private LeafByteString getLeafByLeft(ByteString byteString0) {
        }

        private LeafByteString getNextNonEmptyLeaf() {
        }

        @Override
        public boolean hasNext() {
            return this.next != null;
        }

        public LeafByteString next() {
        }

        @Override
        public Object next() {
        }

        @Override
        public void remove() {
        }
    }

    class RopeInputStream extends InputStream {
        private LeafByteString currentPiece;
        private int currentPieceIndex;
        private int currentPieceOffsetInRope;
        private int currentPieceSize;
        private int mark;
        private PieceIterator pieceIterator;

        public RopeInputStream(RopeByteString ropeByteString0) {
        }

        private void advanceIfCurrentPieceFullyRead() {
        }

        @Override
        public int available() throws IOException {
        }

        private void initialize() {
        }

        @Override
        public void mark(int v) {
        }

        @Override
        public boolean markSupported() {
        }

        @Override
        public int read() throws IOException {
            this.advanceIfCurrentPieceFullyRead();
            LeafByteString byteString$LeafByteString0 = this.currentPiece;
            if(byteString$LeafByteString0 == null) {
                return -1;
            }
            int v = this.currentPieceIndex;
            this.currentPieceIndex = v + 1;
            return byteString$LeafByteString0.byteAt(v) & 0xFF;
        }

        @Override
        public int read(byte[] arr_b, int v, int v1) {
        }

        private int readSkipInternal(byte[] arr_b, int v, int v1) {
        }

        @Override
        public void reset() {
        }

        @Override
        public long skip(long v) {
        }
    }

    private final ByteString left;
    private final int leftLength;
    static final int[] minLengthByDepth;
    private final ByteString right;
    private static final long serialVersionUID;
    private final int totalLength;
    private final int treeDepth;

    static {
    }

    private RopeByteString(ByteString byteString0, ByteString byteString1) {
    }

    RopeByteString(ByteString byteString0, ByteString byteString1, com.google.protobuf.RopeByteString.1 ropeByteString$10) {
    }

    static ByteString access$400(RopeByteString ropeByteString0) {
        return ropeByteString0.left;
    }

    static ByteString access$500(RopeByteString ropeByteString0) {
        return ropeByteString0.right;
    }

    @Override  // com.google.protobuf.ByteString
    public ByteBuffer asReadOnlyByteBuffer() {
    }

    @Override  // com.google.protobuf.ByteString
    public List asReadOnlyByteBufferList() {
    }

    @Override  // com.google.protobuf.ByteString
    public byte byteAt(int v) {
    }

    static ByteString concatenate(ByteString byteString0, ByteString byteString1) {
    }

    private static ByteString concatenateBytes(ByteString byteString0, ByteString byteString1) {
        int v = byteString0.size();
        int v1 = byteString1.size();
        byte[] arr_b = new byte[v + v1];
        byteString0.copyTo(arr_b, 0, 0, v);
        byteString1.copyTo(arr_b, 0, v, v1);
        return ByteString.wrap(arr_b);
    }

    @Override  // com.google.protobuf.ByteString
    public void copyTo(ByteBuffer byteBuffer0) {
    }

    @Override  // com.google.protobuf.ByteString
    protected void copyToInternal(byte[] arr_b, int v, int v1, int v2) {
    }

    @Override  // com.google.protobuf.ByteString
    public boolean equals(Object object0) {
    }

    private boolean equalsFragments(ByteString byteString0) {
    }

    @Override  // com.google.protobuf.ByteString
    protected int getTreeDepth() {
        return this.treeDepth;
    }

    @Override  // com.google.protobuf.ByteString
    byte internalByteAt(int v) {
        return v >= this.leftLength ? this.right.internalByteAt(v - this.leftLength) : this.left.internalByteAt(v);
    }

    @Override  // com.google.protobuf.ByteString
    protected boolean isBalanced() {
    }

    @Override  // com.google.protobuf.ByteString
    public boolean isValidUtf8() {
    }

    @Override  // com.google.protobuf.ByteString
    public ByteIterator iterator() {

        class com.google.protobuf.RopeByteString.1 extends AbstractByteIterator {
            ByteIterator current;
            final PieceIterator pieces;

            com.google.protobuf.RopeByteString.1(RopeByteString ropeByteString0) {
            }

            @Override
            public boolean hasNext() {
            }

            @Override  // com.google.protobuf.ByteString$ByteIterator
            public byte nextByte() {
            }

            private ByteIterator nextPiece() {
            }
        }

    }

    @Override  // com.google.protobuf.ByteString
    public Iterator iterator() {
    }

    @Override  // com.google.protobuf.ByteString
    public CodedInputStream newCodedInput() {
    }

    @Override  // com.google.protobuf.ByteString
    public InputStream newInput() {
    }

    static RopeByteString newInstanceForTest(ByteString byteString0, ByteString byteString1) {
        return new RopeByteString(byteString0, byteString1);
    }

    @Override  // com.google.protobuf.ByteString
    protected int partialHash(int v, int v1, int v2) {
    }

    @Override  // com.google.protobuf.ByteString
    protected int partialIsValidUtf8(int v, int v1, int v2) {
    }

    private void readObject(ObjectInputStream objectInputStream0) throws IOException {
    }

    @Override  // com.google.protobuf.ByteString
    public int size() {
    }

    @Override  // com.google.protobuf.ByteString
    public ByteString substring(int v, int v1) {
    }

    @Override  // com.google.protobuf.ByteString
    protected String toStringInternal(Charset charset0) {
    }

    Object writeReplace() {
        return ByteString.wrap(this.toByteArray());
    }

    @Override  // com.google.protobuf.ByteString
    void writeTo(ByteOutput byteOutput0) throws IOException {
    }

    @Override  // com.google.protobuf.ByteString
    public void writeTo(OutputStream outputStream0) throws IOException {
    }

    @Override  // com.google.protobuf.ByteString
    void writeToInternal(OutputStream outputStream0, int v, int v1) throws IOException {
    }

    @Override  // com.google.protobuf.ByteString
    void writeToReverse(ByteOutput byteOutput0) throws IOException {
        this.right.writeToReverse(byteOutput0);
        this.left.writeToReverse(byteOutput0);
    }
}

