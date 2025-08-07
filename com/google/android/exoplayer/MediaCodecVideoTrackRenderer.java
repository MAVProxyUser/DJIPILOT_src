package com.google.android.exoplayer;

import android.content.Context;
import android.media.MediaCodec.BufferInfo;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;
import com.google.android.exoplayer.drm.DrmSessionManager;
import com.google.android.exoplayer.util.Util;
import java.nio.ByteBuffer;

public class MediaCodecVideoTrackRenderer extends MediaCodecTrackRenderer {
    public interface EventListener extends com.google.android.exoplayer.MediaCodecTrackRenderer.EventListener {
        void onDrawnToSurface(Surface arg1);

        void onDroppedFrames(int arg1, long arg2);

        void onVideoSizeChanged(int arg1, int arg2, int arg3, float arg4);
    }

    private static final String KEY_CROP_BOTTOM;
    private static final String KEY_CROP_LEFT;
    private static final String KEY_CROP_RIGHT;
    private static final String KEY_CROP_TOP;
    public static final int MSG_SET_SURFACE;
    private final long allowedJoiningTimeUs;
    private int consecutiveDroppedFrameCount;
    private int currentHeight;
    private float currentPixelWidthHeightRatio;
    private int currentUnappliedRotationDegrees;
    private int currentWidth;
    private long droppedFrameAccumulationStartTimeMs;
    private int droppedFrameCount;
    private final EventListener eventListener;
    private final VideoFrameReleaseTimeHelper frameReleaseTimeHelper;
    private long joiningDeadlineUs;
    private int lastReportedHeight;
    private float lastReportedPixelWidthHeightRatio;
    private int lastReportedUnappliedRotationDegrees;
    private int lastReportedWidth;
    private final int maxDroppedFrameCountToNotify;
    private float pendingPixelWidthHeightRatio;
    private int pendingRotationDegrees;
    private boolean renderedFirstFrame;
    private boolean reportedDrawnToSurface;
    private Surface surface;
    private final int videoScalingMode;

    public MediaCodecVideoTrackRenderer(Context context0, SampleSource sampleSource0, MediaCodecSelector mediaCodecSelector0, int v) {
    }

    public MediaCodecVideoTrackRenderer(Context context0, SampleSource sampleSource0, MediaCodecSelector mediaCodecSelector0, int v, long v1) {
    }

    public MediaCodecVideoTrackRenderer(Context context0, SampleSource sampleSource0, MediaCodecSelector mediaCodecSelector0, int v, long v1, Handler handler0, EventListener mediaCodecVideoTrackRenderer$EventListener0, int v2) {
    }

    public MediaCodecVideoTrackRenderer(Context context0, SampleSource sampleSource0, MediaCodecSelector mediaCodecSelector0, int v, long v1, DrmSessionManager drmSessionManager0, boolean z, Handler handler0, EventListener mediaCodecVideoTrackRenderer$EventListener0, int v2) {
        super(sampleSource0, mediaCodecSelector0, drmSessionManager0, z, handler0, mediaCodecVideoTrackRenderer$EventListener0);
        this.frameReleaseTimeHelper = new VideoFrameReleaseTimeHelper(context0);
        this.videoScalingMode = v;
        this.allowedJoiningTimeUs = 1000L * v1;
        this.eventListener = mediaCodecVideoTrackRenderer$EventListener0;
        this.maxDroppedFrameCountToNotify = v2;
        this.joiningDeadlineUs = -1L;
        this.currentWidth = -1;
        this.currentHeight = -1;
        this.currentPixelWidthHeightRatio = -1.0f;
        this.pendingPixelWidthHeightRatio = -1.0f;
        this.lastReportedWidth = -1;
        this.lastReportedHeight = -1;
        this.lastReportedPixelWidthHeightRatio = -1.0f;
    }

    static EventListener access$000(MediaCodecVideoTrackRenderer mediaCodecVideoTrackRenderer0) {
    }

    @Override  // com.google.android.exoplayer.MediaCodecTrackRenderer
    protected boolean canReconfigureCodec(MediaCodec mediaCodec0, boolean z, MediaFormat mediaFormat0, MediaFormat mediaFormat1) {
    }

    @Override  // com.google.android.exoplayer.MediaCodecTrackRenderer
    protected void configureCodec(MediaCodec mediaCodec0, boolean z, android.media.MediaFormat mediaFormat0, MediaCrypto mediaCrypto0) {
    }

    protected void dropOutputBuffer(MediaCodec mediaCodec0, int v) {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    public void handleMessage(int v, Object object0) throws ExoPlaybackException {
    }

    @Override  // com.google.android.exoplayer.MediaCodecTrackRenderer
    protected boolean handlesTrack(MediaCodecSelector mediaCodecSelector0, MediaFormat mediaFormat0) throws DecoderQueryException {
    }

    protected final boolean haveRenderedFirstFrame() {
    }

    @Override  // com.google.android.exoplayer.MediaCodecTrackRenderer
    protected boolean isReady() {
        if((super.isReady()) && ((this.renderedFirstFrame) || !this.codecInitialized() || this.getSourceState() == 2)) {
            this.joiningDeadlineUs = -1L;
            return true;
        }
        if(this.joiningDeadlineUs == -1L) {
            return false;
        }
        if(SystemClock.elapsedRealtime() * 1000L < this.joiningDeadlineUs) {
            return true;
        }
        this.joiningDeadlineUs = -1L;
        return false;
    }

    private void maybeNotifyDrawnToSurface() {

        class com.google.android.exoplayer.MediaCodecVideoTrackRenderer.2 implements Runnable {
            final Surface val$surface;

            com.google.android.exoplayer.MediaCodecVideoTrackRenderer.2(MediaCodecVideoTrackRenderer mediaCodecVideoTrackRenderer0, Surface surface0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void maybeNotifyDroppedFrameCount() {

        class com.google.android.exoplayer.MediaCodecVideoTrackRenderer.3 implements Runnable {
            final int val$countToNotify;
            final long val$elapsedToNotify;

            com.google.android.exoplayer.MediaCodecVideoTrackRenderer.3(MediaCodecVideoTrackRenderer mediaCodecVideoTrackRenderer0, int v, long v1) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void maybeNotifyVideoSizeChanged() {
        if(this.eventHandler != null && this.eventListener != null) {
            if(this.lastReportedWidth == this.currentWidth && this.lastReportedHeight == this.currentHeight && this.lastReportedUnappliedRotationDegrees == this.currentUnappliedRotationDegrees && this.lastReportedPixelWidthHeightRatio == this.currentPixelWidthHeightRatio) {
                return;
            }
            int v = this.currentWidth;
            int v1 = this.currentHeight;
            int v2 = this.currentUnappliedRotationDegrees;
            float f = this.currentPixelWidthHeightRatio;
            this.eventHandler.post(new Runnable(v, v1, v2, f) {
                final int val$currentHeight;
                final float val$currentPixelWidthHeightRatio;
                final int val$currentUnappliedRotationDegrees;
                final int val$currentWidth;

                @Override
                public void run() {
                }
            });
            this.lastReportedWidth = v;
            this.lastReportedHeight = v1;
            this.lastReportedUnappliedRotationDegrees = v2;
            this.lastReportedPixelWidthHeightRatio = f;
        }
    }

    private void maybeSetMaxInputSize(android.media.MediaFormat mediaFormat0, boolean z) {
    }

    @Override  // com.google.android.exoplayer.MediaCodecTrackRenderer
    protected void onDisabled() throws ExoPlaybackException {
    }

    @Override  // com.google.android.exoplayer.MediaCodecTrackRenderer
    protected void onDiscontinuity(long v) throws ExoPlaybackException {
    }

    @Override  // com.google.android.exoplayer.SampleSourceTrackRenderer
    protected void onEnabled(int v, long v1, boolean z) throws ExoPlaybackException {
        super.onEnabled(v, v1, z);
        if((z) && this.allowedJoiningTimeUs > 0L) {
            this.joiningDeadlineUs = SystemClock.elapsedRealtime() * 1000L + this.allowedJoiningTimeUs;
        }
        this.frameReleaseTimeHelper.enable();
    }

    @Override  // com.google.android.exoplayer.MediaCodecTrackRenderer
    protected void onInputFormatChanged(MediaFormatHolder mediaFormatHolder0) throws ExoPlaybackException {
        super.onInputFormatChanged(mediaFormatHolder0);
        this.pendingPixelWidthHeightRatio = mediaFormatHolder0.format.pixelWidthHeightRatio == -1.0f ? 1.0f : mediaFormatHolder0.format.pixelWidthHeightRatio;
        this.pendingRotationDegrees = mediaFormatHolder0.format.rotationDegrees == -1 ? 0 : mediaFormatHolder0.format.rotationDegrees;
    }

    @Override  // com.google.android.exoplayer.MediaCodecTrackRenderer
    protected void onOutputFormatChanged(android.media.MediaFormat mediaFormat0) {
    }

    @Override  // com.google.android.exoplayer.MediaCodecTrackRenderer
    protected void onStarted() {
    }

    @Override  // com.google.android.exoplayer.MediaCodecTrackRenderer
    protected void onStopped() {
    }

    @Override  // com.google.android.exoplayer.MediaCodecTrackRenderer
    protected boolean processOutputBuffer(long v, long v1, MediaCodec mediaCodec0, ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v2, boolean z) {
        if(z) {
            this.skipOutputBuffer(mediaCodec0, v2);
            this.consecutiveDroppedFrameCount = 0;
            return true;
        }
        if(!this.renderedFirstFrame) {
            if(Util.SDK_INT >= 21) {
                this.renderOutputBufferV21(mediaCodec0, v2, System.nanoTime());
            }
            else {
                this.renderOutputBuffer(mediaCodec0, v2);
            }
            this.consecutiveDroppedFrameCount = 0;
            return true;
        }
        if(this.getState() != 3) {
            return false;
        }
        long v3 = SystemClock.elapsedRealtime() * 1000L - v1;
        long v4 = System.nanoTime();
        long v5 = this.frameReleaseTimeHelper.adjustReleaseTime(mediaCodec$BufferInfo0.presentationTimeUs, (mediaCodec$BufferInfo0.presentationTimeUs - v - v3) * 1000L + v4);
        long v6 = (v5 - v4) / 1000L;
        if(v6 < -30000L) {
            this.dropOutputBuffer(mediaCodec0, v2);
            return true;
        }
        if(Util.SDK_INT >= 21) {
            if(v6 < 50000L) {
                this.renderOutputBufferV21(mediaCodec0, v2, v5);
                this.consecutiveDroppedFrameCount = 0;
                return true;
            }
        }
        else if(v6 < 30000L) {
            if(v6 > 11000L) {
                try {
                    Thread.sleep((v6 - 10000L) / 1000L);
                }
                catch(InterruptedException unused_ex) {
                    Thread.currentThread().interrupt();
                }
            }
            this.renderOutputBuffer(mediaCodec0, v2);
            this.consecutiveDroppedFrameCount = 0;
            return true;
        }
        return false;
    }

    protected void renderOutputBuffer(MediaCodec mediaCodec0, int v) {
    }

    protected void renderOutputBufferV21(MediaCodec mediaCodec0, int v, long v1) {
    }

    private void setSurface(Surface surface0) throws ExoPlaybackException {
    }

    @Override  // com.google.android.exoplayer.MediaCodecTrackRenderer
    protected boolean shouldInitCodec() {
    }

    protected void skipOutputBuffer(MediaCodec mediaCodec0, int v) {
    }
}

