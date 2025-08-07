package com.google.android.exoplayer.extractor;

import com.google.android.exoplayer.SampleHolder;
import com.google.android.exoplayer.upstream.Allocation;
import com.google.android.exoplayer.upstream.Allocator;
import com.google.android.exoplayer.upstream.DataSource;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.LinkedBlockingDeque;

final class RollingSampleBuffer {
    static final class InfoQueue {
        private static final int SAMPLE_CAPACITY_INCREMENT;
        private int absoluteReadIndex;
        private int capacity;
        private byte[][] encryptionKeys;
        private int[] flags;
        private long[] offsets;
        private int queueSize;
        private int relativeReadIndex;
        private int relativeWriteIndex;
        private int[] sizes;
        private long[] timesUs;

        public void clear() {
        }

        public void commitSample(long v, int v1, long v2, int v3, byte[] arr_b) {
        }

        public long discardUpstreamSamples(int v) {
        }

        public int getReadIndex() {
        }

        public int getWriteIndex() {
        }

        public long moveToNextSample() {
        }

        public boolean peekSample(SampleHolder sampleHolder0, SampleExtrasHolder rollingSampleBuffer$SampleExtrasHolder0) {
        }

        public long skipToKeyframeBefore(long v) {
        }
    }

    static final class SampleExtrasHolder {
        public byte[] encryptionKeyId;
        public long offset;

        private SampleExtrasHolder() {
        }

        SampleExtrasHolder(com.google.android.exoplayer.extractor.RollingSampleBuffer.1 rollingSampleBuffer$10) {
        }
    }

    private static final int INITIAL_SCRATCH_SIZE;
    private final int allocationLength;
    private final Allocator allocator;
    private final LinkedBlockingDeque dataQueue;
    private final SampleExtrasHolder extrasHolder;
    private final InfoQueue infoQueue;
    private Allocation lastAllocation;
    private int lastAllocationOffset;
    private final ParsableByteArray scratch;
    private long totalBytesDropped;
    private long totalBytesWritten;

    public RollingSampleBuffer(Allocator allocator0) {
    }

    public int appendData(ExtractorInput extractorInput0, int v, boolean z) throws IOException, InterruptedException {
    }

    public int appendData(DataSource dataSource0, int v, boolean z) throws IOException {
    }

    public void appendData(ParsableByteArray parsableByteArray0, int v) {
    }

    public void clear() {
        this.infoQueue.clear();
        while(!this.dataQueue.isEmpty()) {
            Allocation allocation0 = (Allocation)this.dataQueue.remove();
            this.allocator.release(allocation0);
        }
        this.totalBytesDropped = 0L;
        this.totalBytesWritten = 0L;
        this.lastAllocation = null;
        this.lastAllocationOffset = this.allocationLength;
    }

    public void commitSample(long v, int v1, long v2, int v3, byte[] arr_b) {
        this.infoQueue.commitSample(v, v1, v2, v3, arr_b);
    }

    public void discardUpstreamSamples(int v) {
    }

    private void dropDownstreamTo(long v) {
    }

    private void dropUpstreamFrom(long v) {
        int v1 = (int)(v - this.totalBytesDropped);
        int v2 = v1 % this.allocationLength;
        int v3 = this.dataQueue.size() - v1 / this.allocationLength - 1;
        if(v2 == 0) {
            ++v3;
        }
        for(int v4 = 0; v4 < v3; ++v4) {
            Allocation allocation0 = (Allocation)this.dataQueue.removeLast();
            this.allocator.release(allocation0);
        }
        this.lastAllocation = (Allocation)this.dataQueue.peekLast();
        if(v2 == 0) {
            v2 = this.allocationLength;
        }
        this.lastAllocationOffset = v2;
    }

    private static void ensureCapacity(ParsableByteArray parsableByteArray0, int v) {
    }

    public int getReadIndex() {
        return this.infoQueue.getReadIndex();
    }

    public int getWriteIndex() {
    }

    public long getWritePosition() {
    }

    public boolean peekSample(SampleHolder sampleHolder0) {
    }

    private int prepareForAppend(int v) {
    }

    private void readData(long v, ByteBuffer byteBuffer0, int v1) {
    }

    private void readData(long v, byte[] arr_b, int v1) {
    }

    private void readEncryptionData(SampleHolder sampleHolder0, SampleExtrasHolder rollingSampleBuffer$SampleExtrasHolder0) {
    }

    public boolean readSample(SampleHolder sampleHolder0) {
    }

    public void skipSample() {
    }

    public boolean skipToKeyframeBefore(long v) {
    }

    class com.google.android.exoplayer.extractor.RollingSampleBuffer.1 {
    }

}

