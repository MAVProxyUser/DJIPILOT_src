package com.dji.industry.pandora.audio;

public abstract class AudioPlayer {
    public interface OnCompletionListener {
        void onCompletion(AudioPlayer arg1);
    }

    protected OnCompletionListener cbX;
    protected String cbY;

    public OnCompletionListener PM() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCompletionListener audioPlayer$OnCompletionListener0) {
    }

    public abstract boolean isPlaying();

    public abstract void prepare();

    public abstract void release();

    public abstract void setDataSource(String arg1);

    public abstract void start();

    public abstract void stop();
}

