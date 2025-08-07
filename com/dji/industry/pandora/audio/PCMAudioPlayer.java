package com.dji.industry.pandora.audio;

import android.media.AudioTrack;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.FileInputStream;
import java.io.IOException;

public class PCMAudioPlayer extends AudioPlayer {
    class PlayThread extends Thread {
        final PCMAudioPlayer cci;
        private boolean mStop;

        PlayThread(PCMAudioPlayer pCMAudioPlayer0) {
        }

        private void PS() {
        }

        public boolean isStop() {
        }

        public static void lambda$UYBNnlSD0t077MYeNWlF_H3-CeI(PlayThread pCMAudioPlayer$PlayThread0) {
        }

        @Override
        public void run() {
            try {
                FileInputStream fileInputStream0 = new FileInputStream(this.cci.cbY);
                byte[] arr_b = new byte[0x200];
                PCMAudioPlayer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cci).play();
                PCMAudioPlayer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cci, true);
                while(true) {
                    int v = fileInputStream0.read(arr_b);
                    if(v == -1 || (this.mStop)) {
                        break;
                    }
                    PCMAudioPlayer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cci).write(arr_b, 0, v);
                }
                PCMAudioPlayer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cci, false);
                if(this.mStop) {
                    return;
                }
                AndroidSchedulers.eiu().Wwwwwwwwwwwwww(new -..Lambda.PCMAudioPlayer.PlayThread.UYBNnlSD0t077MYeNWlF_H3-CeI(this));
            }
            catch(IOException iOException0) {
                iOException0.printStackTrace();
                PCMAudioPlayer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cci, false);
            }
        }

        public void setStop(boolean z) {
            this.mStop = z;
        }
    }

    private AudioTrack cce;
    private int ccf;
    private boolean ccg;
    private PlayThread cch;

    static AudioTrack Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PCMAudioPlayer pCMAudioPlayer0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PCMAudioPlayer pCMAudioPlayer0, boolean z) {
    }

    @Override  // com.dji.industry.pandora.audio.AudioPlayer
    public boolean isPlaying() {
    }

    @Override  // com.dji.industry.pandora.audio.AudioPlayer
    public void prepare() {
    }

    @Override  // com.dji.industry.pandora.audio.AudioPlayer
    public void release() {
    }

    @Override  // com.dji.industry.pandora.audio.AudioPlayer
    public void setDataSource(String s) {
    }

    @Override  // com.dji.industry.pandora.audio.AudioPlayer
    public void start() {
    }

    @Override  // com.dji.industry.pandora.audio.AudioPlayer
    public void stop() {
        PlayThread pCMAudioPlayer$PlayThread0 = this.cch;
        if(pCMAudioPlayer$PlayThread0 != null) {
            try {
                pCMAudioPlayer$PlayThread0.setStop(true);
                this.cch.join(100L);
                this.cch = null;
            }
            catch(InterruptedException interruptedException0) {
                interruptedException0.printStackTrace();
            }
        }
        AudioTrack audioTrack0 = this.cce;
        if(audioTrack0 != null) {
            audioTrack0.stop();
        }
    }
}

