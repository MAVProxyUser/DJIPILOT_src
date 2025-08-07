package com.dji.industry.pandora.audio;

public interface AudioRecorder {
    boolean isRecording();

    void prepare();

    void setOutputFile(String arg1);

    boolean start();

    void stop();
}

