package com.google.android.exoplayer;

import android.net.Uri;
import android.os.Handler;
import com.google.android.exoplayer.upstream.DataSource;
import com.google.android.exoplayer.upstream.Loader.Callback;
import com.google.android.exoplayer.upstream.Loader.Loadable;
import com.google.android.exoplayer.upstream.Loader;
import java.io.IOException;

public final class SingleSampleSource implements SampleSourceReader, SampleSource, Callback, Loadable {
    public interface EventListener {
        void onLoadError(int arg1, IOException arg2);
    }

    public static final int DEFAULT_MIN_LOADABLE_RETRY_COUNT;
    private static final int INITIAL_SAMPLE_SIZE;
    private static final int STATE_END_OF_STREAM;
    private static final int STATE_SEND_FORMAT;
    private static final int STATE_SEND_SAMPLE;
    private IOException currentLoadableException;
    private int currentLoadableExceptionCount;
    private long currentLoadableExceptionTimestamp;
    private final DataSource dataSource;
    private final Handler eventHandler;
    private final EventListener eventListener;
    private final int eventSourceId;
    private final MediaFormat format;
    private Loader loader;
    private boolean loadingFinished;
    private final int minLoadableRetryCount;
    private long pendingDiscontinuityPositionUs;
    private byte[] sampleData;
    private int sampleSize;
    private int state;
    private final Uri uri;

    public SingleSampleSource(Uri uri0, DataSource dataSource0, MediaFormat mediaFormat0) {
    }

    public SingleSampleSource(Uri uri0, DataSource dataSource0, MediaFormat mediaFormat0, int v) {
        this(uri0, dataSource0, mediaFormat0, v, null, null, 0);
    }

    public SingleSampleSource(Uri uri0, DataSource dataSource0, MediaFormat mediaFormat0, int v, Handler handler0, EventListener singleSampleSource$EventListener0, int v1) {
        this.uri = uri0;
        this.dataSource = dataSource0;
        this.format = mediaFormat0;
        this.minLoadableRetryCount = v;
        this.eventHandler = handler0;
        this.eventListener = singleSampleSource$EventListener0;
        this.eventSourceId = v1;
        this.sampleData = new byte[1];
    }

    static int access$000(SingleSampleSource singleSampleSource0) {
    }

    static EventListener access$100(SingleSampleSource singleSampleSource0) {
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Loadable
    public void cancelLoad() {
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

    private long getRetryDelayMillis(long v) {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public int getTrackCount() {
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Loadable
    public boolean isLoadCanceled() {
    }

    @Override  // com.google.android.exoplayer.upstream.Loader$Loadable
    public void load() throws IOException, InterruptedException {
    }

    private void maybeStartLoading() {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public void maybeThrowError() throws IOException {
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
        return this;
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public void release() {
    }

    @Override  // com.google.android.exoplayer.SampleSource$SampleSourceReader
    public void seekToUs(long v) {
    }
}

