package com.google.android.exoplayer.upstream;

public final class DefaultAllocator implements Allocator {
    private static final int AVAILABLE_EXTRA_CAPACITY;
    private int allocatedCount;
    private Allocation[] availableAllocations;
    private int availableCount;
    private final int individualAllocationSize;
    private final byte[] initialAllocationBlock;

    public DefaultAllocator(int v) {
    }

    public DefaultAllocator(int v, int v1) {
    }

    @Override  // com.google.android.exoplayer.upstream.Allocator
    public Allocation allocate() {
    }

    @Override  // com.google.android.exoplayer.upstream.Allocator
    public void blockWhileTotalBytesAllocatedExceeds(int v) throws InterruptedException {
    }

    @Override  // com.google.android.exoplayer.upstream.Allocator
    public int getIndividualAllocationLength() {
    }

    @Override  // com.google.android.exoplayer.upstream.Allocator
    public int getTotalBytesAllocated() {
    }

    @Override  // com.google.android.exoplayer.upstream.Allocator
    public void release(Allocation allocation0) {
    }

    @Override  // com.google.android.exoplayer.upstream.Allocator
    public void trim(int v) {
    }
}

