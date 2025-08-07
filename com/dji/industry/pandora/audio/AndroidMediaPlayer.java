package com.dji.industry.pandora.audio;

import android.media.MediaPlayer;

public class AndroidMediaPlayer extends AudioPlayer {
    private MediaPlayer cbV;

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaPlayer mediaPlayer0) {
    }

    @Override  // com.dji.industry.pandora.audio.AudioPlayer
    public boolean isPlaying() {
    }

    public static void lambda$LjUCKSJCnmgsafEK5Uu8xD6752o(AndroidMediaPlayer androidMediaPlayer0, MediaPlayer mediaPlayer0) {
    }

    @Override  // com.dji.industry.pandora.audio.AudioPlayer
    public void prepare() {
    }

    @Override  // com.dji.industry.pandora.audio.AudioPlayer
    public void release() {
        MediaPlayer mediaPlayer0 = this.cbV;
        if(mediaPlayer0 != null) {
            mediaPlayer0.release();
            this.cbV = null;
        }
    }

    @Override  // com.dji.industry.pandora.audio.AudioPlayer
    public void setDataSource(String s) {
    }

    @Override  // com.dji.industry.pandora.audio.AudioPlayer
    public void start() {
        MediaPlayer mediaPlayer0 = this.cbV;
        if(mediaPlayer0 != null) {
            mediaPlayer0.start();
        }
    }

    @Override  // com.dji.industry.pandora.audio.AudioPlayer
    public void stop() {
        MediaPlayer mediaPlayer0 = this.cbV;
        if(mediaPlayer0 != null) {
            mediaPlayer0.stop();
        }
    }
}

