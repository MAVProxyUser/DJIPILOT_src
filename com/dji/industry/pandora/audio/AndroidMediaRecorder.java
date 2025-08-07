package com.dji.industry.pandora.audio;

import android.media.MediaRecorder;

public class AndroidMediaRecorder implements AudioRecorder {
    private AudioRecorderOptions cbL;
    private boolean cbS;
    private MediaRecorder cbW;

    public AndroidMediaRecorder(AudioRecorderOptions audioRecorderOptions0) {
    }

    @Override  // com.dji.industry.pandora.audio.AudioRecorder
    public boolean isRecording() {
    }

    @Override  // com.dji.industry.pandora.audio.AudioRecorder
    public void prepare() {
    }

    @Override  // com.dji.industry.pandora.audio.AudioRecorder
    public void setOutputFile(String s) {
    }

    @Override  // com.dji.industry.pandora.audio.AudioRecorder
    public boolean start() {
    }

    @Override  // com.dji.industry.pandora.audio.AudioRecorder
    public void stop() {
    }
}

