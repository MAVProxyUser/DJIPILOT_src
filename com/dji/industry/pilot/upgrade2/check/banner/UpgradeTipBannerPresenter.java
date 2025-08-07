package com.dji.industry.pilot.upgrade2.check.banner;

import com.dji.industry.pandora.utils.RxUtils;
import com.dji.industry.pilot.data.model.upgrade.UpgradeComponentConfig;
import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.upgrade.check.manager.UpgradeSelfManager;
import com.dji.industry.pilot.upgrade2.controller.FirmwareChecker;
import com.dji.industry.pilot.upgrade2.controller.UpgradeCheckStateController;
import com.dji.industry.pilot.upgrade2.controller.model.FirmwareUpgradeStateModel;
import com.dji.industry.pilot.upgrade2.model.UpgradeFirmwareListenerAdapter;
import com.dji.industry.pilot.upgrade2.model.UpgradeViewModel;
import com.dji.industry.pilot.upgrade2.model.UpgradeViewState;
import com.dji.industry.pilot.upgrade2.utils.UpgradeLog;
import com.dji.industry.pilot.utils.ProductTypeUtils;
import com.hwangjr.rxbus.RxBus;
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
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class UpgradeTipBannerPresenter implements Presenter, UpgradeManagerDynamicComponentListener {
    private static final String TAG;
    private UpgradeComponent cQI;
    private boolean dSY;
    private UpgradeFirmwareListener dTa;
    KeyManagerDataRepository dew;
    UpgradeCheckStateController dex;
    private DJIKey dez;
    private FirmwareUpgradeRepository dfZ;
    private static final int gyC;
    private static final int gyD;
    private View gyE;
    private FirmwareChecker gyF;
    private FirmwareUpgradeStateModel gyG;
    private FirmwareUpgradeStateModel gyH;
    private UpgradeComponentConfig gyI;
    private Disposable gyJ;
    private Disposable gyK;
    private Disposable gyL;
    private boolean gya;
    private AircraftInteractor mAircraftInteractor;
    private CompositeDisposable mCompositeDisposable;

    static {
    }

    public UpgradeTipBannerPresenter(View upgradeTipBannerViewContract$View0, FirmwareUpgradeRepository firmwareUpgradeRepository0, AircraftInteractor aircraftInteractor0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeStateModel firmwareUpgradeStateModel0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeStateModel firmwareUpgradeStateModel0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeStateModel firmwareUpgradeStateModel0) throws Exception {
        UpgradeLog.LOGD(UpgradeTipBannerPresenter.TAG, "上报连接信息 state=" + firmwareUpgradeStateModel0.aia().eez() + " error=" + firmwareUpgradeStateModel0.aia().getError());
        if(ProductTypeUtils.bOO()) {
            UpgradeComponent upgradeComponent0 = this.dfZ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentType.AIRCRAFT);
            if(upgradeComponent0 == null) {
                UpgradeLog.LOGD(UpgradeTipBannerPresenter.TAG, "飞机组件没有，不上报");
                return;
            }
            if(upgradeComponent0.eeo() == null) {
                UpgradeLog.LOGD(UpgradeTipBannerPresenter.TAG, "飞机版本还没有获取到，不上报");
                return;
            }
            if(this.dfZ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentType.AIRCRAFT)) {
                UpgradeLog.LOGD(UpgradeTipBannerPresenter.TAG, "飞机正在升级，不上报");
                return;
            }
            switch(com.dji.industry.pilot.upgrade2.check.banner.UpgradeTipBannerPresenter.2.cQP[firmwareUpgradeStateModel0.aia().eez().ordinal()]) {
                case 2: {
                    UpgradeLog.LOGD(UpgradeTipBannerPresenter.TAG, "上报连接信息 isUpgrade=false");
                    RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_on_upgrade_check_finish", Boolean.valueOf(false));
                    return;
                }
                case 3: 
                case 4: {
                    UpgradeLog.LOGD(UpgradeTipBannerPresenter.TAG, "上报连接信息 isUpgrade=true");
                    RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_on_upgrade_check_finish", Boolean.valueOf(true));
                    return;
                }
                case 5: {
                    break;
                }
                default: {
                    return;
                }
            }
            if(firmwareUpgradeStateModel0.aia().getError() != null) {
                UpgradeLog.LOGD(UpgradeTipBannerPresenter.TAG, "上报连接信息 isUpgrade=false");
                RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_on_upgrade_check_finish", Boolean.valueOf(false));
                return;
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareDownloadProgress firmwareDownloadProgress0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeProgress firmwareUpgradeProgress0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, UpgradeDynamicComponentChangeState upgradeDynamicComponentChangeState0) {
        DJILog.d(UpgradeTipBannerPresenter.TAG, "onUpgradeComponent " + upgradeComponent0.eet() + " changeState=" + upgradeDynamicComponentChangeState0, new Object[0]);
        if(upgradeDynamicComponentChangeState0 == UpgradeDynamicComponentChangeState.ADD) {
            if((UpgradeSelfManager.getInstance().isUpgrading()) && this.cQI != null && upgradeComponent0.eet() == this.cQI.eet() && !this.dfZ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeComponent0.eet())) {
                UpgradeLog.LOGD(UpgradeTipBannerPresenter.TAG, "正在一致性升级，组件并没有升级中, 延迟通知完成 " + this.cQI.eet());
                this.bJR();
            }
            upgradeComponent0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dTa);
            return;
        }
        upgradeComponent0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dTa);
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerPresenter upgradeTipBannerPresenter0) {
    }

    static FirmwareUpgradeRepository Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerPresenter upgradeTipBannerPresenter0) {
        return upgradeTipBannerPresenter0.dfZ;
    }

    static UpgradeComponent Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeTipBannerPresenter upgradeTipBannerPresenter0, UpgradeComponent upgradeComponent0) {
        upgradeTipBannerPresenter0.cQI = upgradeComponent0;
        return upgradeComponent0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareDownloadProgress firmwareDownloadProgress0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeProgress firmwareUpgradeProgress0) {
    }

    static String access$000() {
    }

    private void bCi() {
    }

    private void bHl() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.check.banner.UpgradeTipBannerViewContract$Presenter
    public List bJQ() {
    }

    private void bJR() {
    }

    private void bJS() {
        FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0 = this.gyF.cW(this.dfZ.ada());
        UpgradeLog.LOGD(UpgradeTipBannerPresenter.TAG, "merge firmware upgrade state=" + firmwareUpgradeStateCheckInfo0.eez());
        RxUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gyL);
        if(!this.dSY) {
            this.gyE.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeViewModel.bMv().Wwwwwwwwwwwwwwwwwwwww(UpgradeViewState.CHECKING).bMw());
        }
        switch(com.dji.industry.pilot.upgrade2.check.banner.UpgradeTipBannerPresenter.2.cQP[firmwareUpgradeStateCheckInfo0.eez().ordinal()]) {
            case 1: {
                if(!this.dSY) {
                    this.gyE.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeViewModel.bMv().Wwwwwwwwwwwwwwwwwwwww(UpgradeViewState.CHECKING).bMw());
                    return;
                }
                return;
            }
            case 2: {
                if(!this.dSY) {
                    this.gyL = AndroidSchedulers.eiu().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.UpgradeTipBannerPresenter.JY1EDSS4-SnUoLzVx8L48ce5jxM(this), 10L, TimeUnit.SECONDS);
                    return;
                }
                return;
            }
            case 3: {
                if(!this.dSY) {
                    this.gyL = AndroidSchedulers.eiu().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.UpgradeTipBannerPresenter.JIk-U51aHd1NYq5s5HWnL6b5S2g(this), 10L, TimeUnit.SECONDS);
                    return;
                }
                return;
            }
            case 4: {
                if(!this.dSY) {
                    this.gyL = AndroidSchedulers.eiu().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.UpgradeTipBannerPresenter.Et1CCsElCQ4yrE9pR_pMb_UP-Fs(this), 10L, TimeUnit.SECONDS);
                    return;
                }
                return;
            }
            default: {
                if(!this.dSY) {
                    this.gyL = AndroidSchedulers.eiu().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.UpgradeTipBannerPresenter.1BRR9wj1NTFmNSoCazl_jz6Wg24(this), 10L, TimeUnit.SECONDS);
                    return;
                }
                return;
            }
        }
    }

    @Override  // com.dji.industry.pilot.upgrade2.check.banner.UpgradeTipBannerViewContract$Presenter
    public ComponentType bJT() {
        if(this.dfZ.adc() != null) {
            UpgradeLog.LOGD("UpgradeTipBannerPresenter", "getUpgradingComponentType = " + this.dfZ.adc().eet());
            return this.dfZ.adc().eet();
        }
        UpgradeLog.LOGD("UpgradeTipBannerPresenter", "getUpgradingComponentType null ");
        return null;
    }

    private void bJU() {
        this.gyE.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeViewModel.bMv().Wwwwwwwwwwwwwwwwwwwww(UpgradeViewState.IDEL).bMw());
    }

    private void bJV() {
        this.gyE.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeViewModel.bMv().Wwwwwwwwwwwwwwwwwwwww(UpgradeViewState.NEED_FORCE_UPGRADE).bMw());
    }

    private void bJW() {
        this.gyE.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeViewModel.bMv().Wwwwwwwwwwwwwwwwwwwww(UpgradeViewState.NEED_UPGRADE).bMw());
    }

    private void bJX() {
    }

    private void bJY() {
    }

    private void cD(Object object0) throws Exception {
    }

    private ComponentType cS(List list0) {
    }

    public static void lambda$1BRR9wj1NTFmNSoCazl_jz6Wg24(UpgradeTipBannerPresenter upgradeTipBannerPresenter0) {
    }

    public static void lambda$1F2P8_DK3veawNavJw6jlMJsNx4(UpgradeTipBannerPresenter upgradeTipBannerPresenter0, FirmwareUpgradeStateModel firmwareUpgradeStateModel0) {
    }

    public static void lambda$Et1CCsElCQ4yrE9pR_pMb_UP-Fs(UpgradeTipBannerPresenter upgradeTipBannerPresenter0) {
    }

    public static void lambda$JIk-U51aHd1NYq5s5HWnL6b5S2g(UpgradeTipBannerPresenter upgradeTipBannerPresenter0) {
    }

    public static void lambda$JY1EDSS4-SnUoLzVx8L48ce5jxM(UpgradeTipBannerPresenter upgradeTipBannerPresenter0) {
        upgradeTipBannerPresenter0.bJX();
    }

    public static void lambda$JzzGzFTZf-kZ-YOwOAcmCUEanrU(UpgradeTipBannerPresenter upgradeTipBannerPresenter0, FirmwareUpgradeStateModel firmwareUpgradeStateModel0) {
    }

    public static void lambda$LRy9EXah3D32HnaU6fTvFJKDO28(UpgradeTipBannerPresenter upgradeTipBannerPresenter0, UpgradeComponent upgradeComponent0, UpgradeDynamicComponentChangeState upgradeDynamicComponentChangeState0) {
    }

    public static void lambda$eNI8A2auh1psmILU_Yy-JjZk_CQ(UpgradeTipBannerPresenter upgradeTipBannerPresenter0, Object object0) {
    }

    public static void lambda$i6fHQGhNBDgz_b5oEaAyVLunuw8(UpgradeTipBannerPresenter upgradeTipBannerPresenter0) {
    }

    public static void lambda$k5lET-qN1yvBLG7rz6zw-lVG-b8(UpgradeTipBannerPresenter upgradeTipBannerPresenter0, FirmwareUpgradeProgress firmwareUpgradeProgress0) {
        upgradeTipBannerPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(firmwareUpgradeProgress0);
    }

    public static void lambda$lJhIDYkKB1iO9OgZleHAw1Hmo5o(UpgradeTipBannerPresenter upgradeTipBannerPresenter0) {
    }

    public static void lambda$lpgiDwZ0xuye7UwipabWXuqUz9o(UpgradeTipBannerPresenter upgradeTipBannerPresenter0) {
        upgradeTipBannerPresenter0.bJY();
    }

    public static void lambda$nzm7sB2vaJP5ocpagblZvZQ3UQo(UpgradeTipBannerPresenter upgradeTipBannerPresenter0, FirmwareUpgradeStateModel firmwareUpgradeStateModel0) {
    }

    public static void lambda$pOrnxpw5VdTlQX_F93cwSHahHnk(UpgradeTipBannerPresenter upgradeTipBannerPresenter0, FirmwareDownloadProgress firmwareDownloadProgress0) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }

    @Override  // dji.upgrade.UpgradeManagerDynamicComponentListener
    public void onUpgradeComponent(UpgradeComponent upgradeComponent0, UpgradeDynamicComponentChangeState upgradeDynamicComponentChangeState0) {
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu().Wwwwwwwwwwwwww(new -..Lambda.UpgradeTipBannerPresenter.LRy9EXah3D32HnaU6fTvFJKDO28(this, upgradeComponent0, upgradeDynamicComponentChangeState0)));
    }

    class com.dji.industry.pilot.upgrade2.check.banner.UpgradeTipBannerPresenter.2 {
        static final int[] cQO;
        static final int[] cQP;
        static final int[] gyj;

        static {
        }
    }


    class com.dji.industry.pilot.upgrade2.check.banner.UpgradeTipBannerPresenter.1 extends UpgradeFirmwareListenerAdapter {
        final UpgradeTipBannerPresenter gyM;

        com.dji.industry.pilot.upgrade2.check.banner.UpgradeTipBannerPresenter.1(UpgradeTipBannerPresenter upgradeTipBannerPresenter0) {
        }

        @Override  // com.dji.industry.pilot.upgrade2.model.UpgradeFirmwareListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareDownloadProgress firmwareDownloadProgress0) {
        }

        @Override  // com.dji.industry.pilot.upgrade2.model.UpgradeFirmwareListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareUpgradeProgress firmwareUpgradeProgress0) {
        }
    }

}

