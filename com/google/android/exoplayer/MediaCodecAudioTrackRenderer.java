package com.google.android.exoplayer;

import android.media.MediaCodec.BufferInfo;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import com.google.android.exoplayer.audio.AudioCapabilities;
import com.google.android.exoplayer.audio.AudioTrack.InitializationException;
import com.google.android.exoplayer.audio.AudioTrack.WriteException;
import com.google.android.exoplayer.audio.AudioTrack;
import com.google.android.exoplayer.drm.DrmSessionManager;
import java.nio.ByteBuffer;

public class MediaCodecAudioTrackRenderer extends MediaCodecTrackRenderer implements MediaClock {
    public interface EventListener extends com.google.android.exoplayer.MediaCodecTrackRenderer.EventListener {
        void onAudioTrackInitializationError(InitializationException arg1);

        void onAudioTrackUnderrun(int arg1, long arg2, long arg3);

        void onAudioTrackWriteError(WriteException arg1);
    }

    public static final int MSG_SET_PLAYBACK_PARAMS;
    public static final int MSG_SET_VOLUME;
    private boolean allowPositionDiscontinuity;
    private int audioSessionId;
    private final AudioTrack audioTrack;
    private boolean audioTrackHasData;
    private long currentPositionUs;
    private final EventListener eventListener;
    private long lastFeedElapsedRealtimeMs;
    private boolean passthroughEnabled;
    private MediaFormat passthroughMediaFormat;

    public MediaCodecAudioTrackRenderer(SampleSource sampleSource0, MediaCodecSelector mediaCodecSelector0) {
    }

    public MediaCodecAudioTrackRenderer(SampleSource sampleSource0, MediaCodecSelector mediaCodecSelector0, Handler handler0, EventListener mediaCodecAudioTrackRenderer$EventListener0) {
        this(sampleSource0, mediaCodecSelector0, null, true, handler0, mediaCodecAudioTrackRenderer$EventListener0);
    }

    public MediaCodecAudioTrackRenderer(SampleSource sampleSource0, MediaCodecSelector mediaCodecSelector0, DrmSessionManager drmSessionManager0, boolean z) {
    }

    public MediaCodecAudioTrackRenderer(SampleSource sampleSource0, MediaCodecSelector mediaCodecSelector0, DrmSessionManager drmSessionManager0, boolean z, Handler handler0, EventListener mediaCodecAudioTrackRenderer$EventListener0) {
    }

    public MediaCodecAudioTrackRenderer(SampleSource sampleSource0, MediaCodecSelector mediaCodecSelector0, DrmSessionManager drmSessionManager0, boolean z, Handler handler0, EventListener mediaCodecAudioTrackRenderer$EventListener0, AudioCapabilities audioCapabilities0, int v) {
        this(new SampleSource[]{sampleSource0}, mediaCodecSelector0, drmSessionManager0, z, handler0, mediaCodecAudioTrackRenderer$EventListener0, audioCapabilities0, v);
    }

    public MediaCodecAudioTrackRenderer(SampleSource[] arr_sampleSource, MediaCodecSelector mediaCodecSelector0, DrmSessionManager drmSessionManager0, boolean z, Handler handler0, EventListener mediaCodecAudioTrackRenderer$EventListener0, AudioCapabilities audioCapabilities0, int v) {
    }

    static EventListener access$000(MediaCodecAudioTrackRenderer mediaCodecAudioTrackRenderer0) {
    }

    protected boolean allowPassthrough(String s) {
    }

    @Override  // com.google.android.exoplayer.MediaCodecTrackRenderer
    protected void configureCodec(MediaCodec mediaCodec0, boolean z, MediaFormat mediaFormat0, MediaCrypto mediaCrypto0) {
        String s = mediaFormat0.getString("mime");
        if(this.passthroughEnabled) {
            mediaFormat0.setString("mime", "audio/raw");
            mediaCodec0.configure(mediaFormat0, null, mediaCrypto0, 0);
            mediaFormat0.setString("mime", s);
            this.passthroughMediaFormat = mediaFormat0;
            return;
        }
        mediaCodec0.configure(mediaFormat0, null, mediaCrypto0, 0);
        this.passthroughMediaFormat = null;
    }

    @Override  // com.google.android.exoplayer.MediaCodecTrackRenderer
    protected DecoderInfo getDecoderInfo(MediaCodecSelector mediaCodecSelector0, String s, boolean z) throws DecoderQueryException {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    protected MediaClock getMediaClock() {
    }

    @Override  // com.google.android.exoplayer.MediaClock
    public long getPositionUs() {
    }

    protected void handleAudioTrackDiscontinuity() {
    }

    @Override  // com.google.android.exoplayer.TrackRenderer
    public void handleMessage(int v, Object object0) throws ExoPlaybackException {
    }

    @Override  // com.google.android.exoplayer.MediaCodecTrackRenderer
    protected boolean handlesTrack(MediaCodecSelector mediaCodecSelector0, com.google.android.exoplayer.MediaFormat mediaFormat0) throws DecoderQueryException {
    }

    @Override  // com.google.android.exoplayer.MediaCodecTrackRenderer
    protected boolean isEnded() {
    }

    @Override  // com.google.android.exoplayer.MediaCodecTrackRenderer
    protected boolean isReady() {
    }

    private void notifyAudioTrackInitializationError(InitializationException audioTrack$InitializationException0) {

        class com.google.android.exoplayer.MediaCodecAudioTrackRenderer.1 implements Runnable {
            final InitializationException val$e;

            com.google.android.exoplayer.MediaCodecAudioTrackRenderer.1(MediaCodecAudioTrackRenderer mediaCodecAudioTrackRenderer0, InitializationException audioTrack$InitializationException0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void notifyAudioTrackUnderrun(int v, long v1, long v2) {

        class com.google.android.exoplayer.MediaCodecAudioTrackRenderer.3 implements Runnable {
            final int val$bufferSize;
            final long val$bufferSizeMs;
            final long val$elapsedSinceLastFeedMs;

            com.google.android.exoplayer.MediaCodecAudioTrackRenderer.3(MediaCodecAudioTrackRenderer mediaCodecAudioTrackRenderer0, int v, long v1, long v2) {
            }

            @Override
            public void run() {
                MediaCodecAudioTrackRenderer.access$000(MediaCodecAudioTrackRenderer.this).onAudioTrackUnderrun(this.val$bufferSize, this.val$bufferSizeMs, this.val$elapsedSinceLastFeedMs);
            }
        }

    }

    private void notifyAudioTrackWriteError(WriteException audioTrack$WriteException0) {

        class com.google.android.exoplayer.MediaCodecAudioTrackRenderer.2 implements Runnable {
            final WriteException val$e;

            com.google.android.exoplayer.MediaCodecAudioTrackRenderer.2(MediaCodecAudioTrackRenderer mediaCodecAudioTrackRenderer0, WriteException audioTrack$WriteException0) {
            }

            @Override
            public void run() {
            }
        }

    }

    protected void onAudioSessionId(int v) {
    }

    @Override  // com.google.android.exoplayer.MediaCodecTrackRenderer
    protected void onDisabled() throws ExoPlaybackException {
    }

    @Override  // com.google.android.exoplayer.MediaCodecTrackRenderer
    protected void onDiscontinuity(long v) throws ExoPlaybackException {
    }

    @Override  // com.google.android.exoplayer.MediaCodecTrackRenderer
    protected void onOutputFormatChanged(MediaFormat mediaFormat0) {
    }

    @Override  // com.google.android.exoplayer.MediaCodecTrackRenderer
    protected void onOutputStreamEnded() {
    }

    @Override  // com.google.android.exoplayer.MediaCodecTrackRenderer
    protected void onStarted() {
    }

    @Override  // com.google.android.exoplayer.MediaCodecTrackRenderer
    protected void onStopped() {
    }

    @Override  // com.google.android.exoplayer.MediaCodecTrackRenderer
    protected boolean processOutputBuffer(long v, long v1, MediaCodec mediaCodec0, ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v2, boolean z) throws ExoPlaybackException {
    }
}

