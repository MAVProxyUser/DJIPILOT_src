package com.dji.industry.pilot.flightrecord;

import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.keysdk.DJIKey;
import dji.thirdparty.rx.Subscription;
import dji.ui.internal.Events.CameraSettingAdvancedPanelControlEvent;
import dji.ui.internal.Events.CameraSettingExposurePanelControlEvent;

public class GimbalPitchBarBehavior implements KeyView {
    private KeyPresenter drg;
    private int dwT;
    private boolean eBL;
    private GimbalPitchBar eBN;
    private DJIKey eBO;
    private Subscription eBP;
    private Subscription eBQ;
    private boolean eBR;
    private boolean eBS;

    public GimbalPitchBarBehavior(GimbalPitchBar gimbalPitchBar0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingAdvancedPanelControlEvent events$CameraSettingAdvancedPanelControlEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingExposurePanelControlEvent events$CameraSettingExposurePanelControlEvent0) {
    }

    private void aCU() {
    }

    public static void lambda$80AjCB7XwH1yP-M_HFOYAAOxmAI(GimbalPitchBarBehavior gimbalPitchBarBehavior0, CameraSettingExposurePanelControlEvent events$CameraSettingExposurePanelControlEvent0) {
    }

    public static void lambda$P1TDEi1gtsln0ks-kC-mXxkq0ZM(GimbalPitchBarBehavior gimbalPitchBarBehavior0, CameraSettingAdvancedPanelControlEvent events$CameraSettingAdvancedPanelControlEvent0) {
        gimbalPitchBarBehavior0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(events$CameraSettingAdvancedPanelControlEvent0);
    }

    public void onStart() {
    }

    public void onStop() {
    }

    public void setKeyIndex(int v) {
    }

    public void setMock(boolean z) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

