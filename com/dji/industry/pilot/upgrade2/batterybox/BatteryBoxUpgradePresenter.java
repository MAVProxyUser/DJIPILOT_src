package com.dji.industry.pilot.upgrade2.batterybox;

import com.dji.industry.pandora.utils.RxUtils;
import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.upgrade2.batterybox.models.BigBatteryInfo;
import com.dji.industry.pilot.upgrade2.controller.UpgradeCheckStateController;
import com.dji.industry.pilot.upgrade2.controller.UpgradeController;
import com.dji.industry.pilot.upgrade2.controller.model.FirmwareDownloadProgressModel;
import com.dji.industry.pilot.upgrade2.controller.model.FirmwareSubModuleUpgradeProgressModel;
import com.dji.industry.pilot.upgrade2.controller.model.FirmwareUpgradeProgressModel;
import com.dji.industry.pilot.upgrade2.controller.model.FirmwareUpgradeStateModel;
import com.dji.industry.pilot.upgrade2.utils.UpgradeLog;
import dji.common.batterybox.BoxType;
import dji.common.batterybox.ChargerChBatteryState;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.keysdk.BatteryBoxKey;
import dji.keysdk.DJIKey;
import dji.log.DJILog;
import dji.upgrade.UpgradeManagerDynamicComponentListener;
import dji.upgrade.component.firmware.UpgradeComponent;
import dji.upgrade.component.firmware.model.FirmwareDownloadProgress;
import dji.upgrade.component.firmware.model.FirmwareSubModuleUpgradeInformation;
import dji.upgrade.component.firmware.model.FirmwareUpgradeProgress;
import dji.upgrade.component.firmware.model.FirmwareUpgradeStateCheckInfo;
import dji.upgrade.component.firmware.model.UpgradeDynamicComponentChangeState;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;

public class BatteryBoxUpgradePresenter implements Presenter, UpgradeManagerDynamicComponentListener {
    private static final String TAG;
    private boolean dSY;
    KeyManagerDataRepository dew;
    UpgradeCheckStateController dex;
    private DJIKey dez;
    FirmwareUpgradeRepository dfZ;
    private boolean gxH;
    protected View gxL;
    private static final int gxN;
    private static final int gxO;
    UpgradeController gxP;
    BatteryBoxVersionHelper gxQ;
    private UpgradeComponent gxR;
    private DJIKey gxS;
    private DJIKey gxT;
    private DJIKey gxU;
    private List gxV;
    private List gxW;
    private List gxX;
    private List gxY;
    private BoxType gxZ;
    private boolean gya;
    private String gyb;
    private List gyc;
    private List gyd;
    private long gye;
    private boolean gyf;
    private boolean gyg;
    private CompositeDisposable mCompositeDisposable;
    private boolean mNeedUpgrade;

    static {
        BatteryBoxUpgradePresenter.TAG = BatteryBoxUpgradePresenter.class.getSimpleName();
    }

    public BatteryBoxUpgradePresenter(View batteryBoxUpgradeContract$View0) {
    }

    private void Il(Long long0) throws Exception {
    }

    private void Ill(Long long0) throws Exception {
    }

    private void Kkkkkkk(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkk(DJIError dJIError0) {
    }

    private void N(Throwable throwable0) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxUpgradeContract$Presenter
    public void Ow() {
        this.gyg = true;
        this.gxR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.BatteryBoxUpgradePresenter.DPw7agYGWHO7dzRkP4CAYSdOXfM(this));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryBoxUpgradePresenter batteryBoxUpgradePresenter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeStateModel firmwareUpgradeStateModel0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BoxType boxType0) throws Exception {
        UpgradeLog.LOGD(BatteryBoxUpgradePresenter.TAG, "box type=" + boxType0);
        this.gxZ = boxType0;
        if(!this.dSY) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boxType0);
            this.bJu();
            return;
        }
        UpgradeLog.LOGD(BatteryBoxUpgradePresenter.TAG, "正在升级电池箱，跳过更新电池信息 1");
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareDownloadProgress firmwareDownloadProgress0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeProgress firmwareUpgradeProgress0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareDownloadProgressModel firmwareDownloadProgressModel0) throws Exception {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(firmwareDownloadProgressModel0.aic());
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareSubModuleUpgradeProgressModel firmwareSubModuleUpgradeProgressModel0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeProgressModel firmwareUpgradeProgressModel0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BoxType boxType0) {
        this.gyc.clear();
        this.gxV.clear();
        this.gxX.clear();
        this.gxW.clear();
        if(this.gxZ == BoxType.SLOT_NUM_12) {
            ArrayList arrayList0 = new ArrayList();
            ArrayList arrayList1 = new ArrayList();
            for(int v = 0; v < 8; ++v) {
                BigBatteryInfo bigBatteryInfo0 = new BigBatteryInfo();
                bigBatteryInfo0.ly("N/A");
                bigBatteryInfo0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ChargerChBatteryState.CH_BAT_NOT_AVAILABLE);
                bigBatteryInfo0.setIndex(v);
                if(v % 2 == 0) {
                    arrayList0.add(bigBatteryInfo0);
                }
                else {
                    arrayList1.add(bigBatteryInfo0);
                }
                BatteryBoxKey batteryBoxKey0 = BatteryBoxKey.createBigBatteryKey("state", v);
                BatteryBoxKey batteryBoxKey1 = BatteryBoxKey.createBigBatteryKey("capacity", v);
                BatteryBoxKey batteryBoxKey2 = BatteryBoxKey.createBigBatteryKey("routeIndex", v);
                BatteryBoxKey batteryBoxKey3 = BatteryBoxKey.createBigBatteryKey("FirmwareVersion", v);
                this.gxV.add(batteryBoxKey0);
                this.gxX.add(batteryBoxKey1);
                this.gxW.add(batteryBoxKey2);
                this.gxY.add(batteryBoxKey3);
            }
            this.gyc.addAll(arrayList0);
            this.gyc.addAll(arrayList1);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareDownloadProgress firmwareDownloadProgress0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeProgress firmwareUpgradeProgress0) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    static String access$100() {
        return BatteryBoxUpgradePresenter.TAG;
    }

    @Override  // com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxUpgradeContract$Presenter
    public void bGg() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxUpgradeContract$Presenter
    public Observable bJo() {
    }

    private void bJs() {
    }

    private void bJt() {
    }

    private void bJu() {
    }

    private void bJv() {
        if(this.gxR != null && this.gxR.eem() != null) {
            this.gxR.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.gxR.eem(), new CompletionCallbackWith() {
                final BatteryBoxUpgradePresenter gyh;

                private void Wwwwwwwwwwwww(ArrayList arrayList0) {
                    for(Object object0: arrayList0) {
                        FirmwareSubModuleUpgradeInformation firmwareSubModuleUpgradeInformation0 = (FirmwareSubModuleUpgradeInformation)object0;
                        DJILog.d("BatteryBoxUpgradePresenter", firmwareSubModuleUpgradeInformation0.toString(), new Object[0]);
                        if(firmwareSubModuleUpgradeInformation0.eeE() == 5) {
                            this.gyh.gxL.ls(firmwareSubModuleUpgradeInformation0.getVersion());
                            continue;
                        }
                        if(firmwareSubModuleUpgradeInformation0.eeE() != 23) {
                            continue;
                        }
                        String s = firmwareSubModuleUpgradeInformation0.getVersion();
                        this.gyh.gyb = s;
                        this.gyh.gxL.lt(firmwareSubModuleUpgradeInformation0.getVersion());
                    }
                }

                public void Wwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0) {
                    BatteryBoxUpgradePresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gyh).Wwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu().Wwwwwwwwwwwwww(new -..Lambda.BatteryBoxUpgradePresenter.1.n2woT9D5vWVbOTdM1Cigd63TjAo(this, arrayList0)));
                }

                public static void lambda$n2woT9D5vWVbOTdM1Cigd63TjAo(com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxUpgradePresenter.1 batteryBoxUpgradePresenter$10, ArrayList arrayList0) {
                }

                @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                public void onFailure(DJIError dJIError0) {
                }

                @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
                public void onSuccess(Object object0) {
                }
            });
        }
    }

    private void bJw() {
    }

    private Completable bJx() {
    }

    private void bJy() {
    }

    private static void bJz() throws Exception {
    }

    private static void bty() throws Exception {
    }

    private void cM(Boolean boolean0) throws Exception {
    }

    public void cR(List list0) {
    }

    private static String ct(Object object0) throws Exception {
        return (String)object0;
    }

    private static BoxType cu(Object object0) throws Exception {
        return (BoxType)object0;
    }

    private static Boolean cv(Object object0) throws Exception {
    }

    private static Boolean cw(Object object0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxUpgradeContract$Presenter
    public boolean isUpgrading() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxUpgradeContract$Presenter
    public void kS(boolean z) {
    }

    public static void lambda$-XEvzK5ifyiUnHDQXBjOB9kb_EI(BatteryBoxUpgradePresenter batteryBoxUpgradePresenter0, FirmwareUpgradeStateModel firmwareUpgradeStateModel0) {
    }

    public static String lambda$5FPAuOcVzqXnZ3K0ZAfSY7V75NQ(Object object0) {
        return (String)object0;
    }

    public static void lambda$65Yd1mGzCPuyS5XSkBc14tieT5I(BatteryBoxUpgradePresenter batteryBoxUpgradePresenter0, FirmwareDownloadProgress firmwareDownloadProgress0) {
    }

    public static void lambda$6AlwaC0MmgU77qNVenofGOQMKq8(BatteryBoxUpgradePresenter batteryBoxUpgradePresenter0, Boolean boolean0) {
        batteryBoxUpgradePresenter0.cM(boolean0);
    }

    public static void lambda$6nyA69naqVEtrGSZDlvnNs-QfyM(BatteryBoxUpgradePresenter batteryBoxUpgradePresenter0, FirmwareUpgradeProgress firmwareUpgradeProgress0) {
        batteryBoxUpgradePresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(firmwareUpgradeProgress0);
    }

    public static void lambda$9UGJLEjELvfwi9VMrarhgO2L-y8(BatteryBoxUpgradePresenter batteryBoxUpgradePresenter0, Throwable throwable0) {
    }

    public static void lambda$Cj1x_2D1pZjHtdn3wgJlsKKRL9w(BatteryBoxUpgradePresenter batteryBoxUpgradePresenter0, Long long0) {
        batteryBoxUpgradePresenter0.Il(long0);
    }

    public static void lambda$DPw7agYGWHO7dzRkP4CAYSdOXfM(BatteryBoxUpgradePresenter batteryBoxUpgradePresenter0, DJIError dJIError0) {
    }

    public static void lambda$Dn8ZfLu6Z__x8_NOEg-1xogkxZw(BatteryBoxUpgradePresenter batteryBoxUpgradePresenter0, String s) {
        batteryBoxUpgradePresenter0.lx(s);
    }

    public static void lambda$FlCM6o6mAL6NY_giET-1s7HaP2I(BatteryBoxUpgradePresenter batteryBoxUpgradePresenter0, BoxType boxType0) {
        batteryBoxUpgradePresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boxType0);
    }

    public static void lambda$G1jEPKEcTPYrqQP88LsmFt6opP8(BatteryBoxUpgradePresenter batteryBoxUpgradePresenter0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$J2gRlj2w4N3mTSGvqHBnixYIFpU(BatteryBoxUpgradePresenter batteryBoxUpgradePresenter0, FirmwareDownloadProgressModel firmwareDownloadProgressModel0) {
    }

    public static void lambda$JXyjseawVtGwzjvvjyUnvUAFPtg(BatteryBoxUpgradePresenter batteryBoxUpgradePresenter0, Boolean boolean0) {
    }

    public static void lambda$LCP57-75dfCGuNpDiPcV3JJSM34(BatteryBoxUpgradePresenter batteryBoxUpgradePresenter0, FirmwareSubModuleUpgradeProgressModel firmwareSubModuleUpgradeProgressModel0) {
    }

    public static void lambda$PJ9D1DYUClr7jE7d14S3L46kPrM(BatteryBoxUpgradePresenter batteryBoxUpgradePresenter0) {
    }

    public static Boolean lambda$R50avVOxFL6YBdSesPV0LjOIjIk(Object object0) {
    }

    public static Boolean lambda$U-ylYnnRHbUK6-s_rPVARsDhXWE(Object object0) {
    }

    public static BoxType lambda$Vb2t20YH72GtWShpN17D6coNCmE(Object object0) {
    }

    public static void lambda$XGKC5N_Gg3_Eci8JL2v9B4kd5vU(BatteryBoxUpgradePresenter batteryBoxUpgradePresenter0, FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0) {
        batteryBoxUpgradePresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(firmwareUpgradeStateCheckInfo0);
    }

    public static void lambda$YeBTbBnlCiP6qRL8q4KXS3Pc26E(BatteryBoxUpgradePresenter batteryBoxUpgradePresenter0, Long long0) {
        batteryBoxUpgradePresenter0.Ill(long0);
    }

    public static void lambda$leNB5WkRPXp60MsQcLNm2Q-vwTc(BatteryBoxUpgradePresenter batteryBoxUpgradePresenter0, FirmwareUpgradeProgressModel firmwareUpgradeProgressModel0) {
    }

    public static void lambda$nqJnd051BZnUO5vH-XP3T0Fliwk(BatteryBoxUpgradePresenter batteryBoxUpgradePresenter0, DJIError dJIError0) {
        batteryBoxUpgradePresenter0.Wwwwwwwwwwwwwwwwwwwwwwww(dJIError0);
    }

    public static void lambda$qaeOcJM61K0DgnozLwiUV6lSM0A() {
    }

    public static void lambda$wz_vrodutKI6QkDZPQ8bP9-9Ea4() {
    }

    private void lx(String s) throws Exception {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
        this.gxP.cleanup();
        RxUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mCompositeDisposable);
    }

    @Override  // dji.upgrade.UpgradeManagerDynamicComponentListener
    public void onUpgradeComponent(UpgradeComponent upgradeComponent0, UpgradeDynamicComponentChangeState upgradeDynamicComponentChangeState0) {
    }

    class com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxUpgradePresenter.2 {
        static final int[] cQO;
        static final int[] cQP;
        static final int[] gyi;
        static final int[] gyj;

        static {
        }
    }

}

