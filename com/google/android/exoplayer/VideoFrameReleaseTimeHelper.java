package com.google.android.exoplayer;

import android.content.Context;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer.FrameCallback;
import android.view.Choreographer;

public final class VideoFrameReleaseTimeHelper {
    static final class VSyncSampler implements Handler.Callback, Choreographer.FrameCallback {
        private static final int CREATE_CHOREOGRAPHER;
        private static final VSyncSampler INSTANCE;
        private static final int MSG_ADD_OBSERVER;
        private static final int MSG_REMOVE_OBSERVER;
        private Choreographer choreographer;
        private final HandlerThread choreographerOwnerThread;
        private final Handler handler;
        private int observerCount;
        public volatile long sampledVsyncTimeNs;

        static {
        }

        public void addObserver() {
        }

        private void addObserverInternal() {
        }

        private void createChoreographerInstanceInternal() {
            this.choreographer = Choreographer.getInstance();
        }

        @Override  // android.view.Choreographer$FrameCallback
        public void doFrame(long v) {
            this.sampledVsyncTimeNs = v;
            this.choreographer.postFrameCallbackDelayed(this, 500L);
        }

        public static VSyncSampler getInstance() {
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
        }

        public void removeObserver() {
        }

        private void removeObserverInternal() {
            --this.observerCount;
            if(this.observerCount == 0) {
                this.choreographer.removeFrameCallback(this);
                this.sampledVsyncTimeNs = 0L;
            }
        }
    }

    private static final long CHOREOGRAPHER_SAMPLE_DELAY_MILLIS;
    private static final long MAX_ALLOWED_DRIFT_NS;
    private static final int MIN_FRAMES_FOR_ADJUSTMENT;
    private static final long VSYNC_OFFSET_PERCENTAGE;
    private long adjustedLastFrameTimeNs;
    private long frameCount;
    private boolean haveSync;
    private long lastFramePresentationTimeUs;
    private long pendingAdjustedFrameTimeNs;
    private long syncFramePresentationTimeNs;
    private long syncUnadjustedReleaseTimeNs;
    private final boolean useDefaultDisplayVsync;
    private final long vsyncDurationNs;
    private final long vsyncOffsetNs;
    private final VSyncSampler vsyncSampler;

    public VideoFrameReleaseTimeHelper() {
        this(-1.0f, false);
    }

    private VideoFrameReleaseTimeHelper(float f, boolean z) {
    }

    public VideoFrameReleaseTimeHelper(Context context0) {
        this(VideoFrameReleaseTimeHelper.getDefaultDisplayRefreshRate(context0), true);
    }

    public long adjustReleaseTime(long v, long v1) {
    }

    private static long closestVsync(long v, long v1, long v2) {
        long v3 = v1 + (v - v1) / v2 * v2;
        if(v <= v3) {
            long v4 = v3 - v2;
            return v3 - v < v - v4 ? v3 : v4;
        }
        long v5 = v3;
        v3 = v2 + v3;
        return v3 - v < v - v5 ? v3 : v5;
    }

    public void disable() {
    }

    public void enable() {
    }

    private static float getDefaultDisplayRefreshRate(Context context0) {
    }

    private boolean isDriftTooLarge(long v, long v1) {
    }

    protected void onSynced() {
    }
}

