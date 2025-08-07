package com.dji.industry.pilot.manualflight;

import android.app.Activity;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class AircraftUpgradeUIDelegate implements KeyView {
    private KeyPresenter drg;
    private static final int eQw;
    private Activity eQx;
    private DJIKey eQy;
    private SimpleDialog eqC;
    private CompositeDisposable mCompositeDisposable;
    private int mCount;

    public AircraftUpgradeUIDelegate(Activity activity0) {
    }

    private void Illllllllllllllllllllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Illllllllllllllllllllllllll(Long long0) throws Exception {
    }

    private void aXT() {
    }

    private void amR() {
        this.mCompositeDisposable.clear();
        if(this.eqC != null && !this.eqC.isShowing()) {
            this.eqC.dismiss();
        }
    }

    public static void lambda$cSml0pK6KKKEJeus5b4EcOv0V0A(AircraftUpgradeUIDelegate aircraftUpgradeUIDelegate0, Long long0) {
    }

    public static void lambda$oEHF5nCxi_gh52aBjkRwiArV88w(AircraftUpgradeUIDelegate aircraftUpgradeUIDelegate0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        aircraftUpgradeUIDelegate0.Illllllllllllllllllllllllll(materialDialog0, dialogAction0);
    }

    public void onStart() {
    }

    public void onStop() {
    }

    private void showDialog() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

