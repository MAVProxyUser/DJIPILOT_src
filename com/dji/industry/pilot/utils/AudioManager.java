package com.dji.industry.pilot.utils;

import android.media.SoundPool;

public class AudioManager {
    private static AudioManager gCO;
    private SoundPool gCP;
    private int gCQ;
    private int gCR;

    public void bNc() {
    }

    public void bNd() {
        this.wL(this.gCR);
    }

    public void bNe() {
    }

    public static AudioManager getInstance() {
    }

    public void release() {
        SoundPool soundPool0 = this.gCP;
        if(soundPool0 != null) {
            soundPool0.unload(this.gCQ);
            this.gCP.unload(this.gCR);
        }
        this.gCP = null;
        this.gCQ = 0;
        this.gCR = 0;
    }

    public void wL(int v) {
    }
}

