package com.google.android.exoplayer.audio;

import android.media.AudioTimestamp;
import android.media.MediaFormat;
import android.media.PlaybackParams;
import android.os.ConditionVariable;
import android.os.SystemClock;
import com.google.android.exoplayer.C;
import com.google.android.exoplayer.util.Assertions;
import com.google.android.exoplayer.util.Util;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;

public final class AudioTrack {
    static class AudioTrackUtil {
        protected android.media.AudioTrack audioTrack;
        private long endPlaybackHeadPosition;
        private long lastRawPlaybackHeadPosition;
        private boolean needsPassthroughWorkaround;
        private long passthroughWorkaroundPauseOffset;
        private long rawPlaybackHeadWrapCount;
        private int sampleRate;
        private long stopPlaybackHeadPosition;
        private long stopTimestampUs;

        private AudioTrackUtil() {
        }

        AudioTrackUtil(com.google.android.exoplayer.audio.AudioTrack.1 audioTrack$10) {
        }

        public long getPlaybackHeadPosition() {
        }

        public long getPlaybackHeadPositionUs() {
        }

        public float getPlaybackSpeed() {
        }

        public long getTimestampFramePosition() {
        }

        public long getTimestampNanoTime() {
        }

        public void handleEndOfStream(long v) {
            this.stopPlaybackHeadPosition = this.getPlaybackHeadPosition();
            this.stopTimestampUs = SystemClock.elapsedRealtime() * 1000L;
            this.endPlaybackHeadPosition = v;
            this.audioTrack.stop();
        }

        public void pause() {
        }

        public void reconfigure(android.media.AudioTrack audioTrack0, boolean z) {
            this.audioTrack = audioTrack0;
            this.needsPassthroughWorkaround = z;
            this.stopTimestampUs = -1L;
            this.lastRawPlaybackHeadPosition = 0L;
            this.rawPlaybackHeadWrapCount = 0L;
            this.passthroughWorkaroundPauseOffset = 0L;
            if(audioTrack0 != null) {
                this.sampleRate = audioTrack0.getSampleRate();
            }
        }

        public void setPlaybackParameters(PlaybackParams playbackParams0) {
        }

        public boolean updateTimestamp() {
        }
    }

    static class AudioTrackUtilV19 extends AudioTrackUtil {
        private final AudioTimestamp audioTimestamp;
        private long lastRawTimestampFramePosition;
        private long lastTimestampFramePosition;
        private long rawTimestampFramePositionWrapCount;

        @Override  // com.google.android.exoplayer.audio.AudioTrack$AudioTrackUtil
        public long getTimestampFramePosition() {
        }

        @Override  // com.google.android.exoplayer.audio.AudioTrack$AudioTrackUtil
        public long getTimestampNanoTime() {
        }

        @Override  // com.google.android.exoplayer.audio.AudioTrack$AudioTrackUtil
        public void reconfigure(android.media.AudioTrack audioTrack0, boolean z) {
        }

        @Override  // com.google.android.exoplayer.audio.AudioTrack$AudioTrackUtil
        public boolean updateTimestamp() {
        }
    }

    static class AudioTrackUtilV23 extends AudioTrackUtilV19 {
        private PlaybackParams playbackParams;
        private float playbackSpeed;

        @Override  // com.google.android.exoplayer.audio.AudioTrack$AudioTrackUtil
        public float getPlaybackSpeed() {
        }

        private void maybeApplyPlaybackParams() {
        }

        @Override  // com.google.android.exoplayer.audio.AudioTrack$AudioTrackUtilV19
        public void reconfigure(android.media.AudioTrack audioTrack0, boolean z) {
            super.reconfigure(audioTrack0, z);
            this.maybeApplyPlaybackParams();
        }

        @Override  // com.google.android.exoplayer.audio.AudioTrack$AudioTrackUtil
        public void setPlaybackParameters(PlaybackParams playbackParams0) {
        }
    }

    public static final class InitializationException extends Exception {
        public final int audioTrackState;

        public InitializationException(int v, int v1, int v2, int v3) {
        }
    }

    public static final class InvalidAudioTrackTimestampException extends RuntimeException {
        public InvalidAudioTrackTimestampException(String s) {
        }
    }

    public static final class WriteException extends Exception {
        public final int errorCode;

        public WriteException(int v) {
        }
    }

    private static final int BUFFER_MULTIPLICATION_FACTOR;
    public static final long CURRENT_POSITION_NOT_SET;
    private static final long MAX_AUDIO_TIMESTAMP_OFFSET_US;
    private static final long MAX_BUFFER_DURATION_US;
    private static final long MAX_LATENCY_US;
    private static final int MAX_PLAYHEAD_OFFSET_COUNT;
    private static final long MIN_BUFFER_DURATION_US;
    private static final int MIN_PLAYHEAD_OFFSET_SAMPLE_INTERVAL_US;
    private static final int MIN_TIMESTAMP_SAMPLE_INTERVAL_US;
    private static final long PASSTHROUGH_BUFFER_DURATION_US;
    public static final int RESULT_BUFFER_CONSUMED;
    public static final int RESULT_POSITION_DISCONTINUITY;
    public static final int SESSION_ID_NOT_SET;
    private static final int START_IN_SYNC;
    private static final int START_NEED_SYNC;
    private static final int START_NOT_SET;
    private static final String TAG;
    private final AudioCapabilities audioCapabilities;
    private boolean audioTimestampSet;
    private android.media.AudioTrack audioTrack;
    private final AudioTrackUtil audioTrackUtil;
    private int bufferBytesRemaining;
    private int bufferSize;
    private long bufferSizeUs;
    private int channelConfig;
    public static boolean enablePreV21AudioSessionWorkaround;
    private int encoding;
    public static boolean failOnSpuriousAudioTimestamp;
    private int framesPerEncodedSample;
    private Method getLatencyMethod;
    private android.media.AudioTrack keepSessionIdAudioTrack;
    private long lastPlayheadSampleTimeUs;
    private long lastTimestampSampleTimeUs;
    private long latencyUs;
    private int nextPlayheadOffsetIndex;
    private boolean passthrough;
    private int pcmFrameSize;
    private int playheadOffsetCount;
    private final long[] playheadOffsets;
    private final ConditionVariable releasingConditionVariable;
    private long resumeSystemTimeUs;
    private int sampleRate;
    private long smoothedPlayheadOffsetUs;
    private int startMediaTimeState;
    private long startMediaTimeUs;
    private final int streamType;
    private long submittedEncodedFrames;
    private long submittedPcmBytes;
    private byte[] temporaryBuffer;
    private int temporaryBufferOffset;
    private float volume;

    static {
    }

    public AudioTrack() {
        this(null, 3);
    }

    public AudioTrack(AudioCapabilities audioCapabilities0, int v) {
        this.audioCapabilities = audioCapabilities0;
        this.streamType = v;
        this.releasingConditionVariable = new ConditionVariable(true);
        if(Util.SDK_INT >= 18) {
            try {
                this.getLatencyMethod = android.media.AudioTrack.class.getMethod("getLatency", ((Class[])0));
            }
            catch(NoSuchMethodException unused_ex) {
            }
        }
        if(Util.SDK_INT >= 23) {
            this.audioTrackUtil = new AudioTrackUtilV23();
        }
        else if(Util.SDK_INT >= 19) {
            this.audioTrackUtil = new AudioTrackUtilV19();
        }
        else {
            this.audioTrackUtil = new AudioTrackUtil(null);
        }
        this.playheadOffsets = new long[10];
        this.volume = 1.0f;
        this.startMediaTimeState = 0;
    }

    static ConditionVariable access$100(AudioTrack audioTrack0) {
    }

    private void checkAudioTrackInitialized() throws InitializationException {
    }

    public void configure(MediaFormat mediaFormat0, boolean z) {
        this.configure(mediaFormat0, z, 0);
    }

    public void configure(MediaFormat mediaFormat0, boolean z, int v) {
        int v2;
        int v1 = mediaFormat0.getInteger("channel-count");
        switch(v1) {
            case 1: {
                v2 = 4;
                break;
            }
            case 2: {
                v2 = 12;
                break;
            }
            case 3: {
                v2 = 28;
                break;
            }
            case 4: {
                v2 = 204;
                break;
            }
            case 5: {
                v2 = 220;
                break;
            }
            case 6: {
                v2 = 0xFC;
                break;
            }
            case 7: {
                v2 = 0x4FC;
                break;
            }
            case 8: {
                v2 = C.CHANNEL_OUT_7POINT1_SURROUND;
                break;
            }
            default: {
                throw new IllegalArgumentException("Unsupported channel count: " + v1);
            }
        }
        int v3 = mediaFormat0.getInteger("sample-rate");
        int v4 = z ? AudioTrack.getEncodingForMimeType(mediaFormat0.getString("mime")) : 2;
        if((this.isInitialized()) && this.sampleRate == v3 && this.channelConfig == v2 && this.encoding == v4) {
            return;
        }
        this.reset();
        this.encoding = v4;
        this.passthrough = z;
        this.sampleRate = v3;
        this.channelConfig = v2;
        this.pcmFrameSize = v1 * 2;
        if(v != 0) {
            this.bufferSize = v;
        }
        else if(z) {
            switch(v4) {
                case 5: 
                case 6: {
                    this.bufferSize = 0x5000;
                    break;
                }
                default: {
                    this.bufferSize = 0xC000;
                }
            }
        }
        else {
            int v5 = android.media.AudioTrack.getMinBufferSize(v3, v2, v4);
            Assertions.checkState(v5 != -2);
            int v6 = this.pcmFrameSize * ((int)this.durationUsToFrames(250000L));
            int v7 = (int)Math.max(v5, this.durationUsToFrames(750000L) * ((long)this.pcmFrameSize));
            if(v5 * 4 < v6) {
                v7 = v6;
            }
            else if(v5 * 4 <= v7) {
                v7 = v5 * 4;
            }
            this.bufferSize = v7;
        }
        this.bufferSizeUs = z ? -1L : this.framesToDurationUs(this.pcmBytesToFrames(((long)this.bufferSize)));
    }

    private long durationUsToFrames(long v) {
    }

    private long framesToDurationUs(long v) {
    }

    public int getBufferSize() {
        return this.bufferSize;
    }

    public long getBufferSizeUs() {
    }

    public long getCurrentPositionUs(boolean z) {
        long v2;
        long v1;
        if(!this.hasCurrentPositionUs()) {
            return 0x8000000000000000L;
        }
        if(this.audioTrack.getPlayState() == 3) {
            this.maybeSampleSyncParams();
        }
        long v = System.nanoTime() / 1000L;
        if(this.audioTimestampSet) {
            float f = (float)(v - this.audioTrackUtil.getTimestampNanoTime() / 1000L);
            return this.framesToDurationUs(this.audioTrackUtil.getTimestampFramePosition() + this.durationUsToFrames(((long)(f * this.audioTrackUtil.getPlaybackSpeed())))) + this.startMediaTimeUs;
        }
        v1 = this.playheadOffsetCount == 0 ? this.audioTrackUtil.getPlaybackHeadPositionUs() : v + this.smoothedPlayheadOffsetUs;
        v2 = this.startMediaTimeUs;
        long v3 = v1 + v2;
        return z ? v3 : v3 - this.latencyUs;
    }

    private static int getEncodingForMimeType(String s) {
    }

    private static int getFramesPerEncodedSample(int v, ByteBuffer byteBuffer0) {
    }

    private long getSubmittedFrames() {
        return this.passthrough ? this.submittedEncodedFrames : this.pcmBytesToFrames(this.submittedPcmBytes);
    }

    public int handleBuffer(ByteBuffer byteBuffer0, int v, int v1, long v2) throws WriteException {
    }

    public void handleDiscontinuity() {
        if(this.startMediaTimeState == 1) {
            this.startMediaTimeState = 2;
        }
    }

    public void handleEndOfStream() {
    }

    private boolean hasCurrentPositionUs() {
    }

    public boolean hasPendingData() {
    }

    public int initialize() throws InitializationException {
    }

    public int initialize(int v) throws InitializationException {
    }

    public boolean isInitialized() {
    }

    public boolean isPassthroughSupported(String s) {
    }

    private void maybeSampleSyncParams() {
    }

    private boolean needsPassthroughWorkarounds() {
    }

    private boolean overrideHasPendingData() {
    }

    public void pause() {
        if(this.isInitialized()) {
            this.resetSyncParams();
            this.audioTrackUtil.pause();
        }
    }

    private long pcmBytesToFrames(long v) {
        return v / ((long)this.pcmFrameSize);
    }

    public void play() {
    }

    public void release() {
    }

    private void releaseKeepSessionIdAudioTrack() {

        class com.google.android.exoplayer.audio.AudioTrack.2 extends Thread {
            final android.media.AudioTrack val$toRelease;

            com.google.android.exoplayer.audio.AudioTrack.2(AudioTrack audioTrack0, android.media.AudioTrack audioTrack1) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void reset() {
        if(this.isInitialized()) {
            this.submittedPcmBytes = 0L;
            this.submittedEncodedFrames = 0L;
            this.framesPerEncodedSample = 0;
            this.bufferBytesRemaining = 0;
            this.startMediaTimeState = 0;
            this.latencyUs = 0L;
            this.resetSyncParams();
            if(this.audioTrack.getPlayState() == 3) {
                this.audioTrack.pause();
            }
            android.media.AudioTrack audioTrack0 = this.audioTrack;
            this.audioTrack = null;
            this.audioTrackUtil.reconfigure(null, false);
            this.releasingConditionVariable.close();
            new Thread(audioTrack0) {
                final android.media.AudioTrack val$toRelease;

                @Override
                public void run() {
                }
            }.start();
        }
    }

    private void resetSyncParams() {
    }

    private void setAudioTrackVolume() {
    }

    private static void setAudioTrackVolumeV21(android.media.AudioTrack audioTrack0, float f) {
    }

    private static void setAudioTrackVolumeV3(android.media.AudioTrack audioTrack0, float f) {
    }

    public void setPlaybackParams(PlaybackParams playbackParams0) {
    }

    public void setVolume(float f) {
    }

    private static int writeNonBlockingV21(android.media.AudioTrack audioTrack0, ByteBuffer byteBuffer0, int v) {
    }
}

