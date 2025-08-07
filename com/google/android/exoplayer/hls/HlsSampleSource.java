package com.google.android.exoplayer.hls;

import android.os.Handler;
import com.google.android.exoplayer.LoadControl;
import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.MediaFormatHolder;
import com.google.android.exoplayer.SampleHolder;
import com.google.android.exoplayer.SampleSource.SampleSourceReader;
import com.google.android.exoplayer.SampleSource;
import com.google.android.exoplayer.chunk.BaseChunkSampleSourceEventListener;
import com.google.android.exoplayer.chunk.Chunk;
import com.google.android.exoplayer.chunk.ChunkOperationHolder;
import com.google.android.exoplayer.chunk.Format;
import com.google.android.exoplayer.upstream.Loader.Callback;
import com.google.android.exoplayer.upstream.Loader.Loadable;
import com.google.android.exoplayer.upstream.Loader;
import com.google.android.exoplayer.util.Assertions;
import java.io.IOException;
import java.util.LinkedList;

public final class HlsSampleSource implements SampleSourceReader, SampleSource, Callback {
    public interface EventListener extends BaseChunkSampleSourceEventListener {
    }

    public static final int DEFAULT_MIN_LOADABLE_RETRY_COUNT;
    private static final long NO_RESET_PENDING;
    private static final int PRIMARY_TYPE_AUDIO;
    private static final int PRIMARY_TYPE_NONE;
    private static final int PRIMARY_TYPE_TEXT;
    private static final int PRIMARY_TYPE_VIDEO;
    private final int bufferSizeContribution;
    private final ChunkOperationHolder chunkOperationHolder;
    private final HlsChunkSource chunkSource;
    private int[] chunkSourceTrackIndices;
    private long currentLoadStartTimeMs;
    private Chunk currentLoadable;
    private IOException currentLoadableException;
    private int currentLoadableExceptionCount;
    private long currentLoadableExceptionTimestamp;
    private TsChunk currentTsLoadable;
    private Format downstreamFormat;
    private MediaFormat[] downstreamMediaFormats;
    private long downstreamPositionUs;
    private int enabledTrackCount;
    private final Handler eventHandler;
    private final EventListener eventListener;
    private final int eventSourceId;
    private boolean[] extractorTrackEnabledStates;
    private int[] extractorTrackIndices;
    private final LinkedList extractors;
    private long lastSeekPositionUs;
    private final LoadControl loadControl;
    private boolean loadControlRegistered;
    private Loader loader;
    private boolean loadingFinished;
    private final int minLoadableRetryCount;
    private boolean[] pendingDiscontinuities;
    private long pendingResetPositionUs;
    private boolean prepared;
    private TsChunk previousTsLoadable;
    private int remainingReleaseCount;
    private int trackCount;
    private boolean[] trackEnabledStates;
    private MediaFormat[] trackFormats;

    public HlsSampleSource(HlsChunkSource hlsChunkSource0, LoadControl loadControl0, int v) {
        this(hlsChunkSource0, loadControl0, v, null, null, 0);
    }

    public HlsSampleSource(HlsChunkSource hlsChunkSource0, LoadControl loadControl0, int v, Handler handler0, EventListener hlsSampleSource$EventListener0, int v1) {
    }

    public HlsSampleSource(HlsChunkSource hlsChunkSource0, LoadControl loadControl0, int v, Handler handler0, EventListener hlsSampleSource$EventListener0, int v1, int v2) {
    }

    static int access$000(HlsSampleSource hlsSampleSource0) {
    }

    static EventListener access$100(HlsSampleSource hlsSampleSource0) {
    }

    private void buildTracks(HlsExtractorWrapper hlsExtractorWrapper0) {
    }

    private void clearCurrentLoadable() {
    }

    private void clearState() {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public boolean continueBuffering(int v, long v1) {
    }

    private static MediaFormat copyWithFixedTrackInfo(MediaFormat mediaFormat0, Format format0, String s) {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public void disable(int v) {
    }

    private void discardSamplesForDisabledTracks(HlsExtractorWrapper hlsExtractorWrapper0, long v) {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public void enable(int v, long v1) {
        Assertions.checkState(this.prepared);
        this.setTrackEnabledState(v, true);
        this.downstreamMediaFormats[v] = null;
        this.pendingDiscontinuities[v] = false;
        this.downstreamFormat = null;
        boolean z = this.loadControlRegistered;
        if(!z) {
            this.loadControl.register(this, this.bufferSizeContribution);
            this.loadControlRegistered = true;
        }
        if(this.chunkSource.isLive()) {
            v1 = 0L;
        }
        int v2 = this.chunkSourceTrackIndices[v];
        if(v2 != -1 && v2 != this.chunkSource.getSelectedTrackIndex()) {
            this.chunkSource.selectTrack(v2);
            this.seekToInternal(v1);
            return;
        }
        if(this.enabledTrackCount == 1) {
            this.lastSeekPositionUs = v1;
            if((z) && this.downstreamPositionUs == v1) {
                this.maybeStartLoading();
                return;
            }
            this.downstreamPositionUs = v1;
            this.restartFrom(v1);
        }
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public long getBufferedPositionUs() {
    }

    private HlsExtractorWrapper getCurrentExtractor() {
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
        Assertions.checkState(this.prepared);
        return this.trackCount;
    }

    private boolean haveSamplesForEnabledTracks(HlsExtractorWrapper hlsExtractorWrapper0) {
        if(!hlsExtractorWrapper0.isPrepared()) {
            return false;
        }
        for(int v = 0; true; ++v) {
            boolean[] arr_z = this.extractorTrackEnabledStates;
            if(v >= arr_z.length) {
                return false;
            }
            if((arr_z[v]) && (hlsExtractorWrapper0.hasSamples(v))) {
                return true;
            }
        }
        return false;
    }

    private boolean isPendingReset() {
    }

    private boolean isTsChunk(Chunk chunk0) {
    }

    private void maybeStartLoading() {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public void maybeThrowError() throws IOException {
    }

    private void notifyDownstreamFormatChanged(Format format0, int v, long v1) {

        class com.google.android.exoplayer.hls.HlsSampleSource.5 implements Runnable {
            final Format val$format;
            final long val$positionUs;
            final int val$trigger;

            com.google.android.exoplayer.hls.HlsSampleSource.5(HlsSampleSource hlsSampleSource0, Format format0, int v, long v1) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void notifyLoadCanceled(long v) {

        class com.google.android.exoplayer.hls.HlsSampleSource.3 implements Runnable {
            final long val$bytesLoaded;

            com.google.android.exoplayer.hls.HlsSampleSource.3(long v) {
                HlsSampleSource.this = hlsSampleSource0;
                this.val$bytesLoaded = v;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    private void notifyLoadCompleted(long v, int v1, int v2, Format format0, long v3, long v4, long v5, long v6) {

        class com.google.android.exoplayer.hls.HlsSampleSource.2 implements Runnable {
            final long val$bytesLoaded;
            final long val$elapsedRealtimeMs;
            final Format val$format;
            final long val$loadDurationMs;
            final long val$mediaEndTimeUs;
            final long val$mediaStartTimeUs;
            final int val$trigger;
            final int val$type;

            com.google.android.exoplayer.hls.HlsSampleSource.2(long v, int v1, int v2, Format format0, long v3, long v4, long v5, long v6) {
                HlsSampleSource.this = hlsSampleSource0;
                this.val$bytesLoaded = v;
                this.val$type = v1;
                this.val$trigger = v2;
                this.val$format = format0;
                this.val$mediaStartTimeUs = v3;
                this.val$mediaEndTimeUs = v4;
                this.val$elapsedRealtimeMs = v5;
                this.val$loadDurationMs = v6;
                super();
            }

            @Override
            public void run() {
                HlsSampleSource.access$100(HlsSampleSource.this).onLoadCompleted(HlsSampleSource.access$000(HlsSampleSource.this), this.val$bytesLoaded, this.val$type, this.val$trigger, this.val$format, this.val$mediaStartTimeUs / 1000L, this.val$mediaEndTimeUs / 1000L, this.val$elapsedRealtimeMs, this.val$loadDurationMs);
            }
        }

    }

    private void notifyLoadError(IOException iOException0) {

        class com.google.android.exoplayer.hls.HlsSampleSource.4 implements Runnable {
            final IOException val$e;

            com.google.android.exoplayer.hls.HlsSampleSource.4(HlsSampleSource hlsSampleSource0, IOException iOException0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void notifyLoadStarted(long v, int v1, int v2, Format format0, long v3, long v4) {

        class com.google.android.exoplayer.hls.HlsSampleSource.1 implements Runnable {
            final Format val$format;
            final long val$length;
            final long val$mediaEndTimeUs;
            final long val$mediaStartTimeUs;
            final int val$trigger;
            final int val$type;

            com.google.android.exoplayer.hls.HlsSampleSource.1(HlsSampleSource hlsSampleSource0, long v, int v1, int v2, Format format0, long v3, long v4) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Callback
    public void onLoadCanceled(Loadable loader$Loadable0) {
        this.notifyLoadCanceled(this.currentLoadable.bytesLoaded());
        if(this.enabledTrackCount > 0) {
            this.restartFrom(this.pendingResetPositionUs);
            return;
        }
        this.clearState();
        this.loadControl.trimAllocator();
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Callback
    public void onLoadCompleted(Loadable loader$Loadable0) {
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Callback
    public void onLoadError(Loadable loader$Loadable0, IOException iOException0) {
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
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public void release() {
    }

    private void restartFrom(long v) {
        this.pendingResetPositionUs = v;
        this.loadingFinished = false;
        if(this.loader.isLoading()) {
            this.loader.cancelLoading();
            return;
        }
        this.clearState();
        this.maybeStartLoading();
    }

    private void seekToInternal(long v) {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public void seekToUs(long v) {
    }

    private void setTrackEnabledState(int v, boolean z) {
        boolean z1 = false;
        int v1 = 1;
        Assertions.checkState(this.trackEnabledStates[v] != z);
        int v2 = this.extractorTrackIndices[v];
        if(this.extractorTrackEnabledStates[v2] != z) {
            z1 = true;
        }
        Assertions.checkState(z1);
        this.trackEnabledStates[v] = z;
        this.extractorTrackEnabledStates[v2] = z;
        int v3 = this.enabledTrackCount;
        if(!z) {
            v1 = -1;
        }
        this.enabledTrackCount = v3 + v1;
    }

    long usToMs(long v) {
    }
}

