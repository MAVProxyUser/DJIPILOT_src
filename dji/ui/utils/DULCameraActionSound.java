package dji.ui.utils;

import android.content.Context;
import android.media.MediaPlayer.OnCompletionListener;
import android.media.MediaPlayer;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.ui.R.raw;

public class DULCameraActionSound {
    private final Context context;

    public DULCameraActionSound(Context context0) {
        this.context = context0;
    }

    private int Vr(int v) {
        switch(v) {
            case 3: {
                return raw.shutter_3;
            }
            case 5: {
                return raw.shutter_5;
            }
            case 7: {
                return raw.shutter_7;
            }
            case 10: {
                return raw.shutter_10;
            }
            case 14: {
                return raw.shutter_14;
            }
            default: {
                return raw.shutter_3;
            }
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode settingsDefinitions$ShootPhotoMode0, int v) {
    }

    private int ecj() {
    }

    public void eck() {
    }

    public void ecl() {
    }

    private void wL(int v) {

        class dji.ui.utils.DULCameraActionSound.1 implements MediaPlayer.OnCompletionListener {
            final MediaPlayer mST;
            final DULCameraActionSound mSU;

            dji.ui.utils.DULCameraActionSound.1(DULCameraActionSound dULCameraActionSound0, MediaPlayer mediaPlayer0) {
            }

            @Override  // android.media.MediaPlayer$OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer0) {
            }
        }

    }

    class dji.ui.utils.DULCameraActionSound.2 {
        static final int[] fTq;

        static {
        }
    }

}

