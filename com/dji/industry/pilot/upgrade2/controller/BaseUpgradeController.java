package com.dji.industry.pilot.upgrade2.controller;

import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pandora.utils.RxUtils;
import com.dji.industry.pilot.data.exception.DjiSdkErrorException;
import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.playback.data.model.WeakCompletableEmitter;
import com.dji.industry.pilot.upgrade2.model.UpgradeCheckErrorException.ErrorType;
import com.dji.industry.pilot.upgrade2.model.UpgradeCheckErrorException;
import com.dji.industry.pilot.upgrade2.utils.UpgradeLog;
import dji.common.error.DJIError;
import dji.common.error.DJIInternalUpgradeError;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.upgrade.component.firmware.UpgradeComponent;
import dji.upgrade.component.firmware.UpgradeMultiComponents;
import dji.upgrade.component.firmware.model.FirmwareDownloadProgress;
import dji.upgrade.component.firmware.model.FirmwareDownloadingProcessState;
import dji.upgrade.component.firmware.model.FirmwareUpgradeProgress;
import dji.upgrade.component.firmware.model.FirmwareUpgradeStateCheckInfo;
import dji.upgrade.component.firmware.model.FirmwareUpgradingProcessState;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BaseUpgradeController implements UpgradeController {
    private static final String TAG;
    private boolean dSX;
    private boolean dSY;
    FirmwareUpgradeRepository dfZ;
    private long gux;
    private FirmwareChecker gyF;
    private long gye;
    private long gzA;
    private long gzB;
    private long gzC;
    private boolean gzD;
    private boolean gzE;
    private long gzF;
    private long gzG;
    private boolean gzH;
    private boolean gzI;
    private boolean gzJ;
    private Disposable gzK;
    private Disposable gzL;
    UpgradeMultiComponents gzM;
    private UpgradeListener gzN;
    private List gzi;
    private static final float gzm;
    private boolean gzn;
    private List gzo;
    private BehaviorSubject gzp;
    private BehaviorSubject gzq;
    private BehaviorSubject gzr;
    private PublishSubject gzs;
    private PublishSubject gzt;
    private UpgradeComponentInfo gzu;
    private float gzv;
    private float gzw;
    private float gzx;
    private float gzy;
    private float gzz;
    private CompositeDisposable mCompositeDisposable;
    private int mCurrentIndex;

    static {
    }

    private void IIlll(Long long0) throws Exception {
    }

    private void IIllll(Long long0) throws Exception {
    }

    private void Illllllllllllllllllllllllll(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Illlllllllllllllllllllllllll(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Illllllllllllllllllllllllllll(CompletableEmitter completableEmitter0) throws Exception {
        UpgradeLog.LOGD(BaseUpgradeController.TAG, "[开始下载固件]");
        this.bKL();
        WeakCompletableEmitter weakCompletableEmitter0 = new WeakCompletableEmitter(completableEmitter0);
        if(this.gzu.bLf()) {
            this.gzu.bLe().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.BaseUpgradeController.RrJmbLRZteLU-zOJ3XmKwIyefPI(this, weakCompletableEmitter0));
            return;
        }
        this.gzu.bLe().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gzu.getVersion(), new -..Lambda.BaseUpgradeController.qRLTnTlw1abhXvYCRpwF1enMa0M(this, weakCompletableEmitter0));
    }

    private void Kk(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Kkk(CompletableEmitter completableEmitter0) throws Exception {
        String s;
        DJIError dJIError0 = this.gyF.bKW();
        if(dJIError0 == null) {
            completableEmitter0.onComplete();
            return;
        }
        if(dJIError0 != DJIInternalUpgradeError.COMMON_DISCONNECTED && dJIError0 != DJIInternalUpgradeError.UPGRADE_COMPONENT_NOT_RECOGNISED) {
            if(dJIError0 != DJIInternalUpgradeError.BATTERY_STATE_INVALID && dJIError0 != DJIInternalUpgradeError.AIRCRAFT_LOW_ELECTRICITY && dJIError0 != DJIInternalUpgradeError.AIRCRAFT_AND_RC_LOW_ELECTRICITY && dJIError0 != DJIInternalUpgradeError.RC_LOW_ELECTRICITY && dJIError0 != DJIInternalUpgradeError.INTERNAL_RC_LOW_ELECTRICITY) {
                if(dJIError0 == DJIInternalUpgradeError.MOTOR_RUNNING) {
                    completableEmitter0.onError(new UpgradeCheckErrorException(ErrorType.MOTOR_RUNNING, ""));
                    return;
                }
                completableEmitter0.onError(new DjiSdkErrorException(dJIError0));
                return;
            }
            if(dJIError0 == DJIInternalUpgradeError.RC_LOW_ELECTRICITY) {
                s = AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F111F51, new Object[]{this.gyF.bKX()});  // string:upgrade2_check_state_rc_low_power "RC battery less than %d%%. Unable to update 
                                                                                                      // firmware. Recharge battery and try again"
            }
            else if(dJIError0 == DJIInternalUpgradeError.INTERNAL_RC_LOW_ELECTRICITY) {
                s = AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F111F50, new Object[]{this.gyF.bKX()});  // string:upgrade2_check_state_rc_critical_low_power "Remote controller internal battery 
                                                                                                      // less than %d%%. Unable to update firmware. Recharge battery and try again"
            }
            else if(dJIError0 == DJIInternalUpgradeError.AIRCRAFT_LOW_ELECTRICITY) {
                s = AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F111F4E, new Object[]{this.gyF.bKX()});  // string:upgrade2_check_state_ac_low_power "Aircraft battery less than %d%%. Unable 
                                                                                                      // to update firmware. Replace battery and try again"
            }
            else {
                s = dJIError0 == DJIInternalUpgradeError.AIRCRAFT_AND_RC_LOW_ELECTRICITY ? AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F111F4D, new Object[]{this.gyF.bKX()}) : dJIError0.getDescription();  // string:upgrade2_check_state_ac_and_rc_low_power "Aircraft and remote controller 
                                                                                                                                                                                                          // battery lower than %d%%, cannot update firmware. Please change or charge the battery."
            }
            completableEmitter0.onError(new UpgradeCheckErrorException(ErrorType.LOW_BATTERY, s));
            return;
        }
        completableEmitter0.onError(new UpgradeCheckErrorException(ErrorType.DEVICE_DISCONNECT));
    }

    private void Kkkk(CompletableEmitter completableEmitter0) throws Exception {
    }

    private static void Kkkkk(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Kkkkkk(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Kkkkkkkkkkkk(SingleEmitter singleEmitter0) throws Exception {
        this.gyF.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CompletionCallbackWith(singleEmitter0) {
            final SingleEmitter ewS;
            final BaseUpgradeController gzO;

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            public void onSuccess(Boolean boolean0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }
        });
    }

    private static void Kkkkkkkkkkkkkkkk(DJIError dJIError0) {
    }

    private void N(Throwable throwable0) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeController
    public void Wwwwwwwwwwwwwwww(Map map0) {
        if(map0 == null) {
            return;
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        for(Object object0: map0.keySet()) {
            stringBuilder0.append(((UpgradeComponent)object0).eet() + " " + ((String)map0.get(((UpgradeComponent)object0))));
        }
        UpgradeLog.LOGD(BaseUpgradeController.TAG, "configMultiComponents " + stringBuilder0.toString());
        this.bKp();
        this.gzo.clear();
        this.gzi.clear();
        HashMap hashMap0 = new HashMap();
        for(Object object1: map0.keySet()) {
            UpgradeComponent upgradeComponent0 = (UpgradeComponent)object1;
            String s = (String)map0.get(upgradeComponent0);
            if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeComponent0)) {
                hashMap0.put(upgradeComponent0, s);
                continue;
            }
            UpgradeComponentInfo upgradeComponentInfo0 = new UpgradeComponentInfo(new UpgradeComponentAdapter(upgradeComponent0), s, false);
            this.gzo.add(upgradeComponentInfo0);
        }
        if(hashMap0.size() > 0) {
            if(this.gzJ) {
                UpgradeLog.LOGD(BaseUpgradeController.TAG, "配置传输测试");
                this.gzM.Wwwwwwwwww(hashMap0);
            }
            else {
                this.gzM.Wwwwwwwwwww(hashMap0);
            }
            this.gzo.add(new UpgradeComponentInfo(new UpgradeComponentAdapter(this.gzM), null, false));
        }
        this.gyF = new FirmwareChecker(map0);
        this.gzi.addAll(map0.keySet());
        this.bKq();
    }

    static BehaviorSubject Wwwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0) {
        return baseUpgradeController0.gzp;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0) {
        return baseUpgradeController0.gzz;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIError dJIError0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIError dJIError0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0) {
    }

    static BehaviorSubject Wwwwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIError dJIError0) {
        this.dSX = false;
        if(dJIError0 != null) {
            completableEmitter0.onError(new DjiSdkErrorException(dJIError0));
            return;
        }
        completableEmitter0.onComplete();
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0, float f) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, DJIError dJIError0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0, float f) {
        baseUpgradeController0.gzw = f;
        return f;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0) {
        baseUpgradeController0.bKN();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0) {
        UpgradeLog.LOGD("BaseUpgradeController", "[升级完成一个] type=" + upgradeComponent0.eet());
        ++this.mCurrentIndex;
        if(this.mCurrentIndex >= this.gzo.size()) {
            this.bKS();
            return;
        }
        this.gzu = (UpgradeComponentInfo)this.gzo.get(this.mCurrentIndex);
        this.bKF().subscribe();
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0, boolean z) {
        baseUpgradeController0.dSX = z;
        return z;
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0, float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WeakCompletableEmitter weakCompletableEmitter0, DJIError dJIError0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0, UpgradeComponent upgradeComponent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0, boolean z) {
        baseUpgradeController0.gzE = z;
        return z;
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0, float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WeakCompletableEmitter weakCompletableEmitter0, DJIError dJIError0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0, UpgradeComponent upgradeComponent0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0, UpgradeComponent upgradeComponent0, float f, FirmwareDownloadingProcessState firmwareDownloadingProcessState0, DJIError dJIError0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0, UpgradeComponent upgradeComponent0, float f, FirmwareUpgradingProcessState firmwareUpgradingProcessState0, DJIError dJIError0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0, UpgradeComponent upgradeComponent0, List list0) {
        baseUpgradeController0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeComponent0, list0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, float f, FirmwareDownloadingProcessState firmwareDownloadingProcessState0, DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, float f, FirmwareUpgradingProcessState firmwareUpgradingProcessState0, DJIError dJIError0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, List list0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0, boolean z) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0) {
        return this.dfZ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeComponent0.eet());
    }

    private float X(float f) {
    }

    private void aSw() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeController
    public UpgradeComponentInfo bKA() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeController
    public Completable bKB() {
        return Completable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.BaseUpgradeController.T2sqQkifkOVtT4nEOtmcx8IG2Kg(this)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeController
    public long bKC() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeController
    public long bKD() {
    }

    private Completable bKE() {
    }

    private Completable bKF() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeController
    public Single bKG() {
        return Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.BaseUpgradeController.XM6S5sABIzJw9Dt0HLJ7KI_l4Tw(this));
    }

    @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeController
    public Completable bKH() {
    }

    private Completable bKI() {
    }

    protected Completable bKJ() {
    }

    protected Completable bKK() {
    }

    private void bKL() {
    }

    private void bKM() {
    }

    private void bKN() {
    }

    private void bKO() {
        UpgradeLog.LOGD(BaseUpgradeController.TAG, "stopUploadTimer");
        RxUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gzL);
        this.gzG = System.currentTimeMillis() - this.gzC;
    }

    private long bKP() {
    }

    private void bKQ() {
    }

    private void bKR() {
        long v = System.currentTimeMillis() - this.gux;
        StringBuilder stringBuilder0 = new StringBuilder();
        for(Object object0: this.gzi) {
            stringBuilder0.append(((UpgradeComponent)object0).eet() + " ");
        }
        this.gzF = v;
        UpgradeLog.LOGD(BaseUpgradeController.TAG, "升级耗时: " + v / 1000L + "s, component size:" + this.gzo.size() + " [" + stringBuilder0 + "]");
    }

    private void bKS() {
    }

    private void bKT() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeController
    public List bKo() {
    }

    private void bKp() {
    }

    private void bKq() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeController
    public Completable bKr() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeController
    public Completable bKs() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeController
    public Completable bKt() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeController
    public Observable bKu() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeController
    public Observable bKv() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeController
    public Observable bKw() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeController
    public Observable bKx() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeController
    public Observable bKy() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeController
    public boolean bKz() {
    }

    static String bdf() {
    }

    private CompletableSource cP(Boolean boolean0) throws Exception {
    }

    private CompletableSource cQ(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeController
    public void cU(List list0) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeController
    public void cleanup() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeController
    public boolean isUpgrading() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeController
    public void kV(boolean z) {
        this.gzn = z;
    }

    @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeController
    public void kW(boolean z) {
        this.gzJ = z;
    }

    public static void lambda$2mAQBTv5HVcwxuik0SFr91ypMQk(BaseUpgradeController baseUpgradeController0) {
    }

    public static void lambda$2ww9UObsIVlwXCAUwJpHla0YB6s(BaseUpgradeController baseUpgradeController0, CompletableEmitter completableEmitter0, DJIError dJIError0) {
    }

    public static void lambda$7iz2i-gWacJ9i-cLU84iyEdlzz4(CompletableEmitter completableEmitter0) {
    }

    public static void lambda$7vh6RMLIcQK07hD486rPGVukLpA(BaseUpgradeController baseUpgradeController0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$8p_q0xrrOkWi5RS2HqkAcRkRDIo(BaseUpgradeController baseUpgradeController0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$AjT3bT4ExPMEkpDLaE0Ih1t9Np4(BaseUpgradeController baseUpgradeController0, CompletableEmitter completableEmitter0, DJIError dJIError0) {
    }

    public static void lambda$JrShjZw-EXCppIX1S7PFKadzwu8(BaseUpgradeController baseUpgradeController0, CompletableEmitter completableEmitter0, DJIError dJIError0) {
    }

    public static void lambda$PQ3k2i9zBRCaWdJVvlHHC6N7fHg(BaseUpgradeController baseUpgradeController0, Throwable throwable0) {
    }

    public static void lambda$T2sqQkifkOVtT4nEOtmcx8IG2Kg(BaseUpgradeController baseUpgradeController0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$VAgt8GNyJUm4BjzWwOVueEoGVaM(BaseUpgradeController baseUpgradeController0, Long long0) {
    }

    public static void lambda$XM6S5sABIzJw9Dt0HLJ7KI_l4Tw(BaseUpgradeController baseUpgradeController0, SingleEmitter singleEmitter0) {
        baseUpgradeController0.Kkkkkkkkkkkk(singleEmitter0);
    }

    public static void lambda$YjYhuDq17UN1xb5qMt9_5oMO0TE(BaseUpgradeController baseUpgradeController0, CompletableEmitter completableEmitter0, DJIError dJIError0) {
    }

    public static void lambda$ZDBa_YO_O6W-uLj_wJMyTVqt5a4(BaseUpgradeController baseUpgradeController0, CompletableEmitter completableEmitter0) {
        baseUpgradeController0.Kkk(completableEmitter0);
    }

    public static void lambda$c8p7-_UjE6yWEPvVqRNLxdHZvvM(DJIError dJIError0) {
    }

    public static void lambda$cUX4B6EifkNboV__QvzgaY7tj5I(BaseUpgradeController baseUpgradeController0, Long long0) {
    }

    public static CompletableSource lambda$cexPWYrFlA6baYHL5ae0CTUq6nQ(BaseUpgradeController baseUpgradeController0, Boolean boolean0) {
    }

    public static void lambda$hmu1DPs6XWE_agz7e0uA8C7JwBM(BaseUpgradeController baseUpgradeController0, CompletableEmitter completableEmitter0) {
        baseUpgradeController0.Kkkkkk(completableEmitter0);
    }

    public static void lambda$oacvyPiPApJ4YFahZRXLULashC0(BaseUpgradeController baseUpgradeController0, CompletableEmitter completableEmitter0) {
    }

    public static CompletableSource lambda$pq_T72A2supT7KVwsqbHv6fOdP0(BaseUpgradeController baseUpgradeController0, Boolean boolean0) {
    }

    public static void lambda$qLE9UIrE6S3iFrLVyDiBp3gEX24(BaseUpgradeController baseUpgradeController0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$qRLTnTlw1abhXvYCRpwF1enMa0M(BaseUpgradeController baseUpgradeController0, WeakCompletableEmitter weakCompletableEmitter0, DJIError dJIError0) {
        baseUpgradeController0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(weakCompletableEmitter0, dJIError0);
    }

    class com.dji.industry.pilot.upgrade2.controller.BaseUpgradeController.3 {
        static final int[] cQO;
        static final int[] gyj;

        static {
        }
    }


    class com.dji.industry.pilot.upgrade2.controller.BaseUpgradeController.2 implements UpgradeListener {
        final BaseUpgradeController gzO;
        private FirmwareUpgradeProgress gzP;

        com.dji.industry.pilot.upgrade2.controller.BaseUpgradeController.2(BaseUpgradeController baseUpgradeController0) {
        }

        @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeComponentAdapter$UpgradeListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareUpgradeStateCheckInfo firmwareUpgradeStateCheckInfo0) {
        }

        @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeComponentAdapter$UpgradeListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareDownloadProgress firmwareDownloadProgress0) {
        }

        @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeComponentAdapter$UpgradeListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareUpgradeProgress firmwareUpgradeProgress0) {
        }

        @Override  // com.dji.industry.pilot.upgrade2.controller.UpgradeComponentAdapter$UpgradeListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, ArrayList arrayList0) {
        }
    }

}

