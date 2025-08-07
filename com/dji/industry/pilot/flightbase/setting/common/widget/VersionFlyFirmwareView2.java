package com.dji.industry.pilot.flightbase.setting.common.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.utils.NetworkUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.upgrade2.model.UpgradeFirmwareListenerAdapter;
import com.dji.industry.pilot.utils.Navigator;
import com.dji.industry.pilot.utils.ProductTypeUtils;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.log.DJILog;
import dji.upgrade.UpgradeManagerDynamicComponentListener;
import dji.upgrade.component.firmware.UpgradeComponent;
import dji.upgrade.component.firmware.UpgradeFirmwareListener;
import dji.upgrade.component.firmware.model.ComponentType;
import dji.upgrade.component.firmware.model.FirmwareDownloadProgress;
import dji.upgrade.component.firmware.model.FirmwareUpgradeProgress;
import dji.upgrade.component.firmware.model.FirmwareUpgradeStateCheckInfo;
import dji.upgrade.component.firmware.model.UpgradeDynamicComponentChangeState;
import io.reactivex.disposables.CompositeDisposable;

public class VersionFlyFirmwareView2 extends MultiRcItemViewLoadingBtnText implements KeyView {
    private final String TAG;
    private UpgradeManagerDynamicComponentListener cQM;
    private static final int dSQ;
    private static final int dSR;
    private boolean dSS;
    private DJIKey dST;
    private DJIKey dSV;
    FirmwareUpgradeRepository dSW;
    private boolean dSX;
    private boolean dSY;
    private UpgradeComponent dSZ;
    private UpgradeFirmwareListener dTa;
    private KeyPresenter dtQ;
    private DJIKey duy;
    private CompositeDisposable mCompositeDisposable;
    private int mState;

    public VersionFlyFirmwareView2(Context context0, AttributeSet attributeSet0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIError dJIError0) {
    }

    static UpgradeFirmwareListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionFlyFirmwareView2 versionFlyFirmwareView20) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionFlyFirmwareView2 versionFlyFirmwareView20) {
        return versionFlyFirmwareView20.mCompositeDisposable;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionFlyFirmwareView2 versionFlyFirmwareView20, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionFlyFirmwareView2 versionFlyFirmwareView20, FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0) {
        versionFlyFirmwareView20.setUpgradeState(firmwareUpgradeStateCheckInfo0);
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionFlyFirmwareView2 versionFlyFirmwareView20, boolean z) {
    }

    private boolean aDj() {
        return !this.dSY && !this.dSX;
    }

    void atQ() {
    }

    private void hx(String s) {
    }

    public static void lambda$PGbDl5I0rJbwGHtCS0Liw0c2L0c(VersionFlyFirmwareView2 versionFlyFirmwareView20, DJIError dJIError0) {
        versionFlyFirmwareView20.Wwwwwwwwwwwwwwwwwwwwwwww(dJIError0);
    }

    public static void lambda$ZKTlAkan1Qs7sfd45R0xSsAIVLA(VersionFlyFirmwareView2 versionFlyFirmwareView20, DJIError dJIError0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.widget.MultiRcItemViewLoadingBtnText
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        if(this.mState != 0) {
            Navigator.aA(this.getContext());
        }
        else if(this.aDj()) {
            if(!NetworkUtil.isNetworkAvailable(this.getContext())) {
                ToastBox.iT(0x7F111854);  // string:setting_common_db_check_no_network "Please check your network connection."
                return;
            }
            this.dSS = true;
            this.SY();
            UpgradeComponent upgradeComponent0 = this.dSZ;
            if(upgradeComponent0 != null) {
                upgradeComponent0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.VersionFlyFirmwareView2.ZKTlAkan1Qs7sfd45R0xSsAIVLA(this));
                return;
            }
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.common.widget.MultiRcItemViewLoadingBtnText
    protected void onDetachedFromWindow() {
    }

    @Subscribe(tags = {@Tag("drone_connection_changed")}, thread = EventThread.MAIN_THREAD)
    public void onEventDroneConnectedChanged(DroneEvent droneEvent0) {
        if((droneEvent0.isConnected()) && droneEvent0.getType() == 1) {
            this.aw(true);
        }
        if(droneEvent0.getType() == 1 && !droneEvent0.isConnected()) {
            this.aw(false);
        }
    }

    private void setFailState(String s) {
    }

    private void setUpgradeState(FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.dST)) {
            String s = String.valueOf(object0);
            DJILog.logWriteD(this.TAG, "product version=" + s, this.TAG);
            this.hx(s);
            return;
        }
        int v = 8;
        if(dJIKey0.equals(this.duy)) {
            if(ProductTypeUtils.bOO()) {
                v = 0;
            }
            this.setVisibility(v);
            return;
        }
        if((dJIKey0.equals(this.dSV)) && (Boolean.FALSE.equals(object0))) {
            this.setVisibility(8);
        }
    }

    class com.dji.industry.pilot.flightbase.setting.common.widget.VersionFlyFirmwareView2.1 implements UpgradeManagerDynamicComponentListener {
        final VersionFlyFirmwareView2 dTb;

        com.dji.industry.pilot.flightbase.setting.common.widget.VersionFlyFirmwareView2.1(VersionFlyFirmwareView2 versionFlyFirmwareView20) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, UpgradeDynamicComponentChangeState upgradeDynamicComponentChangeState0) {
            if(upgradeComponent0.eet() == ComponentType.AIRCRAFT) {
                if(upgradeDynamicComponentChangeState0 == UpgradeDynamicComponentChangeState.ADD) {
                    this.dTb.dSZ = upgradeComponent0;
                    upgradeComponent0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionFlyFirmwareView2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dTb));
                    FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0 = upgradeComponent0.aia();
                    VersionFlyFirmwareView2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dTb, firmwareUpgradeStateCheckInfo0);
                    return;
                }
                upgradeComponent0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionFlyFirmwareView2.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dTb));
            }
        }

        public static void lambda$bRs7OswGXd0Jhy1kIkrvCBuEVKc(com.dji.industry.pilot.flightbase.setting.common.widget.VersionFlyFirmwareView2.1 versionFlyFirmwareView2$10, UpgradeComponent upgradeComponent0, UpgradeDynamicComponentChangeState upgradeDynamicComponentChangeState0) {
            versionFlyFirmwareView2$10.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeComponent0, upgradeDynamicComponentChangeState0);
        }

        @Override  // dji.upgrade.UpgradeManagerDynamicComponentListener
        public void onUpgradeComponent(UpgradeComponent upgradeComponent0, UpgradeDynamicComponentChangeState upgradeDynamicComponentChangeState0) {
        }
    }


    class com.dji.industry.pilot.flightbase.setting.common.widget.VersionFlyFirmwareView2.2 extends UpgradeFirmwareListenerAdapter {
        final VersionFlyFirmwareView2 dTb;

        com.dji.industry.pilot.flightbase.setting.common.widget.VersionFlyFirmwareView2.2(VersionFlyFirmwareView2 versionFlyFirmwareView20) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0) {
        }

        @Override  // com.dji.industry.pilot.upgrade2.model.UpgradeFirmwareListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareDownloadProgress firmwareDownloadProgress0) {
        }

        @Override  // com.dji.industry.pilot.upgrade2.model.UpgradeFirmwareListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareUpgradeProgress firmwareUpgradeProgress0) {
        }

        @Override  // com.dji.industry.pilot.upgrade2.model.UpgradeFirmwareListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0) {
        }

        public static void lambda$3k3zu-WCp1rc2dF8GzjUP6WarCA(com.dji.industry.pilot.flightbase.setting.common.widget.VersionFlyFirmwareView2.2 versionFlyFirmwareView2$20, FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0) {
        }
    }

}

