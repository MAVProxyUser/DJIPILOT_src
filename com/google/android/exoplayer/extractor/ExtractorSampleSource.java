package com.google.android.exoplayer.extractor;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.util.SparseArray;
import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.MediaFormatHolder;
import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.SampleHolder;
import com.google.android.exoplayer.SampleSource.SampleSourceReader;
import com.google.android.exoplayer.SampleSource;
import com.google.android.exoplayer.drm.DrmInitData;
import com.google.android.exoplayer.extractor.flv.FlvExtractor;
import com.google.android.exoplayer.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer.extractor.mp4.Mp4Extractor;
import com.google.android.exoplayer.extractor.ogg.OggVorbisExtractor;
import com.google.android.exoplayer.extractor.ts.AdtsExtractor;
import com.google.android.exoplayer.extractor.ts.PsExtractor;
import com.google.android.exoplayer.extractor.ts.TsExtractor;
import com.google.android.exoplayer.extractor.wav.WavExtractor;
import com.google.android.exoplayer.extractor.webm.WebmExtractor;
import com.google.android.exoplayer.upstream.Allocator;
import com.google.android.exoplayer.upstream.DataSource;
import com.google.android.exoplayer.upstream.Loader.Callback;
import com.google.android.exoplayer.upstream.Loader.Loadable;
import com.google.android.exoplayer.upstream.Loader;
import com.google.android.exoplayer.util.Assertions;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public final class ExtractorSampleSource implements SampleSourceReader, SampleSource, ExtractorOutput, Callback {
    public interface EventListener {
        void onLoadError(int arg1, IOException arg2);
    }

    static class ExtractingLoadable implements Loadable {
        private final Allocator allocator;
        private final DataSource dataSource;
        private final ExtractorHolder extractorHolder;
        private volatile boolean loadCanceled;
        private boolean pendingExtractorSeek;
        private final PositionHolder positionHolder;
        private final int requestedBufferSize;
        private final Uri uri;

        public ExtractingLoadable(Uri uri0, DataSource dataSource0, ExtractorHolder extractorSampleSource$ExtractorHolder0, Allocator allocator0, int v, long v1) {
        }

        @Override  // com.google.android.exoplayer.upstream.Loader$Loadable
        public void cancelLoad() {
            this.loadCanceled = true;
        }

        @Override  // com.google.android.exoplayer.upstream.Loader$Loadable
        public boolean isLoadCanceled() {
        }

        @Override  // com.google.android.exoplayer.upstream.Loader$Loadable
        public void load() throws IOException, InterruptedException {
        }
    }

    static final class ExtractorHolder {
        private Extractor extractor;
        private final ExtractorOutput extractorOutput;
        private final Extractor[] extractors;

        public ExtractorHolder(Extractor[] arr_extractor, ExtractorOutput extractorOutput0) {
        }

        static Extractor access$000(ExtractorHolder extractorSampleSource$ExtractorHolder0) {
        }

        static Extractor access$002(ExtractorHolder extractorSampleSource$ExtractorHolder0, Extractor extractor0) {
        }

        public Extractor selectExtractor(ExtractorInput extractorInput0) throws UnrecognizedInputFormatException, IOException, InterruptedException {
        }
    }

    class InternalTrackOutput extends DefaultTrackOutput {
        public InternalTrackOutput(ExtractorSampleSource extractorSampleSource0, Allocator allocator0) {
        }

        @Override  // com.google.android.exoplayer.extractor.DefaultTrackOutput
        public void sampleMetadata(long v, int v1, int v2, int v3, byte[] arr_b) {
        }
    }

    public static final class UnrecognizedInputFormatException extends ParserException {
        public UnrecognizedInputFormatException(Extractor[] arr_extractor) {
        }
    }

    private static final List DEFAULT_EXTRACTOR_CLASSES;
    public static final int DEFAULT_MIN_LOADABLE_RETRY_COUNT_LIVE;
    public static final int DEFAULT_MIN_LOADABLE_RETRY_COUNT_ON_DEMAND;
    private static final int MIN_RETRY_COUNT_DEFAULT_FOR_MEDIA;
    private static final long NO_RESET_PENDING;
    private final Allocator allocator;
    private IOException currentLoadableException;
    private int currentLoadableExceptionCount;
    private long currentLoadableExceptionTimestamp;
    private final DataSource dataSource;
    private long downstreamPositionUs;
    private volatile DrmInitData drmInitData;
    private int enabledTrackCount;
    private final Handler eventHandler;
    private final EventListener eventListener;
    private final int eventSourceId;
    private int extractedSampleCount;
    private int extractedSampleCountAtStartOfLoad;
    private final ExtractorHolder extractorHolder;
    private boolean havePendingNextSampleUs;
    private long lastSeekPositionUs;
    private ExtractingLoadable loadable;
    private Loader loader;
    private boolean loadingFinished;
    private long maxTrackDurationUs;
    private MediaFormat[] mediaFormats;
    private final int minLoadableRetryCount;
    private boolean[] pendingDiscontinuities;
    private boolean[] pendingMediaFormat;
    private long pendingNextSampleUs;
    private long pendingResetPositionUs;
    private boolean prepared;
    private int remainingReleaseCount;
    private final int requestedBufferSize;
    private final SparseArray sampleQueues;
    private long sampleTimeOffsetUs;
    private volatile SeekMap seekMap;
    private boolean[] trackEnabledStates;
    private volatile boolean tracksBuilt;
    private final Uri uri;

    static {
        ExtractorSampleSource.DEFAULT_EXTRACTOR_CLASSES = new ArrayList();
        try {
            Class class0 = WebmExtractor.class.asSubclass(Extractor.class);
            ExtractorSampleSource.DEFAULT_EXTRACTOR_CLASSES.add(class0);
        }
        catch(ClassNotFoundException unused_ex) {
        }
        try {
            Class class1 = FragmentedMp4Extractor.class.asSubclass(Extractor.class);
            ExtractorSampleSource.DEFAULT_EXTRACTOR_CLASSES.add(class1);
        }
        catch(ClassNotFoundException unused_ex) {
        }
        try {
            Class class2 = Mp4Extractor.class.asSubclass(Extractor.class);
            ExtractorSampleSource.DEFAULT_EXTRACTOR_CLASSES.add(class2);
        }
        catch(ClassNotFoundException unused_ex) {
        }
        try {
            Class class3 = Mp3Extractor.class.asSubclass(Extractor.class);
            ExtractorSampleSource.DEFAULT_EXTRACTOR_CLASSES.add(class3);
        }
        catch(ClassNotFoundException unused_ex) {
        }
        try {
            Class class4 = AdtsExtractor.class.asSubclass(Extractor.class);
            ExtractorSampleSource.DEFAULT_EXTRACTOR_CLASSES.add(class4);
        }
        catch(ClassNotFoundException unused_ex) {
        }
        try {
            Class class5 = TsExtractor.class.asSubclass(Extractor.class);
            ExtractorSampleSource.DEFAULT_EXTRACTOR_CLASSES.add(class5);
        }
        catch(ClassNotFoundException unused_ex) {
        }
        try {
            Class class6 = FlvExtractor.class.asSubclass(Extractor.class);
            ExtractorSampleSource.DEFAULT_EXTRACTOR_CLASSES.add(class6);
        }
        catch(ClassNotFoundException unused_ex) {
        }
        try {
            Class class7 = OggVorbisExtractor.class.asSubclass(Extractor.class);
            ExtractorSampleSource.DEFAULT_EXTRACTOR_CLASSES.add(class7);
        }
        catch(ClassNotFoundException unused_ex) {
        }
        try {
            Class class8 = PsExtractor.class.asSubclass(Extractor.class);
            ExtractorSampleSource.DEFAULT_EXTRACTOR_CLASSES.add(class8);
        }
        catch(ClassNotFoundException unused_ex) {
        }
        try {
            Class class9 = WavExtractor.class.asSubclass(Extractor.class);
            ExtractorSampleSource.DEFAULT_EXTRACTOR_CLASSES.add(class9);
        }
        catch(ClassNotFoundException unused_ex) {
        }
        try {
            Class class10 = Class.forName("com.google.android.exoplayer.ext.flac.FlacExtractor").asSubclass(Extractor.class);
            ExtractorSampleSource.DEFAULT_EXTRACTOR_CLASSES.add(class10);
        }
        catch(ClassNotFoundException unused_ex) {
        }
    }

    public ExtractorSampleSource(Uri uri0, DataSource dataSource0, Allocator allocator0, int v, int v1, Handler handler0, EventListener extractorSampleSource$EventListener0, int v2, Extractor[] arr_extractor) {
    }

    public ExtractorSampleSource(Uri uri0, DataSource dataSource0, Allocator allocator0, int v, int v1, Extractor[] arr_extractor) {
    }

    public ExtractorSampleSource(Uri uri0, DataSource dataSource0, Allocator allocator0, int v, Handler handler0, EventListener extractorSampleSource$EventListener0, int v1, Extractor[] arr_extractor) {
    }

    public ExtractorSampleSource(Uri uri0, DataSource dataSource0, Allocator allocator0, int v, Extractor[] arr_extractor) {
    }

    static int access$100(ExtractorSampleSource extractorSampleSource0) {
        return extractorSampleSource0.eventSourceId;
    }

    static EventListener access$200(ExtractorSampleSource extractorSampleSource0) {
    }

    static int access$308(ExtractorSampleSource extractorSampleSource0) {
    }

    private void clearState() {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public boolean continueBuffering(int v, long v1) {
    }

    private ExtractingLoadable createLoadableFromPositionUs(long v) {
        long v1 = this.seekMap.getPosition(v);
        return new ExtractingLoadable(this.uri, this.dataSource, this.extractorHolder, this.allocator, this.requestedBufferSize, v1);
    }

    private ExtractingLoadable createLoadableFromStart() {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public void disable(int v) {
        Assertions.checkState(this.prepared);
        Assertions.checkState(this.trackEnabledStates[v]);
        --this.enabledTrackCount;
        this.trackEnabledStates[v] = false;
        if(this.enabledTrackCount == 0) {
            this.downstreamPositionUs = 0x8000000000000000L;
            if(this.loader.isLoading()) {
                this.loader.cancelLoading();
                return;
            }
            this.clearState();
            this.allocator.trim(0);
        }
    }

    private void discardSamplesForDisabledTracks(long v) {
        for(int v1 = 0; true; ++v1) {
            boolean[] arr_z = this.trackEnabledStates;
            if(v1 >= arr_z.length) {
                return;
            }
            if(!arr_z[v1]) {
                ((InternalTrackOutput)this.sampleQueues.valueAt(v1)).discardUntil(v);
            }
        }
    }

    @Override  // com.google.android.exoplayer.extractor.ExtractorOutput
    public void drmInitData(DrmInitData drmInitData0) {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public void enable(int v, long v1) {
    }

    @Override  // com.google.android.exoplayer.extractor.ExtractorOutput
    public void endTracks() {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public long getBufferedPositionUs() {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public MediaFormat getFormat(int v) {
    }

    private long getRetryDelayMillis(long v) {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public int getTrackCount() {
    }

    private boolean haveFormatsForAllTracks() {
    }

    private boolean isCurrentLoadableExceptionFatal() {
    }

    private boolean isPendingReset() {
    }

    private void maybeStartLoading() {
        if(!this.loadingFinished && !this.loader.isLoading()) {
            if(this.currentLoadableException != null) {
                if(this.isCurrentLoadableExceptionFatal()) {
                    return;
                }
                Assertions.checkState(this.loadable != null);
                if(SystemClock.elapsedRealtime() - this.currentLoadableExceptionTimestamp >= this.getRetryDelayMillis(((long)this.currentLoadableExceptionCount))) {
                    this.currentLoadableException = null;
                    if(!this.prepared) {
                        for(int v = 0; v < this.sampleQueues.size(); ++v) {
                            ((InternalTrackOutput)this.sampleQueues.valueAt(v)).clear();
                        }
                        this.loadable = this.createLoadableFromStart();
                    }
                    else if(!this.seekMap.isSeekable() && this.maxTrackDurationUs == -1L) {
                        while(v < this.sampleQueues.size()) {
                            ((InternalTrackOutput)this.sampleQueues.valueAt(v)).clear();
                            ++v;
                        }
                        this.loadable = this.createLoadableFromStart();
                        this.pendingNextSampleUs = this.downstreamPositionUs;
                        this.havePendingNextSampleUs = true;
                    }
                    this.extractedSampleCountAtStartOfLoad = this.extractedSampleCount;
                    this.loader.startLoading(this.loadable, this);
                }
                return;
            }
            this.sampleTimeOffsetUs = 0L;
            this.havePendingNextSampleUs = false;
            if(this.prepared) {
                Assertions.checkState(this.isPendingReset());
                if(this.maxTrackDurationUs != -1L && this.pendingResetPositionUs >= this.maxTrackDurationUs) {
                    this.loadingFinished = true;
                    this.pendingResetPositionUs = 0x8000000000000000L;
                    return;
                }
                this.loadable = this.createLoadableFromPositionUs(this.pendingResetPositionUs);
                this.pendingResetPositionUs = 0x8000000000000000L;
            }
            else {
                this.loadable = this.createLoadableFromStart();
            }
            this.extractedSampleCountAtStartOfLoad = this.extractedSampleCount;
            this.loader.startLoading(this.loadable, this);
        }
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public void maybeThrowError() throws IOException {
        if(this.currentLoadableException == null) {
            return;
        }
        if(!this.isCurrentLoadableExceptionFatal()) {
            int v = this.minLoadableRetryCount;
            if(v == -1) {
                v = this.seekMap == null || (this.seekMap.isSeekable()) ? 3 : 6;
            }
            if(this.currentLoadableExceptionCount <= v) {
                return;
            }
            throw this.currentLoadableException;
        }
        throw this.currentLoadableException;
    }

    private void notifyLoadError(IOException iOException0) {
        Handler handler0 = this.eventHandler;
        if(handler0 != null && this.eventListener != null) {
            handler0.post(new Runnable(iOException0) {
                final IOException val$e;

                @Override
                public void run() {
                }
            });
        }
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Callback
    public void onLoadCanceled(Loadable loader$Loadable0) {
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

    @Override  // com.google.android.exoplayer.extractor.ExtractorOutput
    public void seekMap(SeekMap seekMap0) {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public void seekToUs(long v) {
        Assertions.checkState(this.prepared);
        Assertions.checkState(this.enabledTrackCount > 0);
        if(!this.seekMap.isSeekable()) {
            v = 0L;
        }
        long v2 = this.isPendingReset() ? this.pendingResetPositionUs : this.downstreamPositionUs;
        this.downstreamPositionUs = v;
        this.lastSeekPositionUs = v;
        if(v2 == v) {
            return;
        }
        int v3 = this.isPendingReset() ^ 1;
        for(int v4 = 0; v3 != 0 && v4 < this.sampleQueues.size(); ++v4) {
            v3 &= ((InternalTrackOutput)this.sampleQueues.valueAt(v4)).skipToKeyframeBefore(v);
        }
        if(v3 == 0) {
            this.restartFrom(v);
        }
        for(int v1 = 0; true; ++v1) {
            boolean[] arr_z = this.pendingDiscontinuities;
            if(v1 >= arr_z.length) {
                return;
            }
            arr_z[v1] = true;
        }
    }

    @Override  // com.google.android.exoplayer.extractor.ExtractorOutput
    public TrackOutput track(int v) {
    }
}

