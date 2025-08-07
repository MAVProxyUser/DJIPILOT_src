package com.dji.industry.pilot.upgrade.check;

import android.content.Context;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.data.exception.UnavailableException;
import com.dji.industry.pilot.domain.event.UpgradeEvent;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.upgrade.check.manager.UpgradeSelfManager;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.thread.EventThread;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.interfaces.DJIUpDownloadListener;
import dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener.UploadFailReason;
import dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener;
import dji.dbox.upgrade.p4.model.DJIUpListElement;
import dji.dbox.upgrade.p4.model.DJIUpStatus;
import dji.dbox.upgrade.p4.statemachine.DJIUpEnvironmentChecker;
import dji.dbox.upgrade.p4.statemachine.DJIUpgradeP4Manager;
import dji.dbox.upgrade.p4.utils.DJIUpStatusHelper;
import dji.midware.component.DJIComponentManager.RcComponentType;
import dji.midware.component.DJIComponentManager;
import dji.midware.data.config.Dpad.DpadProductType;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCommonGetPushUpgradeStatus.DJIUpgradeCompleteReason;
import dji.midware.data.model.P3.DataCommonSetGet1860TipsAudio;
import dji.midware.interfaces.DJIDataCallBack;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;

public class UpgradePresenter implements Presenter {
    private static final String TAG;
    private boolean bVd;
    FlightControllerRepository dSM;
    private CompositeDisposable dTP;
    RemoteControllerRepository dkn;
    private KeyPresenter drg;
    private View gsR;
    private DJIUpgradeP4Manager gsS;
    private DpadProductType gsT;
    private DJIUpDownloadListener gsU;
    private DJIUpgradeListener gsV;
    private final int gsW;
    private final int gsX;
    private final int gsY;
    private Disposable gsZ;
    AircraftInteractor mAircraftInteractor;
    private Context mContext;

    public UpgradePresenter(View upgradeContract$View0, Context context0) {
    }

    private void IN() {
    }

    private void K(Throwable throwable0) throws Exception {
    }

    private void L(Throwable throwable0) throws Exception {
    }

    private void M(Throwable throwable0) throws Exception {
    }

    private void Sssssssss(ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.upgrade.check.UpgradePresenter.3 implements DJIDataCallBack {
            final ObservableEmitter cBN;
            final UpgradePresenter gta;
            final DataCommonSetGet1860TipsAudio gtb;

            com.dji.industry.pilot.upgrade.check.UpgradePresenter.3(UpgradePresenter upgradePresenter0, DataCommonSetGet1860TipsAudio dataCommonSetGet1860TipsAudio0, ObservableEmitter observableEmitter0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                if(!this.cBN.isDisposed()) {
                    this.cBN.onError(new UnavailableException(ccode0.name()));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                boolean z = this.gtb.isTipsAudioOpened();
                if(!this.cBN.isDisposed()) {
                    this.cBN.onNext(Boolean.valueOf(z));
                    this.cBN.onComplete();
                }
            }
        }

    }

    private static void Ssssssssss(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Sssssssssss(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, ObservableEmitter observableEmitter0) throws Exception {

        class com.dji.industry.pilot.upgrade.check.UpgradePresenter.4 implements DJIDataCallBack {
            final ObservableEmitter cBN;
            final UpgradePresenter gta;

            com.dji.industry.pilot.upgrade.check.UpgradePresenter.4(UpgradePresenter upgradePresenter0, ObservableEmitter observableEmitter0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                if(!this.cBN.isDisposed()) {
                    this.cBN.onError(new UnavailableException(ccode0.name()));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(!this.cBN.isDisposed()) {
                    this.cBN.onNext(Boolean.valueOf(true));
                    this.cBN.onComplete();
                }
            }
        }

    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDeviceType dJIUpDeviceType0) {
        return dJIUpDeviceType0 == DJIUpDeviceType.rc230 || dJIUpDeviceType0 == DJIUpDeviceType.rc240 || dJIUpDeviceType0 == DJIUpDeviceType.rc245 || dJIUpDeviceType0 == DJIUpDeviceType.rc246 || dJIUpDeviceType0 == DJIUpDeviceType.gl811 || dJIUpDeviceType0 == DJIUpDeviceType.pm420 || dJIUpDeviceType0 == DJIUpDeviceType.bs420 || dJIUpDeviceType0 == DJIUpDeviceType.rc010 || dJIUpDeviceType0 == DJIUpDeviceType.rc011;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement dJIUpListElement0) throws Exception {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement dJIUpListElement0) {
        if(dJIUpListElement0 == null) {
            return;
        }
        this.gsR.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIUpListElement0.product_version, (dJIUpListElement0.cfgModel == null ? 0L : ((long)dJIUpListElement0.cfgModel.cMa) / 0x100000L));
        if(dJIUpListElement0.release_note != null) {
            this.gsR.kP("");
        }
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public boolean acr() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public Observable agX() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public Observable bD(boolean z) {
    }

    private void bGA() {
    }

    private void bGB() {
    }

    private void bGC() {

        class com.dji.industry.pilot.upgrade.check.UpgradePresenter.1 implements DJIUpgradeListener {
            final UpgradePresenter gta;

            com.dji.industry.pilot.upgrade.check.UpgradePresenter.1(UpgradePresenter upgradePresenter0) {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onCollectDeviceCfgComplete() {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onCollectFail(String s) {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onCollectProductTypeComplete() {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onCollectProductTypeStart() {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onCollectVersionComplete() {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onCollectVersionStart() {
                this.gta.saveLog("onCollectVersionStart");
                this.gta.gsR.bFU();
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onUpgradeComplete() {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onUpgradeFail(DJIUpgradeCompleteReason dataCommonGetPushUpgradeStatus$DJIUpgradeCompleteReason0) {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onUpgradeProgress(String s, int v) {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onUploadComplete() {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onUploadFail(UploadFailReason dJIUpgradeListener$UploadFailReason0, Ccode ccode0) {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onUploadProgress(int v) {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onUploadStart() {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onWaitTimeout() {
                this.gta.gsR.bFK();
                this.gta.saveLog("onWaitTimeout");
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onZipComplete() {
                this.gta.saveLog("onZipComplete");
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onZipFail() {
                this.gta.saveLog("onZipFail");
                this.gta.gsR.kT(null);
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onZipProgress(int v) {
                this.gta.saveLog("onZipProgress:" + v);
                this.gta.gsR.wd(v * 5 / 100);
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onZipStart() {
                this.gta.saveLog("onZipStart");
                this.gta.gsR.wb(0);
            }
        }


        class com.dji.industry.pilot.upgrade.check.UpgradePresenter.2 implements DJIUpDownloadListener {
            final UpgradePresenter gta;

            com.dji.industry.pilot.upgrade.check.UpgradePresenter.2(UpgradePresenter upgradePresenter0) {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpDownloadListener
            public void onDownloadComplete() {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpDownloadListener
            public void onDownloadFail(String s) {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpDownloadListener
            public void onDownloadProgress(int v) {
                this.gta.saveLog("onDownloadProgress last:" + v);
                this.gta.gsR.vZ(v);
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpDownloadListener
            public void onDownloadStart() {
            }
        }

    }

    private void bGD() {
        this.dTP.Wwwwwwwwwwwwwwwwwwwwwwww(this.bGj().subscribe(new -..Lambda.UpgradePresenter.Rox2wUwpxw5X20q4Dg-Q11mZcZM(this), new -..Lambda.UpgradePresenter.tErtbKf5GcQigM3va-tTPWOAza4(this)));
    }

    private void bGE() {
    }

    private void bGF() {
    }

    private boolean bGG() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public Observable bGc() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public DJIUpDeviceType bGd() {
        DJIUpStatus dJIUpStatus0 = this.bGh();
        return dJIUpStatus0 == null ? null : dJIUpStatus0.cPn();
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public boolean bGe() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public void bGf() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public void bGg() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public DJIUpStatus bGh() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public Observable bGi() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public Observable bGj() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public DJIUpgradeP4Manager bGk() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public boolean bGl() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public String bGm() {
        int v = DJIUpEnvironmentChecker.Wwwwwwwwwwwwwwwwwwwwwwwww(this.bGd());
        if(v != -2) {
            switch(v) {
                case -1: 
                case 0: {
                    return "";
                }
                default: {
                    return v <= 0 ? "" : AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F111FCE, new Object[]{v});  // string:upgrade_low_power "Battery lower than %d%%, cannot update firmware. Please 
                                                                                                              // change or charge the battery."
                }
            }
            return "";
        }
        return AndUtil.iY(0x7F111FDA);  // string:upgrade_motorup "Cannot update when the motors are running."
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public DpadProductType bGn() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public boolean bGo() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public boolean bGp() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public boolean bGq() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public boolean bGr() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public Observable bGs() {
        return Observable.create(new -..Lambda.UpgradePresenter.og_KS91m9OZmcCmeGZjNy6mrEeI(this));
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public boolean bGt() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public boolean bGu() {
        List list0 = DJIUpStatusHelper.cRq();
        if(list0 != null) {
            int v = 0;
            while(v < list0.size()) {
                DJIUpDeviceType dJIUpDeviceType0 = ((DJIUpStatus)list0.get(v)).cPn();
                if(dJIUpDeviceType0 != DJIUpDeviceType.rc246 && (dJIUpDeviceType0 != DJIUpDeviceType.rc011 || DJIComponentManager.getInstance().dmE() != RcComponentType.WM240)) {
                    ++v;
                    continue;
                }
                return true;
            }
        }
        return false;
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public boolean bGv() {
        List list0 = DJIUpStatusHelper.cRq();
        if(list0 == null) {
            return false;
        }
        for(Object object0: list0) {
            DJIUpStatus dJIUpStatus0 = (DJIUpStatus)object0;
            if(dJIUpStatus0 == null || !DJIUpDeviceType.isRTKSeries(dJIUpStatus0.cPn())) {
                continue;
            }
            return true;
        }
        return false;
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public void bGw() {
        this.gsR.kA((DJIUpStatusHelper.cRn()) && !UpgradeSelfManager.getInstance().isUpgrading());
        this.bGA();
    }

    private static Boolean cI(Boolean boolean0) throws Exception {
        return Boolean.valueOf(((boolean)(boolean0.booleanValue() ^ 1)));
    }

    private void cJ(Boolean boolean0) throws Exception {
    }

    private void cK(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public boolean isConnected() {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public Observable kD(boolean z) {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public Observable kE(boolean z) {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public void kF(boolean z) {
    }

    public static void lambda$1nWC8u56bij412Dg1CsJ1S3T2e8(UpgradePresenter upgradePresenter0, Throwable throwable0) {
    }

    public static void lambda$2j8eWJzhkL1Z1GOUv-oGwpIfM8I(UpgradePresenter upgradePresenter0, Throwable throwable0) {
        upgradePresenter0.L(throwable0);
    }

    public static void lambda$7XK7HPxx_UULLV4EHA7ecf-wrto(UpgradePresenter upgradePresenter0, Boolean boolean0) {
    }

    public static void lambda$7XwxOpvD1T18zvYoWd5fICJnKqM(UpgradePresenter upgradePresenter0, boolean z, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$Rox2wUwpxw5X20q4Dg-Q11mZcZM(UpgradePresenter upgradePresenter0, DJIUpListElement dJIUpListElement0) {
    }

    public static void lambda$cxDA_oVlnV0M3E8Ah1N-hm1FE1Y(ObservableEmitter observableEmitter0) {
    }

    public static void lambda$fJIm76TgTXGII-DH2RimP1wSMpY(UpgradePresenter upgradePresenter0, Boolean boolean0) {
    }

    public static void lambda$neNzcWBK952_wPwmi66Im2zOwX0(UpgradePresenter upgradePresenter0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$og_KS91m9OZmcCmeGZjNy6mrEeI(UpgradePresenter upgradePresenter0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$tErtbKf5GcQigM3va-tTPWOAza4(UpgradePresenter upgradePresenter0, Throwable throwable0) {
    }

    public static Boolean lambda$vhbEzOd2em9qlgFKN6G04JRdIZs(Boolean boolean0) {
    }

    @Subscribe(thread = EventThread.MAIN_THREAD)
    public void onEventFinishEvent(UpgradeEvent upgradeEvent0) {
        if(upgradeEvent0 != null && upgradeEvent0 == UpgradeEvent.CollectComplete && !DJIUpStatusHelper.Gb()) {
            this.bGA();
        }
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }

    private void saveLog(String s) {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeContract$Presenter
    public void saveLog(String s, String s1) {
        if(this.bVd) {
            LogUtil.saveLog(s, s1);
        }
    }
}

