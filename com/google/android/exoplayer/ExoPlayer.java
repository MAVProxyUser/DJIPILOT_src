package com.google.android.exoplayer;

import android.os.Looper;

public interface ExoPlayer {
    public interface ExoPlayerComponent {
        void handleMessage(int arg1, Object arg2) throws ExoPlaybackException;
    }

    public static final class Factory {
        public static final int DEFAULT_MIN_BUFFER_MS;
        public static final int DEFAULT_MIN_REBUFFER_MS;

        public static ExoPlayer newInstance(int v) {
        }

        public static ExoPlayer newInstance(int v, int v1, int v2) {
        }
    }

    public interface Listener {
        void onPlayWhenReadyCommitted();

        void onPlayerError(ExoPlaybackException arg1);

        void onPlayerStateChanged(boolean arg1, int arg2);
    }

    public static final int STATE_BUFFERING;
    public static final int STATE_ENDED;
    public static final int STATE_IDLE;
    public static final int STATE_PREPARING;
    public static final int STATE_READY;
    public static final int TRACK_DEFAULT;
    public static final int TRACK_DISABLED;
    public static final long UNKNOWN_TIME;

    void addListener(Listener arg1);

    void blockingSendMessage(ExoPlayerComponent arg1, int arg2, Object arg3);

    int getBufferedPercentage();

    long getBufferedPosition();

    long getCurrentPosition();

    long getDuration();

    boolean getPlayWhenReady();

    Looper getPlaybackLooper();

    int getPlaybackState();

    int getSelectedTrack(int arg1);

    int getTrackCount(int arg1);

    MediaFormat getTrackFormat(int arg1, int arg2);

    boolean isPlayWhenReadyCommitted();

    void prepare(TrackRenderer[] arg1);

    void release();

    void removeListener(Listener arg1);

    void seekTo(long arg1);

    void sendMessage(ExoPlayerComponent arg1, int arg2, Object arg3);

    void setPlayWhenReady(boolean arg1);

    void setSelectedTrack(int arg1, int arg2);

    void stop();
}

