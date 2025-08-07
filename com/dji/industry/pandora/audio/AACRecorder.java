package com.dji.industry.pandora.audio;

import android.media.AudioRecord;
import java.io.DataOutputStream;

public class AACRecorder extends BaseAudioDataGenerator implements AudioRecorder {
    private AudioRecorderOptions cbL;
    private static final boolean cbM;
    private AudioRecord cbN;
    private AACEncoder cbO;
    private DataOutputStream cbP;
    private Thread cbQ;
    private String cbR;
    private boolean cbS;
    Runnable cbT;
    private int mBufferSize;

    public AACRecorder(AudioRecorderOptions audioRecorderOptions0) {
    }

    private void PK() {
    }

    private void PL() {
    }

    static DataOutputStream Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AACRecorder aACRecorder0) {
    }

    static AACEncoder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AACRecorder aACRecorder0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AACRecorder aACRecorder0) {
    }

    static AudioRecord Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AACRecorder aACRecorder0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AACRecorder aACRecorder0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AACRecorder aACRecorder0, boolean z) {
        aACRecorder0.cbS = z;
        return z;
    }

    public void cD(String s) {
        try {
            this.setPath(s);
            this.PK();
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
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
        try {
            this.PL();
            this.cbO.close();
            if(this.cbN != null) {
                if(this.cbN.getState() == 1) {
                    this.cbN.stop();
                }
                if(this.cbN != null) {
                    this.cbN.release();
                }
            }
            if(this.cbP != null) {
                this.cbP.flush();
                this.cbP.close();
                return;
            }
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            return;
        }
    }

    class com.dji.industry.pandora.audio.AACRecorder.1 implements Runnable {
        final AACRecorder cbU;

        com.dji.industry.pandora.audio.AACRecorder.1(AACRecorder aACRecorder0) {
        }

        public byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short v) {
        }

        @Override
        public void run() {
        }
    }

}

