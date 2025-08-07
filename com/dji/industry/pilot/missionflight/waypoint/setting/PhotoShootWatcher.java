package com.dji.industry.pilot.missionflight.waypoint.setting;

import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.keysdk.DJIKey;

public class PhotoShootWatcher implements KeyView {
    public interface OnPhotoShotListener {
        void rI(int arg1);
    }

    private KeyPresenter drg;
    private DJIKey fTe;
    private DJIKey fTf;
    private DJIKey fTg;
    private DJIKey fTh;
    private DJIKey fTi;
    private DJIKey fTj;
    private DJIKey fTk;
    private DJIKey fTl;
    private DJIKey fTm;
    private DJIKey fTn;
    private int fTo;
    private final OnPhotoShotListener fTp;
    private ShootPhotoMode fba;
    private boolean gI;

    public PhotoShootWatcher(OnPhotoShotListener photoShootWatcher$OnPhotoShotListener0) {
    }

    private void ayo() {
    }

    private void btW() {
        if(this.fba != null && this.fTp != null) {
            switch(this.fba) {
                case SINGLE: 
                case HDR: 
                case INTERVAL: 
                case HYPER_LIGHT: {
                    this.fTp.rI(1);
                    return;
                }
                case BURST: 
                case RAW_BURST: 
                case AEB: {
                    break;
                }
                default: {
                    return;
                }
            }
            this.fTp.rI(this.fTo);
            return;
        }
    }

    public boolean hasStarted() {
        return this.gI;
    }

    public void start() {
    }

    public void stop() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

