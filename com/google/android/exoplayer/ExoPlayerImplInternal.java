package com.google.android.exoplayer;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.exoplayer.util.Util;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

final class ExoPlayerImplInternal implements Handler.Callback {
    private static final int IDLE_INTERVAL_MS;
    private static final int MSG_CUSTOM;
    private static final int MSG_DO_SOME_WORK;
    public static final int MSG_ERROR;
    private static final int MSG_INCREMENTAL_PREPARE;
    private static final int MSG_PREPARE;
    public static final int MSG_PREPARED;
    private static final int MSG_RELEASE;
    private static final int MSG_SEEK_TO;
    private static final int MSG_SET_PLAY_WHEN_READY;
    public static final int MSG_SET_PLAY_WHEN_READY_ACK;
    private static final int MSG_SET_RENDERER_SELECTED_TRACK;
    public static final int MSG_STATE_CHANGED;
    private static final int MSG_STOP;
    private static final int PREPARE_INTERVAL_MS;
    private static final int RENDERING_INTERVAL_MS;
    private static final String TAG;
    private volatile long bufferedPositionUs;
    private int customMessagesProcessed;
    private int customMessagesSent;
    private volatile long durationUs;
    private long elapsedRealtimeUs;
    private final List enabledRenderers;
    private final Handler eventHandler;
    private final Handler handler;
    private final HandlerThread internalPlaybackThread;
    private long lastSeekPositionMs;
    private final long minBufferUs;
    private final long minRebufferUs;
    private final AtomicInteger pendingSeekCount;
    private boolean playWhenReady;
    private volatile long positionUs;
    private boolean rebuffering;
    private boolean released;
    private MediaClock rendererMediaClock;
    private TrackRenderer rendererMediaClockSource;
    private TrackRenderer[] renderers;
    private final int[] selectedTrackIndices;
    private final StandaloneMediaClock standaloneMediaClock;
    private int state;
    private final MediaFormat[][] trackFormats;

    public ExoPlayerImplInternal(Handler handler0, boolean z, int[] arr_v, int v, int v1) {
    }

    public void blockingSendMessage(ExoPlayerComponent exoPlayer$ExoPlayerComponent0, int v, Object object0) {
    }

    private void doSomeWork() throws ExoPlaybackException {
    }

    private void enableRenderer(TrackRenderer trackRenderer0, int v, boolean z) throws ExoPlaybackException {
    }

    private void ensureDisabled(TrackRenderer trackRenderer0) throws ExoPlaybackException {
    }

    private void ensureStopped(TrackRenderer trackRenderer0) throws ExoPlaybackException {
        if(trackRenderer0.getState() == 3) {
            trackRenderer0.stop();
        }
    }

    public long getBufferedPosition() {
    }

    public long getCurrentPosition() {
    }

    public long getDuration() {
    }

    public Looper getPlaybackLooper() {
    }

    @Override  // android.os.Handler$Callback
    public boolean handleMessage(Message message0) {
        try {
            boolean z = false;
            switch(message0.what) {
                case 1: {
                    this.prepareInternal(((TrackRenderer[])message0.obj));
                    return true;
                }
                case 2: {
                    this.incrementalPrepareInternal();
                    return true;
                }
                case 3: {
                    if(message0.arg1 != 0) {
                        z = true;
                    }
                    this.setPlayWhenReadyInternal(z);
                    return true;
                }
                case 4: {
                    this.stopInternal();
                    return true;
                }
                case 5: {
                    this.releaseInternal();
                    return true;
                }
                case 6: {
                    this.seekToInternal(Util.getLong(message0.arg1, message0.arg2));
                    return true;
                }
                case 7: {
                    this.doSomeWork();
                    return true;
                }
                case 8: {
                    this.setRendererSelectedTrackInternal(message0.arg1, message0.arg2);
                    return true;
                }
                case 9: {
                    break;
                }
                default: {
                    return false;
                }
            }
            this.sendMessageInternal(message0.arg1, message0.obj);
        }
        catch(ExoPlaybackException exoPlaybackException0) {
            Log.e("ExoPlayerImplInternal", "Internal track renderer error.", exoPlaybackException0);
            this.eventHandler.obtainMessage(4, exoPlaybackException0).sendToTarget();
            this.stopInternal();
        }
        catch(RuntimeException runtimeException0) {
            Log.e("ExoPlayerImplInternal", "Internal runtime error.", runtimeException0);
            ExoPlaybackException exoPlaybackException1 = new ExoPlaybackException(runtimeException0, true);
            this.eventHandler.obtainMessage(4, exoPlaybackException1).sendToTarget();
            this.stopInternal();
        }
        return true;
    }

    private void incrementalPrepareInternal() throws ExoPlaybackException {
    }

    public void prepare(TrackRenderer[] arr_trackRenderer) {
    }

    private void prepareInternal(TrackRenderer[] arr_trackRenderer) throws ExoPlaybackException {
    }

    private void release(TrackRenderer trackRenderer0) {
    }

    public void release() {
    }

    private void releaseInternal() {
    }

    private boolean rendererReadyOrEnded(TrackRenderer trackRenderer0) {
    }

    private void resetInternal() {
    }

    private void scheduleNextOperation(int v, long v1, long v2) {
    }

    public void seekTo(long v) {
    }

    private void seekToInternal(long v) throws ExoPlaybackException {
        if(v != this.positionUs / 1000L) {
            try {
                this.rebuffering = false;
                this.positionUs = v * 1000L;
                this.standaloneMediaClock.stop();
                this.standaloneMediaClock.setPositionUs(this.positionUs);
                switch(this.state) {
                    case 1: 
                    case 2: {
                        goto label_22;
                    }
                    default: {
                        for(int v1 = 0; v1 < this.enabledRenderers.size(); ++v1) {
                            TrackRenderer trackRenderer0 = (TrackRenderer)this.enabledRenderers.get(v1);
                            this.ensureStopped(trackRenderer0);
                            trackRenderer0.seekTo(this.positionUs);
                        }
                        this.setState(3);
                        this.handler.sendEmptyMessage(7);
                    }
                }
            }
            catch(Throwable throwable0) {
                this.pendingSeekCount.decrementAndGet();
                throw throwable0;
            }
            this.pendingSeekCount.decrementAndGet();
            return;
        }
    label_22:
        this.pendingSeekCount.decrementAndGet();
    }

    public void sendMessage(ExoPlayerComponent exoPlayer$ExoPlayerComponent0, int v, Object object0) {
    }

    private void sendMessageInternal(int v, Object object0) throws ExoPlaybackException {
    }

    public void setPlayWhenReady(boolean z) {
    }

    private void setPlayWhenReadyInternal(boolean z) throws ExoPlaybackException {
    }

    public void setRendererSelectedTrack(int v, int v1) {
    }

    private void setRendererSelectedTrackInternal(int v, int v1) throws ExoPlaybackException {
        int v3;
        int[] arr_v = this.selectedTrackIndices;
        if(arr_v[v] == v1) {
            return;
        }
        arr_v[v] = v1;
        boolean z = true;
        switch(this.state) {
            case 1: 
            case 2: {
                return;
            }
            default: {
                TrackRenderer trackRenderer0 = this.renderers[v];
                int v2 = trackRenderer0.getState();
                switch(v2) {
                    case -1: 
                    case 0: {
                        return;
                    }
                    default: {
                        if(trackRenderer0.getTrackCount() != 0) {
                            switch(v2) {
                                case 2: 
                                case 3: {
                                    v3 = 1;
                                    break;
                                }
                                default: {
                                    v3 = 0;
                                }
                            }
                            int v4 = v1 < 0 || v1 >= this.trackFormats[v].length ? 0 : 1;
                            if(v3 != 0) {
                                if(v4 == 0 && trackRenderer0 == this.rendererMediaClockSource) {
                                    long v5 = this.rendererMediaClock.getPositionUs();
                                    this.standaloneMediaClock.setPositionUs(v5);
                                }
                                this.ensureDisabled(trackRenderer0);
                                this.enabledRenderers.remove(trackRenderer0);
                            }
                            if(v4 != 0) {
                                int v6 = !this.playWhenReady || this.state != 4 ? 0 : 1;
                                if(v3 != 0 || v6 == 0) {
                                    z = false;
                                }
                                this.enableRenderer(trackRenderer0, v1, z);
                                if(v6 != 0) {
                                    trackRenderer0.start();
                                }
                                this.handler.sendEmptyMessage(7);
                            }
                        }
                        return;
                    }
                }
            }
        }
    }

    private void setState(int v) {
        if(this.state != v) {
            this.state = v;
            this.eventHandler.obtainMessage(2, v, 0).sendToTarget();
        }
    }

    private void startRenderers() throws ExoPlaybackException {
    }

    public void stop() {
    }

    private void stopAndDisable(TrackRenderer trackRenderer0) {
    }

    private void stopInternal() {
    }

    private void stopRenderers() throws ExoPlaybackException {
        this.standaloneMediaClock.stop();
        for(int v = 0; v < this.enabledRenderers.size(); ++v) {
            this.ensureStopped(((TrackRenderer)this.enabledRenderers.get(v)));
        }
    }

    private void updatePositionUs() {
    }
}

