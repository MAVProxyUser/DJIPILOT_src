package com.dji.industry.pilot.upgrade2.firmware;

import com.dji.industry.pandora.media.FetchCompleteCallback;
import com.dji.industry.pandora.media.MediaFetcher;
import com.dji.industry.pandora.utils.RxUtils;
import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.data.repository.UpgradeSelfRepository;
import com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager;
import com.dji.industry.pilot.upgrade2.autotest.model.ComponentConfig;
import com.dji.industry.pilot.upgrade2.autotest.model.ResultItem;
import com.dji.industry.pilot.upgrade2.autotest.model.TestRecord;
import com.dji.industry.pilot.upgrade2.autotest.model.UpgradeConfig;
import com.dji.industry.pilot.upgrade2.autotest.traceroute.TraceRouter;
import com.dji.industry.pilot.upgrade2.controller.UpgradeCheckStateController;
import com.dji.industry.pilot.upgrade2.controller.UpgradeController;
import com.dji.industry.pilot.upgrade2.model.UpgradeFirmwareListenerAdapter;
import com.dji.industry.pilot.upgrade2.model.UpgradeViewModel;
import com.dji.industry.pilot.upgrade2.model.UpgradeViewState;
import com.dji.industry.pilot.upgrade2.utils.UpgradeLog;
import dji.common.error.DJIError;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.data.model.P3.DataOsdGetPushSdrLinkMode.LinkMode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.link.DJILinkModeController.LinkModeListener;
import dji.midware.link.DJILinkModeController.LinkModeSwitchCallBack;
import dji.midware.link.DJILinkModeController;
import dji.midware.util.ProcessUtils;
import dji.upgrade.component.firmware.UpgradeComponent;
import dji.upgrade.component.firmware.UpgradeFirmwareListener;
import dji.upgrade.component.firmware.model.FirmwareDownloadProgress;
import dji.upgrade.component.firmware.model.FirmwareDownloadingProcessState;
import dji.upgrade.component.firmware.model.FirmwareUpgradeProgress;
import dji.upgrade.component.firmware.model.FirmwareUpgradingProcessState;
import dji.upgrade.component.firmware.model.UpgradeDynamicComponentChangeState;
import dji.upgrade.component.firmware.model.UpgradeFirmwareState;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class AutoTestFirmwareUpgradePresenter extends FirmwareUpgradePresenter implements LinkModeListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class AutoUpgradeStep extends Enum {
        public static final enum AutoUpgradeStep gAG;
        public static final enum AutoUpgradeStep gAH;
        public static final enum AutoUpgradeStep gAI;
        public static final enum AutoUpgradeStep gAJ;
        private static final AutoUpgradeStep[] gAK;

        static {
            AutoUpgradeStep.gAG = new AutoUpgradeStep("STEP_INIT", 0);
            AutoUpgradeStep.gAH = new AutoUpgradeStep("STEP_CHECK_COMPONENT", 1);
            AutoUpgradeStep.gAI = new AutoUpgradeStep("STEP_CHECK_VERSION", 2);
            AutoUpgradeStep.gAJ = new AutoUpgradeStep("STEP_START_UPGRADE", 3);
            AutoUpgradeStep.gAK = new AutoUpgradeStep[]{AutoUpgradeStep.gAG, AutoUpgradeStep.gAH, AutoUpgradeStep.gAI, AutoUpgradeStep.gAJ};
        }

        private AutoUpgradeStep(String s, int v) {
            super(s, v);
        }

        public static AutoUpgradeStep valueOf(String s) {
            return (AutoUpgradeStep)Enum.valueOf(AutoUpgradeStep.class, s);
        }

        public static AutoUpgradeStep[] values() {
        }
    }

    interface Callback {
        void onError(String arg1);

        void onSucceed();
    }

    private static final String TAG;
    private MediaFetcher cRw;
    private UpgradeFirmwareListener dTa;
    private Map gAk;
    private boolean gAl;
    private boolean gAm;
    private AutoUpgradeStep gAn;
    private TraceRouter gAo;
    private boolean gAp;
    private boolean gAq;
    private Disposable gAr;
    private Disposable gAs;
    private Callback gAt;
    private Disposable gAu;
    private int geH;
    private static final SimpleDateFormat gtN;
    private FirmwareAutoTestManager gtP;
    private UpgradeConfig gtQ;
    private ResultItem gtS;
    private TestRecord gwY;
    private List gzi;

    static {
    }

    public AutoTestFirmwareUpgradePresenter(View firmwareUpgradeContract$View0, FirmwareUpgradeRepository firmwareUpgradeRepository0, ComponentVersionHelper componentVersionHelper0, UpgradeController upgradeController0, UpgradeCheckStateController upgradeCheckStateController0, FirmwareAutoTestManager firmwareAutoTestManager0, UpgradeSelfRepository upgradeSelfRepository0) {
    }

    private void Illlllllllllllllllllllllll(CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkkk(int v, boolean z) {

        class com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.4 implements Callback {
            private int cLR;
            final Map gAA;
            final ComponentConfig gAB;
            final boolean gAC;
            final AutoTestFirmwareUpgradePresenter gAv;
            private int gAz;
            private final Object lock;
            final int val$index;

            com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.4(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0, Map map0, ComponentConfig componentConfig0, int v, boolean z) {
            }

            private void bLE() {
            }

            private void bLF() {
            }

            public static void lambda$M0B7PPeZKuiwY6SwSoTPGap-Izc(com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.4 autoTestFirmwareUpgradePresenter$40) {
                autoTestFirmwareUpgradePresenter$40.bLF();
            }

            @Override  // com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter$Callback
            public void onError(String s) {
            }

            @Override  // com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter$Callback
            public void onSucceed() {
            }
        }

    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradePresenter
    protected void N(Throwable throwable0) {
    }

    private void Uuuuuuuuu(String s, String s1) {
    }

    private void Uuuuuuuuuu(String s, String s1) {
        this.la("[" + s + "]:" + s1);
    }

    private void Vb() {
        this.la("start next loop");
        this.gAn = AutoUpgradeStep.gAH;
        this.bLl();
    }

    private void Www(String s, String s1, String s2) {

        class com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.3 implements com.dji.industry.pilot.upgrade2.autotest.traceroute.TraceRouter.Callback {
            final AutoTestFirmwareUpgradePresenter gAv;
            final String gAy;
            final String val$name;
            final String val$tag;

            com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.3(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0, String s, String s1, String s2) {
            }

            @Override  // com.dji.industry.pilot.upgrade2.autotest.traceroute.TraceRouter$Callback
            public void onResult(List list0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ResultItem resultItem0) {
    }

    static ResultItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0) {
    }

    static Callback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0) {
        return autoTestFirmwareUpgradePresenter0.gAt;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0, String s) {
    }

    static Map Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0, String s) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResultItem resultItem0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0, String s) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0) {
    }

    static ResultItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0, ResultItem resultItem0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Callback autoTestFirmwareUpgradePresenter$Callback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResultItem resultItem0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback autoTestFirmwareUpgradePresenter$Callback0, UpgradeComponent upgradeComponent0, int v, DJIError dJIError0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0, int v, Callback autoTestFirmwareUpgradePresenter$Callback0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0, int v, boolean z) {
        autoTestFirmwareUpgradePresenter0.Kkkkkkkkkkkkkkkkkkk(v, z);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0, String s, String s1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0, int v, String s, String s1, FetchCompleteCallback fetchCompleteCallback0) {

        class com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.2 implements DJIDataCallBack {
            final AutoTestFirmwareUpgradePresenter gAv;
            final String gAw;
            final FetchCompleteCallback gAx;
            final DataCommonGetVersion val$dcgv;
            final String val$name;
            final String val$tag;

            com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.2(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0, DataCommonGetVersion dataCommonGetVersion0, String s, String s1, String s2, FetchCompleteCallback fetchCompleteCallback0) {
            }

            private void Kkkkkkkkkkkkkkkkkkkkkkkkkk(String s, String s1, String s2) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, Ccode ccode0) {
            }

            public static void lambda$_mzLKMNdAUDd0Aar-c0R17lXLgM(com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.2 autoTestFirmwareUpgradePresenter$20, String s, String s1, String s2) {
            }

            public static void lambda$zYG1Uk0oR_Sj0zG8-02xDZmC8NE(com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.2 autoTestFirmwareUpgradePresenter$20, String s, String s1, Ccode ccode0) {
                autoTestFirmwareUpgradePresenter$20.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, s1, ccode0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0, int v, String s, String s1, Callback autoTestFirmwareUpgradePresenter$Callback0, FetchCompleteCallback fetchCompleteCallback0) {

        class com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.5 implements DJIDataCallBack {
            final String gAD;
            final Callback gAE;
            final FetchCompleteCallback gAF;
            final AutoTestFirmwareUpgradePresenter gAv;
            final String gAw;
            final DataCommonGetVersion val$dcgv;
            final String val$name;

            com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.5(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0, DataCommonGetVersion dataCommonGetVersion0, String s, String s1, String s2, Callback autoTestFirmwareUpgradePresenter$Callback0, FetchCompleteCallback fetchCompleteCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeDynamicComponentChangeState upgradeDynamicComponentChangeState0, UpgradeComponent upgradeComponent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletableEmitter completableEmitter0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DeviceType deviceType0, int v, String s1, Callback autoTestFirmwareUpgradePresenter$Callback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, DeviceType deviceType0, int v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0, boolean z) {
        autoTestFirmwareUpgradePresenter0.gAl = z;
        return z;
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradePresenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareDownloadProgress firmwareDownloadProgress0) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradePresenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareUpgradeProgress firmwareUpgradeProgress0) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradePresenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeFirmwareState upgradeFirmwareState0) {
    }

    @Override  // dji.midware.link.DJILinkModeController$LinkModeListener
    public void aWW() {
        this.la("onNormalMode");
    }

    @Override  // dji.midware.link.DJILinkModeController$LinkModeListener
    public void aWX() {
    }

    static String access$000() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradePresenter
    public void bGg() {
    }

    private ResultItem bHi() {
    }

    private void bLA() {
        this.la("next loop");
        RxUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gAr);
        this.gBk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeViewModel.bMv().Wwwwwwwwwwwwwwwwwwwww(UpgradeViewState.INITIALIZING).bMw());
        this.gAr = AndroidSchedulers.eiu().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.AutoTestFirmwareUpgradePresenter.yjVnyQ1V7213jjJs1-TXcHQ6IOM(this), 60L, TimeUnit.SECONDS);
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradePresenter
    protected List bLh() {
    }

    public void bLi() {
    }

    public void bLj() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradePresenter
    protected void bLk() {
    }

    private void bLl() {
    }

    private void bLm() {
        if(this.dSY) {
            this.la("checkVersionStep 正常升级中，跳过。");
            return;
        }
        if(this.gAn == AutoUpgradeStep.gAI) {
            return;
        }
        this.gAn = AutoUpgradeStep.gAI;
        this.la("检查服务器版本中...");
        UpgradeLog.LOGD(AutoTestFirmwareUpgradePresenter.TAG, "延迟5秒检查版本");
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.AutoTestFirmwareUpgradePresenter.2wLbfyHCH04oLZGCs1a3hF-3fhA(this), 5000L, TimeUnit.MILLISECONDS));
    }

    private void bLn() {
    }

    private void bLo() {
    }

    private void bLp() {
    }

    private void bLq() {
        try {
            ProcessUtils.Wwwwwwwwwwwwwwwwwwwwwwwwww("reboot", 1000L);
        }
        catch(IOException iOException0) {
            iOException0.printStackTrace();
        }
        catch(InterruptedException interruptedException0) {
            interruptedException0.printStackTrace();
        }
        catch(TimeoutException timeoutException0) {
            timeoutException0.printStackTrace();
        }
    }

    private Completable bLr() {
        return Completable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.AutoTestFirmwareUpgradePresenter.Prqa9aWKi-FR5WQ4zBRxy6YF8UA(this));
    }

    public void bLs() {
        this.la("目前链路状态：" + DJILinkModeController.getInstance().dyN());
        if(DJILinkModeController.getInstance().dyN() == LinkMode.REVERSE) {
            this.la("开始恢复链路");
            DJILinkModeController.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new LinkModeSwitchCallBack() {
                final AutoTestFirmwareUpgradePresenter gAv;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            });
        }
    }

    private void bLt() {
        this.la("等待升级完成超时，开始下一次升级");
        this.gAq = false;
        this.gAn = AutoUpgradeStep.gAH;
        this.bLl();
    }

    private void bLu() {
    }

    private void bLv() {
    }

    private void bLw() throws Exception {
        this.bLl();
    }

    private void bLx() {
        this.la("重新开始");
        this.bLl();
    }

    private void bLy() throws Exception {
    }

    private void bLz() {
        this.bLs();
    }

    private void lA(String s) {
    }

    private void lB(String s) {
    }

    private void lC(String s) {
    }

    private void lD(String s) {
    }

    private void lE(String s) {
    }

    private void la(String s) {
    }

    public static void lambda$2wLbfyHCH04oLZGCs1a3hF-3fhA(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0) {
    }

    public static void lambda$8wPLOKFfZvnzC8uRAoIF5RJNn-M(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0) {
    }

    public static void lambda$BDMBKD8qUcJP9rTSK9kFntFIdYE(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0, String s) {
    }

    public static void lambda$IFshwkC2oHeUtEG4E3AnB8NTDVo(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0, DeviceType deviceType0, int v, String s, String s1, FetchCompleteCallback fetchCompleteCallback0) {
    }

    public static void lambda$LA5sxQf8biNaLzFP1XAjk71p9KQ(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0) {
    }

    public static void lambda$Prqa9aWKi-FR5WQ4zBRxy6YF8UA(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$RzfqxyS_0DfD_yEDrIgHEE9f2Ls(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0, CompletableEmitter completableEmitter0, Boolean boolean0) {
    }

    public static void lambda$ZCV49XCmY0QSvFIFb9HESEZEJ6w(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0) {
    }

    public static void lambda$fnTQuODxXm_uI3T5ekp_HZlCJFQ(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0, DeviceType deviceType0, int v, String s, String s1, Callback autoTestFirmwareUpgradePresenter$Callback0, FetchCompleteCallback fetchCompleteCallback0) {
    }

    public static void lambda$hp_tsu82M3U5eteA4zQ0y0LUIsk(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0) {
    }

    public static void lambda$omqVhUWMj3bZkHR2J8B9SYYA-UY(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0, String s) {
    }

    public static void lambda$pRM05cM7nILArMxBr47Wn-o06hU(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0) {
    }

    public static void lambda$p_tWUinHaPq1Ok1pwjJqIN7q9mE(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0) {
    }

    public static void lambda$swEEFrTqo1b0PQ9vWHFf-obEv98(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0, Callback autoTestFirmwareUpgradePresenter$Callback0, UpgradeComponent upgradeComponent0, int v, DJIError dJIError0) {
    }

    public static void lambda$uURLkgUL0Ee-1Sq5dRW2TkfbAAA(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0) {
    }

    public static void lambda$vKm-O9TYBu2bJp378R70ppdaV2o(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0, String s) {
    }

    public static void lambda$yjVnyQ1V7213jjJs1-TXcHQ6IOM(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0) {
    }

    private void lz(String s) {
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradePresenter
    public void onStop() {
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.FirmwareUpgradePresenter
    public void onUpgradeComponent(UpgradeComponent upgradeComponent0, UpgradeDynamicComponentChangeState upgradeDynamicComponentChangeState0) {
    }

    class com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.8 {
        static final int[] cQO;
        static final int[] gyj;

        static {
            com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.8.gyj = new int[FirmwareDownloadingProcessState.values().length];
            try {
                com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.8.gyj[FirmwareDownloadingProcessState.DOWNLOAD_FAILED.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.8.gyj[FirmwareDownloadingProcessState.DOWNLOAD_SUCCESSED.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.8.cQO = new int[FirmwareUpgradingProcessState.values().length];
            try {
                com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.8.cQO[FirmwareUpgradingProcessState.UPGRADE_FAILED.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.8.cQO[FirmwareUpgradingProcessState.TRANSFER_FAILED.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.8.cQO[FirmwareUpgradingProcessState.TRANSFER_SUCCESS.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.8.cQO[FirmwareUpgradingProcessState.UPGRADE_SUCCESS.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }


    class com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.1 implements Callback {
        final AutoTestFirmwareUpgradePresenter gAv;

        com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.1(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0) {
        }

        private void bLB() {
        }

        private void bLC() {
        }

        private void bLD() {
        }

        private void lF(String s) {
        }

        public static void lambda$K_trO2luB-Es0qexilOs87slGsQ(com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.1 autoTestFirmwareUpgradePresenter$10, String s) {
        }

        public static void lambda$T-htrYr2vgKro0xnNIzm6zBvmVI(com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.1 autoTestFirmwareUpgradePresenter$10) {
        }

        public static void lambda$YirSQyd_6M48u0JrgKlbwQ-2X3k(com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.1 autoTestFirmwareUpgradePresenter$10) {
        }

        public static void lambda$ykEndtnfwOvWC889wyHU48Tz1ZQ(com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.1 autoTestFirmwareUpgradePresenter$10) {
        }

        @Override  // com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter$Callback
        public void onError(String s) {
        }

        @Override  // com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter$Callback
        public void onSucceed() {
        }
    }


    class com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.6 extends UpgradeFirmwareListenerAdapter {
        final AutoTestFirmwareUpgradePresenter gAv;

        com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.6(AutoTestFirmwareUpgradePresenter autoTestFirmwareUpgradePresenter0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareUpgradeProgress firmwareUpgradeProgress0) {
        }

        @Override  // com.dji.industry.pilot.upgrade2.model.UpgradeFirmwareListenerAdapter
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeComponent upgradeComponent0, FirmwareUpgradeProgress firmwareUpgradeProgress0) {
        }

        public static void lambda$SQpBag8s06Tqoscaizs6SVjlPIc(com.dji.industry.pilot.upgrade2.firmware.AutoTestFirmwareUpgradePresenter.6 autoTestFirmwareUpgradePresenter$60, UpgradeComponent upgradeComponent0, FirmwareUpgradeProgress firmwareUpgradeProgress0) {
        }
    }

}

