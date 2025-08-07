package com.google.android.exoplayer.chunk;

import android.os.Handler;
import com.google.android.exoplayer.LoadControl;
import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.MediaFormatHolder;
import com.google.android.exoplayer.SampleHolder;
import com.google.android.exoplayer.SampleSource.SampleSourceReader;
import com.google.android.exoplayer.SampleSource;
import com.google.android.exoplayer.extractor.DefaultTrackOutput;
import com.google.android.exoplayer.upstream.Loader.Callback;
import com.google.android.exoplayer.upstream.Loader.Loadable;
import com.google.android.exoplayer.upstream.Loader;
import com.google.android.exoplayer.util.Assertions;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

public class ChunkSampleSource implements SampleSourceReader, SampleSource, Callback {
    public interface EventListener extends BaseChunkSampleSourceEventListener {
    }

    public static final int DEFAULT_MIN_LOADABLE_RETRY_COUNT;
    private static final long NO_RESET_PENDING;
    private static final int STATE_ENABLED;
    private static final int STATE_IDLE;
    private static final int STATE_INITIALIZED;
    private static final int STATE_PREPARED;
    private final int bufferSizeContribution;
    private final ChunkSource chunkSource;
    private long currentLoadStartTimeMs;
    private IOException currentLoadableException;
    private int currentLoadableExceptionCount;
    private long currentLoadableExceptionTimestamp;
    private final ChunkOperationHolder currentLoadableHolder;
    private Format downstreamFormat;
    private MediaFormat downstreamMediaFormat;
    private long downstreamPositionUs;
    private int enabledTrackCount;
    private final Handler eventHandler;
    private final EventListener eventListener;
    private final int eventSourceId;
    private long lastPerformedBufferOperation;
    private long lastSeekPositionUs;
    private final LoadControl loadControl;
    private Loader loader;
    private boolean loadingFinished;
    private final LinkedList mediaChunks;
    private final int minLoadableRetryCount;
    private boolean pendingDiscontinuity;
    private long pendingResetPositionUs;
    private final List readOnlyMediaChunks;
    private final DefaultTrackOutput sampleQueue;
    private int state;

    public ChunkSampleSource(ChunkSource chunkSource0, LoadControl loadControl0, int v) {
    }

    public ChunkSampleSource(ChunkSource chunkSource0, LoadControl loadControl0, int v, Handler handler0, EventListener chunkSampleSource$EventListener0, int v1) {
    }

    public ChunkSampleSource(ChunkSource chunkSource0, LoadControl loadControl0, int v, Handler handler0, EventListener chunkSampleSource$EventListener0, int v1, int v2) {
    }

    static int access$000(ChunkSampleSource chunkSampleSource0) {
    }

    static EventListener access$100(ChunkSampleSource chunkSampleSource0) {
    }

    private void clearCurrentLoadable() {
    }

    private void clearCurrentLoadableException() {
        this.currentLoadableException = null;
        this.currentLoadableExceptionCount = 0;
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public boolean continueBuffering(int v, long v1) {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public void disable(int v) {
        boolean z = false;
        Assertions.checkState(this.state == 3);
        int v1 = this.enabledTrackCount - 1;
        this.enabledTrackCount = v1;
        if(v1 == 0) {
            z = true;
        }
        Assertions.checkState(z);
        this.state = 2;
        try {
            this.chunkSource.disable(this.mediaChunks);
        }
        catch(Throwable throwable0) {
            this.loadControl.unregister(this);
            if(this.loader.isLoading()) {
                this.loader.cancelLoading();
            }
            else {
                this.sampleQueue.clear();
                this.mediaChunks.clear();
                this.clearCurrentLoadable();
                this.loadControl.trimAllocator();
            }
            throw throwable0;
        }
        this.loadControl.unregister(this);
        if(this.loader.isLoading()) {
            this.loader.cancelLoading();
            return;
        }
        this.sampleQueue.clear();
        this.mediaChunks.clear();
        this.clearCurrentLoadable();
        this.loadControl.trimAllocator();
    }

    private boolean discardUpstreamMediaChunks(int v) {
        if(this.mediaChunks.size() <= v) {
            return false;
        }
        long v1 = 0L;
        long v2 = ((BaseMediaChunk)this.mediaChunks.getLast()).endTimeUs;
        BaseMediaChunk baseMediaChunk0 = null;
        while(this.mediaChunks.size() > v) {
            baseMediaChunk0 = (BaseMediaChunk)this.mediaChunks.removeLast();
            v1 = baseMediaChunk0.startTimeUs;
            this.loadingFinished = false;
        }
        int v3 = baseMediaChunk0.getFirstSampleIndex();
        this.sampleQueue.discardUpstreamSamples(v3);
        this.notifyUpstreamDiscarded(v1, v2);
        return true;
    }

    private void doChunkOperation() {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public void enable(int v, long v1) {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public long getBufferedPositionUs() {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public MediaFormat getFormat(int v) {
    }

    private long getNextLoadPositionUs() {
    }

    private long getRetryDelayMillis(long v) {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public int getTrackCount() {
        boolean z;
        switch(this.state) {
            case 2: 
            case 3: {
                z = true;
                Assertions.checkState(z);
                return this.chunkSource.getTrackCount();
            }
            default: {
                z = false;
                Assertions.checkState(z);
                return this.chunkSource.getTrackCount();
            }
        }
    }

    private boolean isMediaChunk(Chunk chunk0) {
    }

    private boolean isPendingReset() {
    }

    private void maybeStartLoading() {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public void maybeThrowError() throws IOException {
    }

    private void notifyDownstreamFormatChanged(Format format0, int v, long v1) {

        class com.google.android.exoplayer.chunk.ChunkSampleSource.6 implements Runnable {
            final Format val$format;
            final long val$positionUs;
            final int val$trigger;

            com.google.android.exoplayer.chunk.ChunkSampleSource.6(ChunkSampleSource chunkSampleSource0, Format format0, int v, long v1) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void notifyLoadCanceled(long v) {

        class com.google.android.exoplayer.chunk.ChunkSampleSource.3 implements Runnable {
            final long val$bytesLoaded;

            com.google.android.exoplayer.chunk.ChunkSampleSource.3(ChunkSampleSource chunkSampleSource0, long v) {
            }

            @Override
            public void run() {
                ChunkSampleSource.access$100(ChunkSampleSource.this).onLoadCanceled(ChunkSampleSource.access$000(ChunkSampleSource.this), this.val$bytesLoaded);
            }
        }

    }

    private void notifyLoadCompleted(long v, int v1, int v2, Format format0, long v3, long v4, long v5, long v6) {

        class com.google.android.exoplayer.chunk.ChunkSampleSource.2 implements Runnable {
            final long val$bytesLoaded;
            final long val$elapsedRealtimeMs;
            final Format val$format;
            final long val$loadDurationMs;
            final long val$mediaEndTimeUs;
            final long val$mediaStartTimeUs;
            final int val$trigger;
            final int val$type;

            com.google.android.exoplayer.chunk.ChunkSampleSource.2(ChunkSampleSource chunkSampleSource0, long v, int v1, int v2, Format format0, long v3, long v4, long v5, long v6) {
            }

            @Override
            public void run() {
                ChunkSampleSource.access$100(ChunkSampleSource.this).onLoadCompleted(ChunkSampleSource.access$000(ChunkSampleSource.this), this.val$bytesLoaded, this.val$type, this.val$trigger, this.val$format, this.val$mediaStartTimeUs / 1000L, this.val$mediaEndTimeUs / 1000L, this.val$elapsedRealtimeMs, this.val$loadDurationMs);
            }
        }

    }

    private void notifyLoadError(IOException iOException0) {

        class com.google.android.exoplayer.chunk.ChunkSampleSource.4 implements Runnable {
            final IOException val$e;

            com.google.android.exoplayer.chunk.ChunkSampleSource.4(ChunkSampleSource chunkSampleSource0, IOException iOException0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void notifyLoadStarted(long v, int v1, int v2, Format format0, long v3, long v4) {

        class com.google.android.exoplayer.chunk.ChunkSampleSource.1 implements Runnable {
            final Format val$format;
            final long val$length;
            final long val$mediaEndTimeUs;
            final long val$mediaStartTimeUs;
            final int val$trigger;
            final int val$type;

            com.google.android.exoplayer.chunk.ChunkSampleSource.1(ChunkSampleSource chunkSampleSource0, long v, int v1, int v2, Format format0, long v3, long v4) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void notifyUpstreamDiscarded(long v, long v1) {

        class com.google.android.exoplayer.chunk.ChunkSampleSource.5 implements Runnable {
            final long val$mediaEndTimeUs;
            final long val$mediaStartTimeUs;

            com.google.android.exoplayer.chunk.ChunkSampleSource.5(ChunkSampleSource chunkSampleSource0, long v, long v1) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Callback
    public void onLoadCanceled(Loadable loader$Loadable0) {
        this.notifyLoadCanceled(this.currentLoadableHolder.chunk.bytesLoaded());
        this.clearCurrentLoadable();
        if(this.state == 3) {
            this.restartFrom(this.pendingResetPositionUs);
            return;
        }
        this.sampleQueue.clear();
        this.mediaChunks.clear();
        this.clearCurrentLoadable();
        this.loadControl.trimAllocator();
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Callback
    public void onLoadCompleted(Loadable loader$Loadable0) {
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Callback
    public void onLoadError(Loadable loader$Loadable0, IOException iOException0) {
    }

    protected void onSampleRead(MediaChunk mediaChunk0, SampleHolder sampleHolder0) {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public boolean prepare(long v) {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public int readData(int v, long v1, MediaFormatHolder mediaFormatHolder0, SampleHolder sampleHolder0) {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public long readDiscontinuity(int v) {
    }

    @Override  // com.google.android.exoplayer.SampleSource
    public SampleSourceReader register() {
        Assertions.checkState(this.state == 0);
        this.state = 1;
        return this;
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public void release() {
    }

    private void restartFrom(long v) {
    }

    private void resumeFromBackOff() {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public void seekToUs(long v) {
    }

    private void updateLoadControl() {
    }

    protected final long usToMs(long v) {
    }
}

