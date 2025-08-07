package com.dji.industry.pilot.playback.ui.video.model;

import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import com.dji.industry.pilot.playback.data.model.Media;
import io.reactivex.disposables.Disposable;

public class LocalVideoPlayer implements VideoPlayer {
    private int aEC;
    private MediaPlayer cbV;
    private Disposable ffD;
    private PlayState gkF;
    private OnSeekCompleteListener gkt;
    private OnPreparedListener gku;
    private OnCompletionListener gkv;
    private OnCurrentPositionChangedListener gkw;
    private OnVideoSizeChangedListener gkx;
    private OnPlayStateChangedListener gky;

    private void Illllllll(Long long0) throws Exception {
        if(this.gkw != null && this.aEC != this.cbV.getCurrentPosition()) {
            this.aEC = this.cbV.getCurrentPosition();
            this.gkw.onCurrentPositionChanged(this, this.aEC);
        }
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void Wwwwwwww(Media media0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaPlayer mediaPlayer0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaPlayer mediaPlayer0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaPlayer mediaPlayer0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayState.STOPPED);
        OnCompletionListener videoPlayer$OnCompletionListener0 = this.gkv;
        if(videoPlayer$OnCompletionListener0 != null) {
            videoPlayer$OnCompletionListener0.onCompletion(this);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaPlayer mediaPlayer0, int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayState playState0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SurfaceTexture surfaceTexture0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBufferingListener videoPlayer$OnBufferingListener0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCachedPositionChangedListener videoPlayer$OnCachedPositionChangedListener0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCompletionListener videoPlayer$OnCompletionListener0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCurrentPositionChangedListener videoPlayer$OnCurrentPositionChangedListener0) {
        this.gkw = videoPlayer$OnCurrentPositionChangedListener0;
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnPlayStateChangedListener videoPlayer$OnPlayStateChangedListener0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnPreparedListener videoPlayer$OnPreparedListener0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnSeekCompleteListener videoPlayer$OnSeekCompleteListener0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnVideoSizeChangedListener videoPlayer$OnVideoSizeChangedListener0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public int getDuration() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public boolean isPlaying() {
    }

    public static void lambda$-IUmLq-vauoUT9HBrEE8l_LMqto(LocalVideoPlayer localVideoPlayer0, Long long0) {
    }

    public static void lambda$JSymbi84Qv2CNDZ9cXhZ7cV3z2A(LocalVideoPlayer localVideoPlayer0, MediaPlayer mediaPlayer0, int v, int v1) {
    }

    public static void lambda$RTsXKbTXHkU1RbOFumP1tJyzVDw(LocalVideoPlayer localVideoPlayer0, MediaPlayer mediaPlayer0) {
    }

    public static void lambda$UPc69IQdlz8qFy_fpt24U7Hvz_k(LocalVideoPlayer localVideoPlayer0, MediaPlayer mediaPlayer0) {
    }

    public static void lambda$ggsPL3jlA8c8THi4uQ6FiujJyq8(LocalVideoPlayer localVideoPlayer0, MediaPlayer mediaPlayer0) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void pause() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void prepare() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void release() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void s(int v, int v1) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void seekTo(int v) {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void start() {
    }

    private void startTimer() {
    }

    @Override  // com.dji.industry.pilot.playback.ui.video.model.VideoPlayer
    public void stop() {
    }

    private void stopTimer() {
    }
}

