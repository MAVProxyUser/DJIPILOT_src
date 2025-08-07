package com.dji.industry.pilot.upgrade2.rollback;

import android.text.TextUtils;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pandora.utils.RxUtils;
import com.dji.industry.pilot.data.model.upgrade.UpgradeComponentConfig;
import com.dji.industry.pilot.data.model.upgrade.UpgradeComponentItem;
import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxVersionHelper;
import com.dji.industry.pilot.upgrade2.controller.UpgradeController;
import com.dji.industry.pilot.upgrade2.controller.model.FirmwareDownloadProgressModel;
import com.dji.industry.pilot.upgrade2.controller.model.FirmwareSubModuleUpgradeProgressModel;
import com.dji.industry.pilot.upgrade2.controller.model.FirmwareUpgradeProgressModel;
import com.dji.industry.pilot.upgrade2.firmware.ComponentVersionHelper;
import com.dji.industry.pilot.upgrade2.model.UpElement;
import com.dji.industry.pilot.upgrade2.model.UpgradeCheckErrorException.ErrorType;
import com.dji.industry.pilot.upgrade2.model.UpgradeFirmwareListenerAdapter;
import com.dji.industry.pilot.upgrade2.model.UpgradeViewModel;
import com.dji.industry.pilot.upgrade2.model.UpgradeViewState;
import com.dji.industry.pilot.upgrade2.rollback.models.RollbackComponentModel;
import com.dji.industry.pilot.upgrade2.utils.UpgradeLog;
import com.dji.industry.pilot.upgrade2.utils.UpgradeResHelper;
import dji.common.error.DJIError;
import dji.log.DJILog;
import dji.upgrade.UpgradeManager;
import dji.upgrade.UpgradeManagerDynamicComponentListener;
import dji.upgrade.component.firmware.UpgradeComponent;
import dji.upgrade.component.firmware.UpgradeFirmwareListener;
import dji.upgrade.component.firmware.UpgradeMultiComponentsListener;
import dji.upgrade.component.firmware.model.ComponentType;
import dji.upgrade.component.firmware.model.FirmwareDownloadProgress;
import dji.upgrade.component.firmware.model.FirmwareDownloadingProcessState;
import dji.upgrade.component.firmware.model.FirmwareUpgradeProgress;
import dji.upgrade.component.firmware.model.FirmwareUpgradeStateCheckInfo;
import dji.upgrade.component.firmware.model.FirmwareUpgradingProcessState;
import dji.upgrade.component.firmware.model.UpgradeDynamicComponentChangeState;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

public class Rollback2Presenter implements Presenter, UpgradeManagerDynamicComponentListener, UpgradeMultiComponentsListener {
    private static final String TAG;
    private UpgradeManager cQL;
    private boolean dSY;
    private UpgradeFirmwareListener dTa;
    private FirmwareUpgradeRepository dfZ;
    private ComponentVersionHelper gBp;
    private View gCn;
    private boolean gCp;
    private int gCq;
    private int gCr;
    private long gCs;
    private boolean gCt;
    private Disposable gCu;
    private HashMap gCv;
    private List gCw;
    private List gCx;
    private UpgradeComponentConfig gCy;
    private UpgradeController gxP;
    BatteryBoxVersionHelper gxQ;
    List gyd;
    private CompositeDisposable mCompositeDisposable;

    static {
    }

    public Rollback2Presenter(View rollback2Contract$View0, UpgradeManager upgradeManager0, FirmwareUpgradeRepository firmwareUpgradeRepository0, UpgradeController upgradeController0, ComponentVersionHelper componentVersionHelper0) {
    }

    protected void N(Throwable throwable0) {
    }

    private static void P(Throwable throwable0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(HashMap hashMap0) {
    }

    private RollbackComponentModel Wwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0) {
    }

    private Single Wwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentType componentType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareDownloadProgressModel firmwareDownloadProgressModel0) throws Exception {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(firmwareDownloadProgressModel0.ahZ(), firmwareDownloadProgressModel0.aic());
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeProgressModel firmwareUpgradeProgressModel0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, UpgradeDynamicComponentChangeState upgradeDynamicComponentChangeState0) {
        RollbackComponentModel rollbackComponentModel0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeComponent0);
        if(upgradeDynamicComponentChangeState0 == UpgradeDynamicComponentChangeState.ADD) {
            if(upgradeComponent0.eet() != ComponentType.BATTERY_BOX) {
                this.gCw.add(rollbackComponentModel0);
            }
            else if(this.gBp.bLL()) {
                this.gCw.add(rollbackComponentModel0);
            }
            upgradeComponent0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dTa);
        }
        else {
            this.gCw.remove(rollbackComponentModel0);
            upgradeComponent0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dTa);
        }
        String s = upgradeComponent0.eeo() == null ? "N/A" : upgradeComponent0.eeo();
        boolean z = upgradeDynamicComponentChangeState0 == UpgradeDynamicComponentChangeState.ADD;
        if(upgradeComponent0.eet() == ComponentType.AIRCRAFT) {
            this.gCn.Wwwwwwwwwwwwwwwww(z, s);
        }
        else if(upgradeComponent0.eet() == ComponentType.REMOTE_CONTROLLER) {
            this.gCn.Wwwwwwwwwwwwwwww(z, s);
        }
        else if(upgradeComponent0.eet() == ComponentType.CAMERA) {
            this.gCn.Wwwwwwwwwwwwwww(z, s);
        }
        else if(upgradeComponent0.eet() == ComponentType.GIMBAL) {
            this.gCn.Wwwwwwwwwwwww(z, s);
        }
        else if(upgradeComponent0.eet() == ComponentType.ADAPTERS) {
            this.gCn.Wwwwwwwwwwwwww(z, s);
        }
        Collections.sort(this.gCw, new Comparator() {
            final Rollback2Presenter gCz;

            public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollbackComponentModel rollbackComponentModel0, RollbackComponentModel rollbackComponentModel1) {
            }

            @Override
            public int compare(Object object0, Object object1) {
            }
        });
        this.bMN();
        if(this.gCy != null) {
            UpgradeLog.LOGD(Rollback2Presenter.TAG, "异常恢复重新进入升级界面");
            for(Object object0: this.gCy.getUpgradeComponentItems()) {
                UpgradeComponentItem upgradeComponentItem0 = (UpgradeComponentItem)object0;
                if(upgradeComponentItem0.getComponentType() != upgradeComponent0.eet() || upgradeComponentItem0.getUUID() != upgradeComponent0.eeu()) {
                    continue;
                }
                this.gCv.put(upgradeComponent0, upgradeComponentItem0.getVersion());
            }
            this.gxP.Wwwwwwwwwwwwwwww(this.gCv);
        }
    }

    @Override  // dji.upgrade.component.firmware.UpgradeMultiComponentsListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rollback2Presenter rollback2Presenter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareSubModuleUpgradeProgressModel firmwareSubModuleUpgradeProgressModel0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, List list0) throws Exception {
        RollbackComponentModel rollbackComponentModel0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeComponent0);
        if(upgradeComponent0.eet() == ComponentType.AIRCRAFT) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rollbackComponentModel0, "", list0);
        }
        else if(upgradeComponent0.eet() == ComponentType.REMOTE_CONTROLLER) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rollbackComponentModel0, "", list0);
        }
        else if(upgradeComponent0.eet() == ComponentType.CAMERA) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rollbackComponentModel0, "", list0);
        }
        else if(upgradeComponent0.eet() == ComponentType.BATTERY_BOX) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rollbackComponentModel0, "", list0);
            rollbackComponentModel0.setSelected(false);
        }
        else if(upgradeComponent0.eet() == ComponentType.GIMBAL) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rollbackComponentModel0, "", list0);
        }
        else if(upgradeComponent0.eet() == ComponentType.ADAPTERS) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rollbackComponentModel0, "", list0);
        }
        this.gCn.de(this.gCw);
        this.gCn.bMz();
        this.bMM();
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollbackComponentModel rollbackComponentModel0, UpElement upElement0) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollbackComponentModel rollbackComponentModel0, boolean z) {
        rollbackComponentModel0.setSelected(z);
        if((this.dfZ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rollbackComponentModel0.getComponentType())) && (z)) {
            this.bMQ();
        }
        else if(!this.dfZ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rollbackComponentModel0.getComponentType()) && (z)) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(rollbackComponentModel0.getComponentType());
        }
        this.gCn.de(this.gCw);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollbackComponentModel rollbackComponentModel0, String s, List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, SingleEmitter singleEmitter0) throws Exception {
        upgradeComponent0.Kkkkkkkkkkkkkk(new -..Lambda.Rollback2Presenter.j9R3vL44_1KCbuiCb84ONpmd8W0(this, upgradeComponent0, singleEmitter0));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, SingleEmitter singleEmitter0, DJIError dJIError0) {

        class com.dji.industry.pilot.upgrade2.rollback.Rollback2Presenter.1 implements Comparator {
            final Rollback2Presenter gCz;

            com.dji.industry.pilot.upgrade2.rollback.Rollback2Presenter.1(Rollback2Presenter rollback2Presenter0) {
            }

            @Override
            public int compare(Object object0, Object object1) {
                return this.compare(((String)object0), ((String)object1));
            }

            public int compare(String s, String s1) {
            }
        }

    }

    @Override  // dji.upgrade.component.firmware.UpgradeMultiComponentsListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareDownloadProgress firmwareDownloadProgress0) {
        switch(com.dji.industry.pilot.upgrade2.rollback.Rollback2Presenter.4.gyj[firmwareDownloadProgress0.eeC().ordinal()]) {
            case 1: {
                UpgradeLog.LOGD("Rollback2Presenter", "start download");
                return;
            }
            case 2: {
                this.dSY = true;
                DJILog.d("Rollback2Presenter", "DOWNLOADING progress=" + firmwareDownloadProgress0.getProgress(), new Object[0]);
                this.bMO();
                this.gCn.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeViewModel.bMv().Wwwwwwwwwwwwwwwwwwwww(UpgradeViewState.DOWNLOADING).wH(Math.round(firmwareDownloadProgress0.getProgress() * 100.0f)).bMw());
                return;
            }
            case 3: {
                this.dSY = true;
                UpgradeLog.LOGD("Rollback2Presenter", "DOWNLOAD SUCCESS!");
                this.gCn.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeViewModel.bMv().Wwwwwwwwwwwwwwwwwwwww(UpgradeViewState.DOWNLOAD_SUCCESS).bMw());
                this.bML();
                this.Wwwwwwwwwwwwwwwwwwwww(this.gCv);
                CompositeDisposable compositeDisposable0 = this.mCompositeDisposable;
                Completable completable0 = this.bKF().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu());
                -..Lambda.K6hIUniMXXqarhDeareua1HIWvc -$$Lambda$K6hIUniMXXqarhDeareua1HIWvc0 = new -..Lambda.K6hIUniMXXqarhDeareua1HIWvc(this);
                compositeDisposable0.Wwwwwwwwwwwwwwwwwwwwwwww(completable0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.Rollback2Presenter.u5HVj5XOUTR4_-BETQObF_YWEPA.INSTANCE, -$$Lambda$K6hIUniMXXqarhDeareua1HIWvc0));
                return;
            }
            case 4: {
                this.dSY = false;
                this.le(this.dSY);
                UpgradeLog.LOGD("Rollback2Presenter", "DOWNLOAD FAILURE: reason " + firmwareDownloadProgress0.getError());
                this.gCn.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeViewModel.bMv().Wwwwwwwwwwwwwwwwwwwww(UpgradeViewState.DOWNLOAD_FAIL).lN(UpgradeResHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(firmwareDownloadProgress0.getError(), "DOWNLOAD_FAIL")).bMw());
                return;
            }
            default: {
                return;
            }
        }
    }

    @Override  // dji.upgrade.component.firmware.UpgradeMultiComponentsListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareUpgradeProgress firmwareUpgradeProgress0) {
    }

    private void Xxx(Boolean boolean0) throws Exception {
        UpgradeLog.LOGD("Rollback2Presenter", "电池箱连接 = " + boolean0);
        for(Object object0: this.dfZ.ada()) {
            UpgradeComponent upgradeComponent0 = (UpgradeComponent)object0;
            if(upgradeComponent0.eet() != ComponentType.BATTERY_BOX) {
                continue;
            }
            RollbackComponentModel rollbackComponentModel0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeComponent0);
            if((boolean0.booleanValue()) && !this.gCw.contains(rollbackComponentModel0)) {
                rollbackComponentModel0.setSelected(false);
                this.gCw.add(rollbackComponentModel0);
            }
            else if(!boolean0.booleanValue()) {
                this.gCw.remove(rollbackComponentModel0);
            }
            this.bMN();
        }
    }

    // String Decryptor: 2 succeeded, 0 failed
    static String access$200() {
    }

    private void ap(int v, int v1) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$Presenter
    public void bGg() {
        UpgradeLog.LOGD(Rollback2Presenter.TAG, "startUpgrade");
        this.bML();
        if(this.db(this.gxP.bKo())) {
            if(!this.bMb()) {
                this.gCn.lJ(AndUtil.iY(0x7F111F77));  // string:upgrade_430_not_support_tip "Firmware update not supported via DJI Pilot 
                                                      // installed on external device. Update via remote controller"
                this.gCn.lP("");
                this.gCn.bMz();
                return;
            }
            if(this.da(this.gxP.bKo())) {
                this.gCn.lJ(AndUtil.iY(0x7F111FB7));  // string:upgrade_dialog_controller_notice "Using Controller B. Tap Confirm to update 
                                                      // firmware for current RC. Switch to Controller A to update all firmware"
                this.gCn.lP("");
                this.gCn.bMz();
                return;
            }
            this.dSY = true;
            this.le(this.dSY);
            CompositeDisposable compositeDisposable0 = this.mCompositeDisposable;
            Completable completable0 = this.bKE().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu());
            -..Lambda.K6hIUniMXXqarhDeareua1HIWvc -$$Lambda$K6hIUniMXXqarhDeareua1HIWvc0 = new -..Lambda.K6hIUniMXXqarhDeareua1HIWvc(this);
            compositeDisposable0.Wwwwwwwwwwwwwwwwwwwwwwww(completable0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.Rollback2Presenter.uC7UGsso5wfGtBW7KYzb6DU9XU8.INSTANCE, -$$Lambda$K6hIUniMXXqarhDeareua1HIWvc0));
            return;
        }
        this.gCn.lP("");
        this.gCn.bMz();
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$Presenter
    public boolean bIg() {
    }

    private Completable bKE() {
    }

    private Completable bKF() {
    }

    private boolean bLY() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$Presenter
    public void bME() {
        this.cQL.acY();
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$Presenter
    public boolean bMF() {
        return false;
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$Presenter
    public void bMG() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$Presenter
    public void bMH() {
    }

    private void bML() {
    }

    private void bMM() {
    }

    private void bMN() {
    }

    private void bMO() {
    }

    private boolean bMP() {
    }

    private void bMQ() {
    }

    private static void bMR() throws Exception {
    }

    private void bMS() {
    }

    private void bMT() throws Exception {
    }

    private static void bMU() throws Exception {
        UpgradeLog.LOGD("Rollback2Presenter", "startDownloadFirmware succeed");
    }

    private boolean bMb() {
    }

    private boolean bMc() {
    }

    private void bMe() {
    }

    public void cR(List list0) {
    }

    private boolean da(List list0) {
    }

    private boolean db(List list0) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$Presenter
    public boolean isUpgrading() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$Presenter
    public void kS(boolean z) {
    }

    private void lR(String s) throws Exception {
        UpgradeLog.LOGD(Rollback2Presenter.TAG, "remote controller version changed=" + s);
        if(!TextUtils.isEmpty(s)) {
            this.bMM();
        }
    }

    private void lS(String s) throws Exception {
    }

    public static void lambda$000qvHP2_i6t03kb--FDB3sDoc8(Rollback2Presenter rollback2Presenter0, FirmwareUpgradeProgressModel firmwareUpgradeProgressModel0) {
        rollback2Presenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(firmwareUpgradeProgressModel0);
    }

    public static void lambda$5S5zYmaY29i6hrGtNKGjFnHfwmg(Throwable throwable0) {
    }

    public static void lambda$HYZpnz9qcQeLUjrtq4oQmxgUWoI(Rollback2Presenter rollback2Presenter0, Boolean boolean0) {
    }

    public static void lambda$Iy3pVttipklvlov1lxb55LpWyF0(Rollback2Presenter rollback2Presenter0) {
    }

    public static void lambda$JZyhTDj7MQ55Km2l26XDdz6Qr_E(Rollback2Presenter rollback2Presenter0) {
    }

    public static void lambda$QKJeKKaVQIvrlMteXWdIGtQ6OSc(Rollback2Presenter rollback2Presenter0, FirmwareSubModuleUpgradeProgressModel firmwareSubModuleUpgradeProgressModel0) {
        rollback2Presenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(firmwareSubModuleUpgradeProgressModel0);
    }

    public static void lambda$W8FUmQEK_vIjQ8pv4-dDNhxTLqQ(Rollback2Presenter rollback2Presenter0, UpgradeComponent upgradeComponent0, List list0) {
    }

    public static void lambda$YO9SiGl3NDOeu8aAkFPe7zqS-sI(Rollback2Presenter rollback2Presenter0, FirmwareDownloadProgressModel firmwareDownloadProgressModel0) {
    }

    public static void lambda$i9HL9VXzLuW_7sd-TO3jt34577U(Rollback2Presenter rollback2Presenter0, UpgradeComponent upgradeComponent0, UpgradeDynamicComponentChangeState upgradeDynamicComponentChangeState0) {
    }

    public static void lambda$j9R3vL44_1KCbuiCb84ONpmd8W0(Rollback2Presenter rollback2Presenter0, UpgradeComponent upgradeComponent0, SingleEmitter singleEmitter0, DJIError dJIError0) {
    }

    public static void lambda$jCs0CoBBZyCP3bwX455CI5WoAyU(Rollback2Presenter rollback2Presenter0, String s) {
    }

    public static void lambda$js48xVi2lBVFunk0qj7EoAHbPN4(Rollback2Presenter rollback2Presenter0, String s) {
    }

    public static void lambda$u5HVj5XOUTR4_-BETQObF_YWEPA() {
    }

    public static void lambda$uC7UGsso5wfGtBW7KYzb6DU9XU8() {
        Rollback2Presenter.bMU();
    }

    public static void lambda$ya7IP6_kob-l7Jc5HgGUOzHSCW8(Rollback2Presenter rollback2Presenter0, UpgradeComponent upgradeComponent0, SingleEmitter singleEmitter0) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.rollback.Rollback2Contract$Presenter
    public void ld(boolean z) {
    }

    private void le(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
        this.mCompositeDisposable = new CompositeDisposable();
        this.bMM();
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.gxP.bKv().observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.Rollback2Presenter.000qvHP2_i6t03kb--FDB3sDoc8(this)));
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.gxP.bKu().observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.Rollback2Presenter.YO9SiGl3NDOeu8aAkFPe7zqS-sI(this)));
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.gxP.bKw().observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.Rollback2Presenter.QKJeKKaVQIvrlMteXWdIGtQ6OSc(this)));
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.gBp.alo().observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.Rollback2Presenter.HYZpnz9qcQeLUjrtq4oQmxgUWoI(this)));
        this.dfZ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.gBp.bLH().observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.Rollback2Presenter.jCs0CoBBZyCP3bwX455CI5WoAyU(this)));
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.gBp.bLJ().observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.Rollback2Presenter.js48xVi2lBVFunk0qj7EoAHbPN4(this)));
        if(this.dfZ.adc() != null) {
            this.gCy = this.dfZ.add();
            if(this.gCv != null && this.gCy != null) {
                UpgradeLog.LOGD("Rollback2Presenter", "本地有缓存配置 size=" + this.gCy.getUpgradeComponentItems().size());
                UpgradeLog.LOGD("Rollback2Presenter", "mUpgradeComponentConfig = UpgradeComponentConfig{rollback=false, mUpgradeComponentItems=null}");
                this.dSY = true;
                this.gCn.bMz();
            }
        }
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
        RxUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mCompositeDisposable);
        for(Object object0: this.dfZ.ada()) {
            ((UpgradeComponent)object0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dTa);
        }
        this.gxP.cleanup();
        this.dfZ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    @Override  // dji.upgrade.UpgradeManagerDynamicComponentListener
    public void onUpgradeComponent(UpgradeComponent upgradeComponent0, UpgradeDynamicComponentChangeState upgradeDynamicComponentChangeState0) {
        UpgradeLog.LOGD(Rollback2Presenter.TAG, "component type=" + upgradeComponent0.eet() + " uuid=" + upgradeComponent0.eeu() + " changeState=" + upgradeDynamicComponentChangeState0);
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu().Wwwwwwwwwwwwww(new -..Lambda.Rollback2Presenter.i9HL9VXzLuW_7sd-TO3jt34577U(this, upgradeComponent0, upgradeDynamicComponentChangeState0)));
    }

    private void wK(int v) {
    }

    class com.dji.industry.pilot.upgrade2.rollback.Rollback2Presenter.4 {
        static final int[] cQO;
        static final int[] gyi;
        static final int[] gyj;

        static {
            com.dji.industry.pilot.upgrade2.rollback.Rollback2Presenter.4.gyj = new int[FirmwareDownloadingProcessState.values().length];
            try {
                com.dji.industry.pilot.upgrade2.rollback.Rollback2Presenter.4.gyj[FirmwareDownloadingProcessState.INITIALIZING.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.rollback.Rollback2Presenter.4.gyj[FirmwareDownloadingProcessState.DOWNLOADING.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.rollback.Rollback2Presenter.4.gyj[FirmwareDownloadingProcessState.DOWNLOAD_SUCCESSED.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.rollback.Rollback2Presenter.4.gyj[FirmwareDownloadingProcessState.DOWNLOAD_FAILED.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.rollback.Rollback2Presenter.4.gyj[FirmwareDownloadingProcessState.UNKNOWN.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            com.dji.industry.pilot.upgrade2.rollback.Rollback2Presenter.4.cQO = new int[FirmwareUpgradingProcessState.values().length];
            try {
                com.dji.industry.pilot.upgrade2.rollback.Rollback2Presenter.4.cQO[FirmwareUpgradingProcessState.TRANSFERRING.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.rollback.Rollback2Presenter.4.cQO[FirmwareUpgradingProcessState.TRANSFER_FAILED.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.rollback.Rollback2Presenter.4.cQO[FirmwareUpgradingProcessState.TRANSFER_END.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.rollback.Rollback2Presenter.4.cQO[FirmwareUpgradingProcessState.UPGRADING.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.rollback.Rollback2Presenter.4.cQO[FirmwareUpgradingProcessState.UPGRADE_SUCCESS.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.rollback.Rollback2Presenter.4.cQO[FirmwareUpgradingProcessState.UPGRADE_FAILED.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            com.dji.industry.pilot.upgrade2.rollback.Rollback2Presenter.4.gyi = new int[ErrorType.values().length];
            try {
                com.dji.industry.pilot.upgrade2.rollback.Rollback2Presenter.4.gyi[ErrorType.DEVICE_DISCONNECT.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.rollback.Rollback2Presenter.4.gyi[ErrorType.LOW_BATTERY.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.rollback.Rollback2Presenter.4.gyi[ErrorType.MOTOR_RUNNING.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.rollback.Rollback2Presenter.4.gyi[ErrorType.NO_NETWORK.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.rollback.Rollback2Presenter.4.gyi[ErrorType.USING_MOBILE_NETWORK.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.rollback.Rollback2Presenter.4.gyi[ErrorType.SPACE_NOT_ENOUGH.ordinal()] = 6;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }


    class com.dji.industry.pilot.upgrade2.rollback.Rollback2Presenter.3 extends UpgradeFirmwareListenerAdapter {
        final Rollback2Presenter gCz;

        com.dji.industry.pilot.upgrade2.rollback.Rollback2Presenter.3(Rollback2Presenter rollback2Presenter0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0) {
            if(this.gCz.dfZ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeComponent0.eet())) {
                UpgradeLog.LOGD("Rollback2Presenter", "正在升级中，跳过更新版本");
                return;
            }
            String s = upgradeComponent0.eeo() == null ? "N/A" : upgradeComponent0.eeo();
            UpgradeLog.LOGD("Rollback2Presenter", "deviceVersion=" + s + " component=" + upgradeComponent0.eet());
            if(upgradeComponent0.eet() == ComponentType.AIRCRAFT) {
                this.gCz.gCn.Wwwwwwwwwwwwwwwww(true, s);
                return;
            }
            if(upgradeComponent0.eet() == ComponentType.REMOTE_CONTROLLER) {
                this.gCz.gCn.Wwwwwwwwwwwwwwww(true, s);
                return;
            }
            if(upgradeComponent0.eet() == ComponentType.CAMERA) {
                this.gCz.gCn.Wwwwwwwwwwwwwww(true, s);
                return;
            }
            if(upgradeComponent0.eet() == ComponentType.GIMBAL) {
                this.gCz.gCn.Wwwwwwwwwwwww(true, s);
                return;
            }
            if(upgradeComponent0.eet() == ComponentType.ADAPTERS) {
                this.gCz.gCn.Wwwwwwwwwwwwww(true, s);
            }
        }

        @Override  // com.dji.industry.pilot.upgrade2.model.UpgradeFirmwareListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0) {
        }

        public static void lambda$wBZLjUidlzcxLfOU0expkBUCgbg(com.dji.industry.pilot.upgrade2.rollback.Rollback2Presenter.3 rollback2Presenter$30, UpgradeComponent upgradeComponent0) {
            rollback2Presenter$30.Wwwwwwwwwwwwwwwwwwwwwwwwww(upgradeComponent0);
        }
    }

}

