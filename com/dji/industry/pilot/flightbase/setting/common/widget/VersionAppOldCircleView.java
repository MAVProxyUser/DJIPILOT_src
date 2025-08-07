package com.dji.industry.pilot.flightbase.setting.common.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.repository.FlyZoneRepository;
import com.dji.industry.pilot.domain.event.DataUpgradeEvent;
import com.dji.industry.pilot.domain.event.DataUpgradeSuccessEvent;
import com.dji.industry.pilot.domain.event.UpgradeEvent;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.thread.EventThread;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class VersionAppOldCircleView extends MultiRcItemViewLoadingBtnText implements KeyView {
    private static final String TAG;
    private boolean dSK;
    private boolean dSL;
    FlightControllerRepository dSM;
    DatabaseUpgradeManager dSN;
    private KeyPresenter dtQ;
    FlyZoneRepository dtk;
    private CompositeDisposable mCompositeDisposable;

    public VersionAppOldCircleView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.dSK = false;
        this.dSL = false;
        this.init();
    }

    private void Kkkkkkkkkk(Boolean boolean0) throws Exception {
    }

    private void getDbVersion() {
    }

    private void hw(String s) throws Exception {
    }

    private void init() {
    }

    public static void lambda$ZT3gJ2U-3c5Uwa7T8jKg0jMst0Y(VersionAppOldCircleView versionAppOldCircleView0, Boolean boolean0) {
    }

    public static void lambda$umdekHlMfDmapfDcO9hGJd9Uo0E(VersionAppOldCircleView versionAppOldCircleView0, String s) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.widget.MultiRcItemViewLoadingBtnText
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.widget.MultiRcItemViewLoadingBtnText
    protected void onDetachedFromWindow() {
    }

    public void onEventDbUpgradeSuccess(DataUpgradeSuccessEvent dataUpgradeSuccessEvent0) {
    }

    public void onEventReceiveDataUpgrade(DataUpgradeEvent dataUpgradeEvent0) {
    }

    @Subscribe(thread = EventThread.MAIN_THREAD)
    public void onEventUpgradeFinishEvent(UpgradeEvent upgradeEvent0) {
        if((this.dSK) && upgradeEvent0 != null && upgradeEvent0 == UpgradeEvent.CheckComplete) {
            this.iJ(0x7F111851);  // string:setting_common_check_for_updates "Check for Updates"
            this.dSK = false;
            if(!this.dSL) {
                ToastBox.iT(0x7F111852);  // string:setting_common_db_already_latest "Already Latest Version"
            }
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

