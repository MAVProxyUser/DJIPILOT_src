package com.dji.industry.pilot.upgrade.database;

import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager;
import com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager;
import com.dji.industry.pilot.upgrade2.autotest.model.ResultItem;
import com.dji.industry.pilot.upgrade2.autotest.model.TestRecord;
import com.dji.industry.pilot.upgrade2.autotest.model.UpgradeConfig;
import dji.data.upgrade.interfaces.DJIDataUpgradeListener.DataFailReason;
import dji.data.upgrade.interfaces.DJIDataUpgradeListener;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.link.DJILinkModeController;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.text.SimpleDateFormat;
import java.util.List;

public class AutoTestDataUpgradePresenter implements Presenter {
    private static final String TAG;
    private AircraftRepository dJo;
    private DJIDataUpgradeListener eFX;
    private long gfd;
    private static final SimpleDateFormat gtN;
    private View gtO;
    private FirmwareAutoTestManager gtP;
    private UpgradeConfig gtQ;
    private TestRecord gtR;
    private ResultItem gtS;
    private String gtT;
    private long gtU;
    private DatabaseUpgradeManager gtV;
    private long gtW;
    private long gtX;
    private int gtY;
    private CompositeDisposable mCompositeDisposable;
    private long mStartTime;

    static {
    }

    public AutoTestDataUpgradePresenter(View dataUpgradeContract$View0, DatabaseUpgradeManager databaseUpgradeManager0, AircraftRepository aircraftRepository0, FirmwareAutoTestManager firmwareAutoTestManager0) {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.DataUpgradeContract$Presenter
    public void Wwwwww(boolean z, boolean z1) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwww(AutoTestDataUpgradePresenter autoTestDataUpgradePresenter0) {
        return autoTestDataUpgradePresenter0.mCompositeDisposable;
    }

    static FirmwareAutoTestManager Wwwwwwwwwwwwwwwwwwwwwwww(AutoTestDataUpgradePresenter autoTestDataUpgradePresenter0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwww(AutoTestDataUpgradePresenter autoTestDataUpgradePresenter0) {
    }

    static TestRecord Wwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestDataUpgradePresenter autoTestDataUpgradePresenter0) {
    }

    static ResultItem Wwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestDataUpgradePresenter autoTestDataUpgradePresenter0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestDataUpgradePresenter autoTestDataUpgradePresenter0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestDataUpgradePresenter autoTestDataUpgradePresenter0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestDataUpgradePresenter autoTestDataUpgradePresenter0) {
        return autoTestDataUpgradePresenter0.gfd;
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestDataUpgradePresenter autoTestDataUpgradePresenter0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestDataUpgradePresenter autoTestDataUpgradePresenter0) {
        return autoTestDataUpgradePresenter0.gtY;
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestDataUpgradePresenter autoTestDataUpgradePresenter0, long v) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestDataUpgradePresenter autoTestDataUpgradePresenter0) {
        return autoTestDataUpgradePresenter0.gtX;
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestDataUpgradePresenter autoTestDataUpgradePresenter0, long v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResultItem resultItem0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestDataUpgradePresenter autoTestDataUpgradePresenter0, int v) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestDataUpgradePresenter autoTestDataUpgradePresenter0, long v) {
    }

    static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestDataUpgradePresenter autoTestDataUpgradePresenter0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestDataUpgradePresenter autoTestDataUpgradePresenter0, ResultItem resultItem0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestDataUpgradePresenter autoTestDataUpgradePresenter0, String s) {
        autoTestDataUpgradePresenter0.la(s);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoTestDataUpgradePresenter autoTestDataUpgradePresenter0, String s, DeviceType deviceType0, int v, int v1, int v2) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResultItem resultItem0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, DeviceType deviceType0, int v, int v1, int v2) {

        class com.dji.industry.pilot.upgrade.database.AutoTestDataUpgradePresenter.2 implements DJIDataCallBack {
            final DeviceType bGW;
            final AutoTestDataUpgradePresenter gtZ;
            final int gua;
            final int gub;
            final int guc;
            final DataCommonGetVersion val$dcgv;
            final String val$name;

            com.dji.industry.pilot.upgrade.database.AutoTestDataUpgradePresenter.2(AutoTestDataUpgradePresenter autoTestDataUpgradePresenter0, DataCommonGetVersion dataCommonGetVersion0, String s, DeviceType deviceType0, int v, int v1, int v2) {
            }

            private void Uuuuuuuuuuu(String s, String s1) {
            }

            private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Ccode ccode0) {
            }

            public static void lambda$Bp4hwX_Zu91RcQrQqZmfl1NK5X8(com.dji.industry.pilot.upgrade.database.AutoTestDataUpgradePresenter.2 autoTestDataUpgradePresenter$20, String s, Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                String s = this.val$dcgv.getFirmVer(".");
                AndroidSchedulers.eiu().Wwwwwwwwwwwwww(new -..Lambda.AutoTestDataUpgradePresenter.2.sx1cy446gOLdKCo7FypdfQY1rRM(this, this.val$name, s));
                AutoTestDataUpgradePresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gtZ, this.val$name, this.bGW, this.gua, this.gub + 1, this.guc);
            }
        }

    }

    @Override  // com.dji.industry.pilot.upgrade.database.DataUpgradeContract$Presenter
    public void bHh() {
    }

    private ResultItem bHi() {
    }

    private void bHj() {
        this.la("翻转状态: " + DJILinkModeController.getInstance().dyN());
        this.bHk();
    }

    private void bHk() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("飞控版本", DeviceType.FLYC, 0, 1, 1);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("遥控器升级中心", DeviceType.DM368_G, 0, 1, 1);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("地面端pigeon dji sys", DeviceType.DM368_G, 1, 1, 1);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("djilink", DeviceType.APP, 5, 1, 1);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("天空端pigeon hdvt", DeviceType.OFDM, 0, 1, 1);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("ME1E dji sys", DeviceType.DM368, 1, 1, 1);
    }

    private void bHl() {
    }

    static String bHm() {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.DataUpgradeContract$Presenter
    public boolean isRemoteOK() {
    }

    @Override  // com.dji.industry.pilot.upgrade.database.DataUpgradeContract$Presenter
    public boolean isUpgrading() {
    }

    private void la(String s) {
    }

    public static void lambda$s9T3hKrits-py6WqkSd6kOlwITA(AutoTestDataUpgradePresenter autoTestDataUpgradePresenter0, String s) {
    }

    public static void lambda$wXCDv1PeN9p4lD29dCIt_bUC-g0(AutoTestDataUpgradePresenter autoTestDataUpgradePresenter0) {
        autoTestDataUpgradePresenter0.bHl();
    }

    private void lb(String s) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {

        class com.dji.industry.pilot.upgrade.database.AutoTestDataUpgradePresenter.1 implements DJIDataUpgradeListener {
            final AutoTestDataUpgradePresenter gtZ;

            com.dji.industry.pilot.upgrade.database.AutoTestDataUpgradePresenter.1(AutoTestDataUpgradePresenter autoTestDataUpgradePresenter0) {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, int v) {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFailReason dJIDataUpgradeListener$DataFailReason0) {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void aSv() {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void aSw() {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void aSx() {
            }

            private void bgr() {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void gS(boolean z) {
            }

            public static void lambda$UuZCk4-UctpRxCoB5hNtQbivfQI(com.dji.industry.pilot.upgrade.database.AutoTestDataUpgradePresenter.1 autoTestDataUpgradePresenter$10) {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void onStart() {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void onSuccess() {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void qd(int v) {
            }

            @Override  // dji.data.upgrade.interfaces.DJIDataUpgradeListener
            public void qe(int v) {
            }
        }

    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

