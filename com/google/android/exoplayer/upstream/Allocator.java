package com.google.android.exoplayer.upstream;

public interface Allocator {
    Allocation allocate();

    void blockWhileTotalBytesAllocatedExceeds(int arg1) throws InterruptedException;

    int getIndividualAllocationLength();

    int getTotalBytesAllocated();

    void release(Allocation arg1);

    void trim(int arg1);
}

