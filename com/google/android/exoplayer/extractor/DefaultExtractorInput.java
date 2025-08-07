package com.google.android.exoplayer.extractor;

import com.google.android.exoplayer.upstream.DataSource;
import java.io.IOException;

public final class DefaultExtractorInput implements ExtractorInput {
    private static final byte[] SCRATCH_SPACE;
    private final DataSource dataSource;
    private byte[] peekBuffer;
    private int peekBufferLength;
    private int peekBufferPosition;
    private long position;
    private final long streamLength;

    static {
    }

    public DefaultExtractorInput(DataSource dataSource0, long v, long v1) {
    }

    @Override  // com.google.android.exoplayer.extractor.ExtractorInput
    public void advancePeekPosition(int v) throws IOException, InterruptedException {
    }

    @Override  // com.google.android.exoplayer.extractor.ExtractorInput
    public boolean advancePeekPosition(int v, boolean z) throws IOException, InterruptedException {
        this.ensureSpaceForPeek(v);
        int v1 = Math.min(this.peekBufferLength - this.peekBufferPosition, v);
        this.peekBufferLength += v - v1;
        int v2 = v1;
        while(v2 < v) {
            v2 = this.readFromDataSource(this.peekBuffer, this.peekBufferPosition, v, v2, z);
            if(v2 != -1) {
                continue;
            }
            return false;
        }
        this.peekBufferPosition += v;
        return true;
    }

    private void commitBytesRead(int v) {
    }

    private void ensureSpaceForPeek(int v) {
    }

    @Override  // com.google.android.exoplayer.extractor.ExtractorInput
    public long getLength() {
    }

    @Override  // com.google.android.exoplayer.extractor.ExtractorInput
    public long getPeekPosition() {
    }

    @Override  // com.google.android.exoplayer.extractor.ExtractorInput
    public long getPosition() {
    }

    @Override  // com.google.android.exoplayer.extractor.ExtractorInput
    public void peekFully(byte[] arr_b, int v, int v1) throws IOException, InterruptedException {
    }

    @Override  // com.google.android.exoplayer.extractor.ExtractorInput
    public boolean peekFully(byte[] arr_b, int v, int v1, boolean z) throws IOException, InterruptedException {
    }

    @Override  // com.google.android.exoplayer.extractor.ExtractorInput
    public int read(byte[] arr_b, int v, int v1) throws IOException, InterruptedException {
        int v2 = this.readFromPeekBuffer(arr_b, v, v1);
        if(v2 == 0) {
            v2 = this.readFromDataSource(arr_b, v, v1, 0, true);
        }
        this.commitBytesRead(v2);
        return v2;
    }

    private int readFromDataSource(byte[] arr_b, int v, int v1, int v2, boolean z) throws InterruptedException, IOException {
    }

    private int readFromPeekBuffer(byte[] arr_b, int v, int v1) {
        int v2 = this.peekBufferLength;
        if(v2 == 0) {
            return 0;
        }
        int v3 = Math.min(v2, v1);
        System.arraycopy(this.peekBuffer, 0, arr_b, v, v3);
        this.updatePeekBuffer(v3);
        return v3;
    }

    @Override  // com.google.android.exoplayer.extractor.ExtractorInput
    public void readFully(byte[] arr_b, int v, int v1) throws IOException, InterruptedException {
    }

    @Override  // com.google.android.exoplayer.extractor.ExtractorInput
    public boolean readFully(byte[] arr_b, int v, int v1, boolean z) throws IOException, InterruptedException {
        int v2;
        for(v2 = this.readFromPeekBuffer(arr_b, v, v1); v2 < v1 && v2 != -1; v2 = this.readFromDataSource(arr_b, v, v1, v2, z)) {
        }
        this.commitBytesRead(v2);
        return v2 != -1;
    }

    @Override  // com.google.android.exoplayer.extractor.ExtractorInput
    public void resetPeekPosition() {
    }

    @Override  // com.google.android.exoplayer.extractor.ExtractorInput
    public int skip(int v) throws IOException, InterruptedException {
    }

    private int skipFromPeekBuffer(int v) {
    }

    @Override  // com.google.android.exoplayer.extractor.ExtractorInput
    public void skipFully(int v) throws IOException, InterruptedException {
    }

    @Override  // com.google.android.exoplayer.extractor.ExtractorInput
    public boolean skipFully(int v, boolean z) throws IOException, InterruptedException {
    }

    private void updatePeekBuffer(int v) {
        this.peekBufferLength -= v;
        this.peekBufferPosition = 0;
        System.arraycopy(this.peekBuffer, v, this.peekBuffer, 0, this.peekBufferLength);
    }
}

