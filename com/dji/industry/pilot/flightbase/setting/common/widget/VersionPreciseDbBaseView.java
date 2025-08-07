package com.dji.industry.pilot.flightbase.setting.common.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.repository.FlyZoneRepository;
import com.dji.industry.pilot.domain.event.DataUpgradeConnectMcEvent;
import com.dji.industry.pilot.domain.event.DataUpgradeEvent;
import com.dji.industry.pilot.domain.event.DataUpgradeSuccessEvent;
import com.dji.industry.pilot.domain.event.FlySafeDatabaseReplaceSuccessEvent;
import com.dji.industry.pilot.domain.event.UpgradeEvent;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public abstract class VersionPreciseDbBaseView extends MultiRcItemViewLoadingBtnText implements KeyView {
    private static final String TAG;
    protected boolean dSK;
    protected boolean dSL;
    protected FlightControllerRepository dSM;
    protected DatabaseUpgradeManager dSN;
    protected Disposable dTd;
    protected KeyPresenter dtQ;
    protected FlyZoneRepository dtk;
    private Object mBusListener;
    protected CompositeDisposable mCompositeDisposable;

    public VersionPreciseDbBaseView(Context context0, AttributeSet attributeSet0) {
    }

    private void QQO(Boolean boolean0) throws Exception {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeEvent upgradeEvent0) {
    }

    public abstract void aDh();

    public abstract void em(boolean arg1);

    public abstract void getDbVersion();

    private void init() {
    }

    public static void lambda$81N0QB0uOh0B1UotqYea48goQc4(VersionPreciseDbBaseView versionPreciseDbBaseView0, Boolean boolean0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.widget.MultiRcItemViewLoadingBtnText
    protected void onAttachedToWindow() {

        class com.dji.industry.pilot.flightbase.setting.common.widget.VersionPreciseDbBaseView.1 {
            final VersionPreciseDbBaseView dTe;

            com.dji.industry.pilot.flightbase.setting.common.widget.VersionPreciseDbBaseView.1(VersionPreciseDbBaseView versionPreciseDbBaseView0) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeEvent upgradeEvent0, Boolean boolean0) throws Exception {
            }

            public static void lambda$BaC4Lxt-zYuzPIi_RjxEXrqnF0U(com.dji.industry.pilot.flightbase.setting.common.widget.VersionPreciseDbBaseView.1 versionPreciseDbBaseView$10, UpgradeEvent upgradeEvent0, Boolean boolean0) {
            }

            public void onEventFlySafeDatabaseReplaceSuccess(FlySafeDatabaseReplaceSuccessEvent flySafeDatabaseReplaceSuccessEvent0) {
            }

            public void onEventReceiveConnectMC(DataUpgradeConnectMcEvent dataUpgradeConnectMcEvent0) {
            }

            public void onEventReceiveDataUpgrade(DataUpgradeEvent dataUpgradeEvent0) {
            }

            public void onEventUpgradeCheckFinish(UpgradeEvent upgradeEvent0) {
            }

            public void onEventUpgradeSuccess(DataUpgradeSuccessEvent dataUpgradeSuccessEvent0) {
            }
        }

    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.widget.MultiRcItemViewLoadingBtnText
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

