package com.dji.industry.pilot.manualflight.livevideo.widgets.thermal;

import android.content.Context;
import android.view.View;
import com.dji.industry.pandora.uikit.dialog.BasePopupWindow;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract.Presenter;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.internal.logics.CommonUtil;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;

public class DisplayModeSelectionPopupWindow extends BasePopupWindow implements KeyView {
    private DisplayMode cKM;
    private KeyPresenter drg;
    private int dwT;
    private Presenter eWD;
    private DJIKey fcz;
    private int[] fsh;

    public DisplayModeSelectionPopupWindow(Context context0, Presenter liveVideoContract$Presenter0) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BasePopupWindow
    public void QI() {
        super.QI();
        Presenter liveVideoContract$Presenter0 = this.eWD;
        if(liveVideoContract$Presenter0 != null) {
            this.dwT = liveVideoContract$Presenter0.getCameraIndex().value();
        }
        int v = CommonUtil.getIrLensIndex(this.dwT);
        this.fcz = CameraKey.createLensKey("DisplayModeForXT2", this.eWD.getCameraIndex().value(), v);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fcz);
        this.drg.onStart();
    }

    private void bjy() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BasePopupWindow
    public void dismiss() {
        KeyPresenter keyPresenter0 = this.drg;
        if(keyPresenter0 != null) {
            keyPresenter0.onStop();
        }
        super.dismiss();
    }

    public void onClick(View view0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

