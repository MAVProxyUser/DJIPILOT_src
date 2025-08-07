package com.dji.industry.pilot.missionflight.waypoint.setting;

import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.keysdk.DJIKey;

public class DistanceIntervalShotWatcher implements KeyView {
    private KeyPresenter drg;
    private boolean fSM;
    private float fSN;
    private float fSO;
    private float fSP;
    private boolean fSQ;
    private DJIKey fxL;
    private DJIKey fxM;

    public void A(float f) {
    }

    private void jx(boolean z) {
    }

    public void stop() {
        if(this.fSM) {
            this.fSM = false;
            this.drg.onStop();
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

