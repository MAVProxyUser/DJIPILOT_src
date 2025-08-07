package com.dji.scan.zxing;

import android.app.Activity;
import android.content.Context;
import android.media.MediaPlayer.OnCompletionListener;
import android.media.MediaPlayer.OnErrorListener;
import android.media.MediaPlayer;
import android.os.Vibrator;

public final class BeepManager {
    private static final String TAG;
    private final Context context;
    private static final float hmn;
    private static final long hmo;
    private boolean hmp;
    private boolean hmq;

    static {
    }

    public BeepManager(Activity activity0) {
    }

    static String access$000() {
    }

    public boolean cbA() {
    }

    public boolean cbB() {
    }

    public void cbC() {
        synchronized(this) {
            if(this.hmp) {
                this.cbD();
            }
            if(this.hmq) {
                ((Vibrator)this.context.getSystemService("vibrator")).vibrate(200L);
            }
        }
    }

    public MediaPlayer cbD() {

        class com.dji.scan.zxing.BeepManager.1 implements MediaPlayer.OnCompletionListener {
            final BeepManager hmr;

            com.dji.scan.zxing.BeepManager.1(BeepManager beepManager0) {
            }

            @Override  // android.media.MediaPlayer$OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer0) {
            }
        }


        class com.dji.scan.zxing.BeepManager.2 implements MediaPlayer.OnErrorListener {
            final BeepManager hmr;

            com.dji.scan.zxing.BeepManager.2(BeepManager beepManager0) {
            }

            @Override  // android.media.MediaPlayer$OnErrorListener
            public boolean onError(MediaPlayer mediaPlayer0, int v, int v1) {
            }
        }

    }

    public void mR(boolean z) {
        this.hmp = z;
    }

    public void mS(boolean z) {
    }
}

