package com.dji.industry.pandora.audio;

import android.media.AudioRecord;
import java.io.DataOutputStream;

public class PCMRecorder extends BaseAudioDataGenerator implements AudioRecorder {
    private AudioRecorderOptions cbL;
    private AudioRecord cbN;
    private DataOutputStream cbP;
    private Thread cbQ;
    private String cbR;
    private boolean cbS;
    Runnable cbT;
    private int mBufferSize;

    public PCMRecorder(AudioRecorderOptions audioRecorderOptions0) {
    }

    private void PK() {
    }

    private void PL() {
    }

    static DataOutputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PCMRecorder pCMRecorder0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PCMRecorder pCMRecorder0) {
    }

    static AudioRecord Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PCMRecorder pCMRecorder0) {
        return pCMRecorder0.cbN;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PCMRecorder pCMRecorder0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PCMRecorder pCMRecorder0, boolean z) {
    }

    public void cD(String s) {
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

    private void setPath(String s) throws Exception {
    }

    @Override  // com.dji.industry.pandora.audio.AudioRecorder
    public boolean start() {
    }

    @Override  // com.dji.industry.pandora.audio.AudioRecorder
    public void stop() {
    }

    class com.dji.industry.pandora.audio.PCMRecorder.1 implements Runnable {
        final PCMRecorder ccj;

        com.dji.industry.pandora.audio.PCMRecorder.1(PCMRecorder pCMRecorder0) {
        }

        public byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short v) {
        }

        @Override
        public void run() {
        }
    }

}

