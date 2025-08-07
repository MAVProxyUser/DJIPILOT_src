package com.dji.industry.pilot.upgrade.rollback;

import android.content.Context;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.domain.event.UpgradeEvent;
import com.dji.industry.pilot.upgrade.check.manager.UpgradeManager;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.interfaces.DJIUpDownloadListener;
import dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener.UploadFailReason;
import dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener;
import dji.dbox.upgrade.p4.model.DJIUpListElement;
import dji.dbox.upgrade.p4.model.DJIUpStatus;
import dji.dbox.upgrade.p4.statemachine.DJIUpgradeP4Manager;
import dji.dbox.upgrade.p4.utils.DJIUpStatusHelper;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCommonGetPushUpgradeStatus.DJIUpgradeCompleteReason;
import dji.midware.link.DJILinkDaemonService;
import dji.midware.link.DJILinkType;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;

public class RollBackPresenter implements Presenter {
    private static final String TAG;
    private final boolean bVd;
    private CompositeDisposable dTP;
    private int fFj;
    private DJIUpDownloadListener gsU;
    private DJIUpgradeListener gsV;
    private View gwo;
    private DJIUpgradeP4Manager gwp;
    private String gwq;
    private String gwr;
    private String gws;
    private boolean gwt;
    private int gwu;
    private int gwv;
    private int gww;
    private int gwx;
    private Context mContext;

    public RollBackPresenter(View rollBackContract$View0, Context context0) {
    }

    private void E() {
        this.gwv = 0;
        this.fFj = 0;
        this.gww = 0;
        this.gwx = 0;
        this.gwu = 0;
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$Presenter
    public boolean Gb() {
    }

    private void IN() {
    }

    private void Ssssss(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Sssssss(ObservableEmitter observableEmitter0) throws Exception {
    }

    private void Ssssssss(ObservableEmitter observableEmitter0) throws Exception {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwww(RollBackPresenter rollBackPresenter0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwww(RollBackPresenter rollBackPresenter0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwww(RollBackPresenter rollBackPresenter0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(RollBackPresenter rollBackPresenter0) {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement dJIUpListElement0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(RollBackPresenter rollBackPresenter0) {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement dJIUpListElement0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollBackPresenter rollBackPresenter0) {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$Presenter
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement dJIUpListElement0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollBackPresenter rollBackPresenter0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollBackPresenter rollBackPresenter0, int v) {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement dJIUpListElement0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollBackPresenter rollBackPresenter0, int v) {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement dJIUpListElement0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollBackPresenter rollBackPresenter0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollBackPresenter rollBackPresenter0) {
        rollBackPresenter0.bIL();
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollBackPresenter rollBackPresenter0, int v) {
        rollBackPresenter0.gwu = v;
        return v;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollBackPresenter rollBackPresenter0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollBackPresenter rollBackPresenter0, int v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollBackPresenter rollBackPresenter0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$Presenter
    public String ajI() {
        return "";
    }

    private void akC() {
        this.bIK();
        this.gwo.li(UpgradeManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bGd()));
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$Presenter
    public DJIUpDeviceType bGd() {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$Presenter
    public Observable bGj() {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$Presenter
    public DJIUpgradeP4Manager bGk() {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$Presenter
    public boolean bGl() {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$Presenter
    public String bGm() {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$Presenter
    public boolean bGo() {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$Presenter
    public boolean bIA() {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$Presenter
    public boolean bIB() {
        return DJILinkDaemonService.getInstance().dyH() == DJILinkType.WIFI;
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$Presenter
    public boolean bIC() {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$Presenter
    public boolean bID() {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$Presenter
    public boolean bIE() {
        return DJIUpStatusHelper.bIE();
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$Presenter
    public Observable bIF() {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$Presenter
    public boolean bIG() {
    }

    private void bIK() {
    }

    private void bIL() {
        this.gwo.kO(false);
    }

    private void bIM() {
    }

    private void bIN() {

        class com.dji.industry.pilot.upgrade.rollback.RollBackPresenter.1 implements DJIUpgradeListener {
            final RollBackPresenter gwy;

            com.dji.industry.pilot.upgrade.rollback.RollBackPresenter.1(RollBackPresenter rollBackPresenter0) {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onCollectDeviceCfgComplete() {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onCollectFail(String s) {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onCollectProductTypeComplete() {
                this.gwy.saveLog("onCollectProductTypeComplete");
                RollBackPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gwy);
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onCollectProductTypeStart() {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onCollectVersionComplete() {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onCollectVersionStart() {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onUpgradeComplete() {
                this.gwy.saveLog("onUpgradeComplete");
                this.gwy.gwo.wd(100);
                this.gwy.gwo.bFH();
                RollBackPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gwy, true);
                RollBackPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.gwy);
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
                this.gwy.saveLog("onWaitTimeout");
                this.gwy.gwo.bFK();
                RollBackPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gwy, true);
                RollBackPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.gwy);
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onZipComplete() {
                this.gwy.saveLog("onZipComplete");
                this.gwy.gwo.wd(5);
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onZipFail() {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onZipProgress(int v) {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpgradeListener
            public void onZipStart() {
            }
        }


        class com.dji.industry.pilot.upgrade.rollback.RollBackPresenter.2 implements DJIUpDownloadListener {
            final RollBackPresenter gwy;

            com.dji.industry.pilot.upgrade.rollback.RollBackPresenter.2(RollBackPresenter rollBackPresenter0) {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpDownloadListener
            public void onDownloadComplete() {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpDownloadListener
            public void onDownloadFail(String s) {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpDownloadListener
            public void onDownloadProgress(int v) {
            }

            @Override  // dji.dbox.upgrade.p4.interfaces.DJIUpDownloadListener
            public void onDownloadStart() {
            }
        }

    }

    private void bIO() {
        DJIUpStatus dJIUpStatus0 = this.bIR();
        if(dJIUpStatus0 != null && (this.bIG())) {
            dJIUpStatus0.cPq();
        }
    }

    private Observable bIP() {
        return Observable.create(new -..Lambda.RollBackPresenter.TBb0bcRQSyC9vswzSEo7cRTZQzk(this)).subscribeOn(Schedulers.ekL()).observeOn(AndroidSchedulers.eiu());
    }

    private DJIUpStatus bIQ() {
    }

    private DJIUpStatus bIR() {
    }

    private String bIS() {
        return DJIUpStatusHelper.bIS();
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$Presenter
    public DJIUpStatus bIx() {
    }

    // String Decryptor: 1 succeeded, 0 failed
    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$Presenter
    public boolean bIy() {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$Presenter
    public String bIz() {
    }

    private boolean bkp() {
    }

    private void cN(List list0) throws Exception {
    }

    private void cO(List list0) throws Exception {
    }

    private void cP(List list0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$Presenter
    public boolean isConnected() {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$Presenter
    public boolean isUpgrading() {
    }

    public static void lambda$EPKi2BiwQlR8H3ybhh4zpYFnCuI(RollBackPresenter rollBackPresenter0, ObservableEmitter observableEmitter0) {
        rollBackPresenter0.Sssssss(observableEmitter0);
    }

    public static void lambda$TBb0bcRQSyC9vswzSEo7cRTZQzk(RollBackPresenter rollBackPresenter0, ObservableEmitter observableEmitter0) {
    }

    public static void lambda$Uba7FxWwgQt95vwrHu8ChvAMK6E(RollBackPresenter rollBackPresenter0, List list0) {
        rollBackPresenter0.cO(list0);
    }

    public static void lambda$YoVVqU6TzlfwzAa-NkbFsAPrKUs(RollBackPresenter rollBackPresenter0, List list0) {
        rollBackPresenter0.cP(list0);
    }

    public static void lambda$iAmGbJkY1hzbl5m4r1-c4aR3Wi8(RollBackPresenter rollBackPresenter0, List list0) {
    }

    public static void lambda$nbkO6ZRDJDF7yxE0GBZrRyd1A7E(RollBackPresenter rollBackPresenter0, ObservableEmitter observableEmitter0) {
        rollBackPresenter0.Ssssss(observableEmitter0);
    }

    public void onEventFinishEvent(UpgradeEvent upgradeEvent0) {
    }

    public void onEventNetworkChange(int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }

    private void saveLog(String s) {
        this.saveLog("RollBackPresenter", s);
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackContract$Presenter
    public void saveLog(String s, String s1) {
        if(this.bVd) {
            LogUtil.saveLog("RollBackPresenter", s1);
        }
    }
}

