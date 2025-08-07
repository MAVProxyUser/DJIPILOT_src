package com.dji.industry.pilot.playback.ui.video.model;

import android.graphics.SurfaceTexture;
import com.dji.industry.pilot.playback.data.model.Media;

public interface VideoPlayer {
    public interface OnBufferingListener {
        void onBuffering(VideoPlayer arg1, boolean arg2, int arg3);
    }

    public interface OnCachedPositionChangedListener {
        void onCachedPositionChanged(VideoPlayer arg1, int arg2);
    }

    public interface OnCompletionListener {
        void onCompletion(VideoPlayer arg1);
    }

    public interface OnCurrentPositionChangedListener {
        void onCurrentPositionChanged(VideoPlayer arg1, int arg2);
    }

    public interface OnPlayStateChangedListener {
        void onPlayStateChanged(VideoPlayer arg1, PlayState arg2);
    }

    public interface OnPreparedListener {
        void onPrepared(VideoPlayer arg1);
    }

    public interface OnSeekCompleteListener {
        void onSeekComplete(VideoPlayer arg1);
    }

    public interface OnVideoSizeChangedListener {
        void onVideoSizeChanged(VideoPlayer arg1, int arg2, int arg3);
    }

    void Wwwwwwww(Media arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SurfaceTexture arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBufferingListener arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCachedPositionChangedListener arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCompletionListener arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCurrentPositionChangedListener arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnPlayStateChangedListener arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnPreparedListener arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnSeekCompleteListener arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnVideoSizeChangedListener arg1);

    int getDuration();

    boolean isPlaying();

    void pause();

    void prepare();

    void release();

    void s(int arg1, int arg2);

    void seekTo(int arg1);

    void start();

    void stop();
}

