package com.google.protobuf;

import java.nio.ByteBuffer;

abstract class AllocatedBuffer {
    public abstract byte[] array();

    public abstract int arrayOffset();

    public abstract boolean hasArray();

    public abstract boolean hasNioBuffer();

    public abstract int limit();

    public abstract ByteBuffer nioBuffer();

    public abstract int position();

    public abstract AllocatedBuffer position(int arg1);

    public abstract int remaining();

    public static AllocatedBuffer wrap(ByteBuffer byteBuffer0) {
        Internal.checkNotNull(byteBuffer0, "buffer");
        return new AllocatedBuffer(byteBuffer0) {
            final ByteBuffer val$buffer;

            @Override  // com.google.protobuf.AllocatedBuffer
            public byte[] array() {
            }

            @Override  // com.google.protobuf.AllocatedBuffer
            public int arrayOffset() {
            }

            @Override  // com.google.protobuf.AllocatedBuffer
            public boolean hasArray() {
            }

            @Override  // com.google.protobuf.AllocatedBuffer
            public boolean hasNioBuffer() {
            }

            @Override  // com.google.protobuf.AllocatedBuffer
            public int limit() {
            }

            @Override  // com.google.protobuf.AllocatedBuffer
            public ByteBuffer nioBuffer() {
                return this.val$buffer;
            }

            @Override  // com.google.protobuf.AllocatedBuffer
            public int position() {
            }

            @Override  // com.google.protobuf.AllocatedBuffer
            public AllocatedBuffer position(int v) {
                this.val$buffer.position(v);
                return this;
            }

            @Override  // com.google.protobuf.AllocatedBuffer
            public int remaining() {
            }
        };
    }

    public static AllocatedBuffer wrap(byte[] arr_b) {
    }

    public static AllocatedBuffer wrap(byte[] arr_b, int v, int v1) {
    }

    private static AllocatedBuffer wrapNoCheck(byte[] arr_b, int v, int v1) {
        return new AllocatedBuffer(arr_b, v, v1) {
            private int position;
            final byte[] val$bytes;
            final int val$length;
            final int val$offset;

            {
                this.val$bytes = arr_b;
                this.val$offset = v;
                this.val$length = v1;
            }

            @Override  // com.google.protobuf.AllocatedBuffer
            public byte[] array() {
            }

            @Override  // com.google.protobuf.AllocatedBuffer
            public int arrayOffset() {
            }

            @Override  // com.google.protobuf.AllocatedBuffer
            public boolean hasArray() {
                return true;
            }

            @Override  // com.google.protobuf.AllocatedBuffer
            public boolean hasNioBuffer() {
            }

            @Override  // com.google.protobuf.AllocatedBuffer
            public int limit() {
            }

            @Override  // com.google.protobuf.AllocatedBuffer
            public ByteBuffer nioBuffer() {
            }

            @Override  // com.google.protobuf.AllocatedBuffer
            public int position() {
                return this.position;
            }

            @Override  // com.google.protobuf.AllocatedBuffer
            public AllocatedBuffer position(int v) {
            }

            @Override  // com.google.protobuf.AllocatedBuffer
            public int remaining() {
            }
        };
    }
}

