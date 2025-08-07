package com.dji.industry.pilot.manualflight;

import android.content.Context;
import android.os.Vibrator;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import dji.keysdk.DJIKey;
import dji.keysdk.RemoteControllerKey;
import dji.midware.component.DJIComponentManager;

public class VibratorManager {
    static final class SingletonHolder {
        private static final VibratorManager eVH;

        static {
        }
    }

    private KeyPresenter drg;
    private final DJIKey dsx;
    private Vibrator eVG;
    private Context mContext;

    private VibratorManager() {
        this.eVG = null;
        this.mContext = null;
        this.dsx = RemoteControllerKey.create("shakeMotor");
    }

    VibratorManager(com.dji.industry.pilot.manualflight.VibratorManager.1 vibratorManager$10) {
    }

    private boolean bcn() {
    }

    public void destroy() {
    }

    public static VibratorManager getInstance() {
        return SingletonHolder.eVH;
    }

    public void initialize(Context context0) {
    }

    public void vibrate(long v) {
        if(this.bcn()) {
            if(DJIComponentManager.getInstance().doc()) {
                this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dsx, new Object[0]).subscribe();
                return;
            }
            this.eVG.vibrate(v);
        }
    }

    class com.dji.industry.pilot.manualflight.VibratorManager.1 {
    }

}

