package com.google.android.exoplayer;

import android.media.MediaCodec.BufferInfo;
import android.media.MediaCodec.CryptoException;
import android.media.MediaCodec.CryptoInfo;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.os.Handler;
import com.google.android.exoplayer.drm.DrmInitData;
import com.google.android.exoplayer.drm.DrmSessionManager;
import com.google.android.exoplayer.util.TraceUtil;
import com.google.android.exoplayer.util.Util;
import java.nio.ByteBuffer;
import java.util.List;

public abstract class MediaCodecTrackRenderer extends SampleSourceTrackRenderer {
    public static class DecoderInitializationException extends Exception {
        private static final int CUSTOM_ERROR_CODE_BASE;
        private static final int DECODER_QUERY_ERROR;
        private static final int NO_SUITABLE_DECODER_ERROR;
        public final String decoderName;
        public final String diagnosticInfo;
        public final String mimeType;
        public final boolean secureDecoderRequired;

        public DecoderInitializationException(MediaFormat mediaFormat0, Throwable throwable0, boolean z, int v) {
        }

        public DecoderInitializationException(MediaFormat mediaFormat0, Throwable throwable0, boolean z, String s) {
            super("Decoder init failed: " + s + ", " + mediaFormat0, throwable0);
            this.mimeType = mediaFormat0.mimeType;
            this.secureDecoderRequired = z;
            this.decoderName = s;
            this.diagnosticInfo = Util.SDK_INT < 21 ? null : DecoderInitializationException.getDiagnosticInfoV21(throwable0);
        }

        private static String buildCustomDiagnosticInfo(int v) {
        }

        private static String getDiagnosticInfoV21(Throwable throwable0) {
        }
    }

    public interface EventListener {
        void onCryptoError(MediaCodec.CryptoException arg1);

        void onDecoderInitializationError(DecoderInitializationException arg1);

        void onDecoderInitialized(String arg1, long arg2, long arg3);
    }

    private static final long MAX_CODEC_HOTSWAP_TIME_MS;
    private static final int RECONFIGURATION_STATE_NONE;
    private static final int RECONFIGURATION_STATE_QUEUE_PENDING;
    private static final int RECONFIGURATION_STATE_WRITE_PENDING;
    private static final int REINITIALIZATION_STATE_NONE;
    private static final int REINITIALIZATION_STATE_SIGNAL_END_OF_STREAM;
    private static final int REINITIALIZATION_STATE_WAIT_END_OF_STREAM;
    protected static final int SOURCE_STATE_NOT_READY;
    protected static final int SOURCE_STATE_READY;
    protected static final int SOURCE_STATE_READY_READ_MAY_FAIL;
    private MediaCodec codec;
    public final CodecCounters codecCounters;
    private long codecHotswapTimeMs;
    private boolean codecIsAdaptive;
    private boolean codecNeedsDiscardToSpsWorkaround;
    private boolean codecNeedsEosFlushWorkaround;
    private boolean codecNeedsEosPropagationWorkaround;
    private boolean codecNeedsFlushWorkaround;
    private boolean codecNeedsMonoChannelCountWorkaround;
    private boolean codecReceivedBuffers;
    private boolean codecReceivedEos;
    private int codecReconfigurationState;
    private boolean codecReconfigured;
    private int codecReinitializationState;
    private final List decodeOnlyPresentationTimestamps;
    private final boolean deviceNeedsAutoFrcWorkaround;
    private DrmInitData drmInitData;
    private final DrmSessionManager drmSessionManager;
    protected final Handler eventHandler;
    private final EventListener eventListener;
    private MediaFormat format;
    private final MediaFormatHolder formatHolder;
    private ByteBuffer[] inputBuffers;
    private int inputIndex;
    private boolean inputStreamEnded;
    private final MediaCodecSelector mediaCodecSelector;
    private boolean openedDrmSession;
    private final MediaCodec.BufferInfo outputBufferInfo;
    private ByteBuffer[] outputBuffers;
    private int outputIndex;
    private boolean outputStreamEnded;
    private final boolean playClearSamplesWithoutKeys;
    private final SampleHolder sampleHolder;
    private int sourceState;
    private boolean waitingForFirstSyncFrame;
    private boolean waitingForKeys;

    public MediaCodecTrackRenderer(SampleSource sampleSource0, MediaCodecSelector mediaCodecSelector0, DrmSessionManager drmSessionManager0, boolean z, Handler handler0, EventListener mediaCodecTrackRenderer$EventListener0) {
    }

    public MediaCodecTrackRenderer(SampleSource[] arr_sampleSource, MediaCodecSelector mediaCodecSelector0, DrmSessionManager drmSessionManager0, boolean z, Handler handler0, EventListener mediaCodecTrackRenderer$EventListener0) {
    }

    static EventListener access$000(MediaCodecTrackRenderer mediaCodecTrackRenderer0) {
        return mediaCodecTrackRenderer0.eventListener;
    }

    protected boolean canReconfigureCodec(MediaCodec mediaCodec0, boolean z, MediaFormat mediaFormat0, MediaFormat mediaFormat1) {
    }

    protected final boolean codecInitialized() {
    }

    private static boolean codecNeedsDiscardToSpsWorkaround(String s, MediaFormat mediaFormat0) {
    }

    private static boolean codecNeedsEosFlushWorkaround(String s) {
        return Util.SDK_INT <= 23 && ("OMX.google.vorbis.decoder".equals(s));
    }

    private static boolean codecNeedsEosPropagationWorkaround(String s) {
    }

    private static boolean codecNeedsFlushWorkaround(String s) {
    }

    private static boolean codecNeedsMonoChannelCountWorkaround(String s, MediaFormat mediaFormat0) {
    }

    protected abstract void configureCodec(MediaCodec arg1, boolean arg2, android.media.MediaFormat arg3, MediaCrypto arg4);

    private static boolean deviceNeedsAutoFrcWorkaround() {
        return Util.SDK_INT <= 22 && ("foster".equals(Util.DEVICE)) && ("NVIDIA".equals(Util.MANUFACTURER));
    }

    @Override  // com.google.android.exoplayer.SampleSourceTrackRenderer
    protected void doSomeWork(long v, long v1, boolean z) throws ExoPlaybackException {
        int v2;
        if(z) {
            v2 = this.sourceState;
            if(v2 == 0) {
                v2 = 1;
            }
        }
        else {
            v2 = 0;
        }
        this.sourceState = v2;
        if(this.format == null) {
            this.readFormat(v);
        }
        this.maybeInitCodec();
        if(this.codec != null) {
            TraceUtil.beginSection("drainAndFeed");
            while(this.drainOutputBuffer(v, v1)) {
            }
            if(this.feedInputBuffer(v, true)) {
                while(this.feedInputBuffer(v, false)) {
                }
            }
            TraceUtil.endSection();
        }
    }

    private boolean drainOutputBuffer(long v, long v1) throws ExoPlaybackException {
    }

    private boolean feedInputBuffer(long v, boolean z) throws ExoPlaybackException {
    }

    private void flushCodec() throws ExoPlaybackException {
    }

    private int getDecodeOnlyIndex(long v) {
    }

    protected DecoderInfo getDecoderInfo(MediaCodecSelector mediaCodecSelector0, String s, boolean z) throws DecoderQueryException {
    }

    protected long getDequeueOutputBufferTimeoutUs() {
    }

    private static MediaCodec.CryptoInfo getFrameworkCryptoInfo(SampleHolder sampleHolder0, int v) {
    }

    private android.media.MediaFormat getFrameworkMediaFormat(MediaFormat mediaFormat0) {
        android.media.MediaFormat mediaFormat1 = mediaFormat0.getFrameworkMediaFormatV16();
        if(this.deviceNeedsAutoFrcWorkaround) {
            mediaFormat1.setInteger("auto-frc", 0);
        }
        return mediaFormat1;
    }

    protected final int getSourceState() {
    }

    protected abstract boolean handlesTrack(MediaCodecSelector arg1, MediaFormat arg2) throws DecoderQueryException;

    @Override  // com.google.android.exoplayer.SampleSourceTrackRenderer
    protected final boolean handlesTrack(MediaFormat mediaFormat0) throws DecoderQueryException {
    }

    protected final boolean haveFormat() {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    protected boolean isEnded() {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    protected boolean isReady() {
    }

    private boolean isWithinHotswapPeriod() {
    }

    protected final void maybeInitCodec() throws ExoPlaybackException {
    }

    private void notifyAndThrowDecoderInitError(DecoderInitializationException mediaCodecTrackRenderer$DecoderInitializationException0) throws ExoPlaybackException {
    }

    private void notifyCryptoError(MediaCodec.CryptoException mediaCodec$CryptoException0) {

        class com.google.android.exoplayer.MediaCodecTrackRenderer.2 implements Runnable {
            final MediaCodec.CryptoException val$e;

            com.google.android.exoplayer.MediaCodecTrackRenderer.2(MediaCodecTrackRenderer mediaCodecTrackRenderer0, MediaCodec.CryptoException mediaCodec$CryptoException0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void notifyDecoderInitializationError(DecoderInitializationException mediaCodecTrackRenderer$DecoderInitializationException0) {

        class com.google.android.exoplayer.MediaCodecTrackRenderer.1 implements Runnable {
            final DecoderInitializationException val$e;

            com.google.android.exoplayer.MediaCodecTrackRenderer.1(MediaCodecTrackRenderer mediaCodecTrackRenderer0, DecoderInitializationException mediaCodecTrackRenderer$DecoderInitializationException0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void notifyDecoderInitialized(String s, long v, long v1) {

        class com.google.android.exoplayer.MediaCodecTrackRenderer.3 implements Runnable {
            final String val$decoderName;
            final long val$initializationDuration;
            final long val$initializedTimestamp;

            com.google.android.exoplayer.MediaCodecTrackRenderer.3(MediaCodecTrackRenderer mediaCodecTrackRenderer0, String s, long v, long v1) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.google.android.exoplayer.SampleSourceTrackRenderer
    protected void onDisabled() throws ExoPlaybackException {
    }

    @Override  // com.google.android.exoplayer.SampleSourceTrackRenderer
    protected void onDiscontinuity(long v) throws ExoPlaybackException {
    }

    protected void onInputFormatChanged(MediaFormatHolder mediaFormatHolder0) throws ExoPlaybackException {
    }

    protected void onOutputFormatChanged(android.media.MediaFormat mediaFormat0) throws ExoPlaybackException {
    }

    protected void onOutputStreamEnded() {
    }

    protected void onProcessedOutputBuffer(long v) {
    }

    protected void onQueuedInputBuffer(long v, ByteBuffer byteBuffer0, int v1, boolean z) {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    protected void onStarted() {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    protected void onStopped() {
    }

    private void processEndOfStream() throws ExoPlaybackException {
    }

    protected abstract boolean processOutputBuffer(long arg1, long arg2, MediaCodec arg3, ByteBuffer arg4, MediaCodec.BufferInfo arg5, int arg6, boolean arg7) throws ExoPlaybackException;

    private void processOutputFormat() throws ExoPlaybackException {
        android.media.MediaFormat mediaFormat0 = this.codec.getOutputFormat();
        if(this.codecNeedsMonoChannelCountWorkaround) {
            mediaFormat0.setInteger("channel-count", 1);
        }
        this.onOutputFormatChanged(mediaFormat0);
        ++this.codecCounters.outputFormatChangedCount;
    }

    private void readFormat(long v) throws ExoPlaybackException {
    }

    protected void releaseCodec() {
        if(this.codec != null) {
            this.codecHotswapTimeMs = -1L;
            this.inputIndex = -1;
            this.outputIndex = -1;
            this.waitingForKeys = false;
            this.decodeOnlyPresentationTimestamps.clear();
            this.inputBuffers = null;
            this.outputBuffers = null;
            this.codecReconfigured = false;
            this.codecReceivedBuffers = false;
            this.codecIsAdaptive = false;
            this.codecNeedsDiscardToSpsWorkaround = false;
            this.codecNeedsFlushWorkaround = false;
            this.codecNeedsEosPropagationWorkaround = false;
            this.codecNeedsEosFlushWorkaround = false;
            this.codecNeedsMonoChannelCountWorkaround = false;
            this.codecReceivedEos = false;
            this.codecReconfigurationState = 0;
            this.codecReinitializationState = 0;
            ++this.codecCounters.codecReleaseCount;
            try {
                this.codec.stop();
            }
            catch(Throwable throwable0) {
                try {
                    this.codec.release();
                }
                catch(Throwable throwable1) {
                    this.codec = null;
                    throw throwable1;
                }
                this.codec = null;
                throw throwable0;
            }
            try {
                this.codec.release();
            }
            catch(Throwable throwable2) {
                this.codec = null;
                throw throwable2;
            }
            this.codec = null;
            return;
        }
    }

    protected boolean shouldInitCodec() {
    }

    private boolean shouldWaitForKeys(boolean z) throws ExoPlaybackException {
    }
}

