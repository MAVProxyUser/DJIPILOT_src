package com.google.protobuf;

abstract class BufferAllocator {
    private static final BufferAllocator UNPOOLED;

    static {
    }

    public abstract AllocatedBuffer allocateDirectBuffer(int arg1);

    public abstract AllocatedBuffer allocateHeapBuffer(int arg1);

    public static BufferAllocator unpooled() {
    }

    final class com.google.protobuf.BufferAllocator.1 extends BufferAllocator {
        @Override  // com.google.protobuf.BufferAllocator
        public AllocatedBuffer allocateDirectBuffer(int v) {
        }

        @Override  // com.google.protobuf.BufferAllocator
        public AllocatedBuffer allocateHeapBuffer(int v) {
        }
    }

}

