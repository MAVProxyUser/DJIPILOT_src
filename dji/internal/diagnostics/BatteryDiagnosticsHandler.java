package dji.internal.diagnostics;

import dji.midware.data.model.P3.DataCenterGetPushBatteryCommon;
import dji.midware.data.model.P3.DataFlycGetPushSmartBattery;
import dji.midware.data.model.P3.DataSmartBatteryGetPushDynamicData;
import dji.midware.data.model.P3.DataSmartBatteryGetStaticData;
import dji.sdk.base.DJIDiagnostics;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class BatteryDiagnosticsHandler extends DiagnosticsBaseHandler implements DJIParamAccessListener {
    private static final int FLAG_DISCHARGE;
    private static final int FLAG_FIRSTLEVEL_CURRENT;
    private static final int FLAG_FIRSTLEVEL_LOWTEMP;
    private static final int FLAG_FIRSTLEVEL_OVERTEMP;
    private static final int FLAG_INVALID;
    private static final int FLAG_REPLACE;
    private static final int FLAG_SECONDLEVEL_CURRENT;
    private static final int FLAG_SECONDLEVEL_LOWTEMP;
    private static final int FLAG_SECONDLEVEL_OVERTEMP;
    private static final int FLAG_SHORT_CIRCUIT;
    private static final int FLAG_UNDER_VOLTAGE;
    private static final int FLAG_WATCHDOG_RESET;
    private String TAG;
    private boolean isSingleBattery;
    private boolean jtA;
    private boolean jtB;
    private boolean jtC;
    private boolean jtD;
    private boolean jtE;
    private boolean jtF;
    private boolean jtG;
    private boolean jtH;
    private boolean jtI;
    private boolean jtJ;
    private DJISDKCacheKey jtK;
    private DJISDKCacheKey jtL;
    private DataSmartBatteryGetStaticData jtM;
    private DataSmartBatteryGetStaticData jtN;
    private static final int jtj;
    private static final int jtk;
    private static final int jtl;
    private static final int jtm;
    private static final int jtn;
    private static final int jto;
    private static final int jtp;
    private static final int jtq;
    private boolean jtr;
    private boolean jts;
    private boolean jtt;
    private boolean jtu;
    private boolean jtv;
    private boolean jtw;
    private boolean jtx;
    private boolean jty;
    private boolean jtz;

    public BatteryDiagnosticsHandler(DiagnosticsHandlerUpdateObserver diagnosticsHandlerUpdateObserver0) {
    }

    private void Gr(int v) {
    }

    private boolean Gs(int v) {
        switch(v) {
            case 0: {
                return this.jtM != null && (CacheHelper.toBool(CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getBatteryKey(0, "Connection"))));
            }
            case 1: {
                return this.jtN != null && (CacheHelper.toBool(CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getBatteryKey(1, "Connection"))));
            }
            default: {
                return false;
            }
        }
    }

    @Override  // dji.internal.diagnostics.DiagnosticsBaseHandler
    public List cZh() {
    }

    private void cZi() {
    }

    private void cZj() {
    }

    @Override  // dji.internal.diagnostics.DiagnosticsBaseHandler
    public void onCreate() {
    }

    @Override  // dji.internal.diagnostics.DiagnosticsBaseHandler
    public void onDestroy() {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCenterGetPushBatteryCommon dataCenterGetPushBatteryCommon0) {
        if(!dataCenterGetPushBatteryCommon0.isGetted()) {
            return;
        }
        this.Gr(dataCenterGetPushBatteryCommon0.getErrorType());
        if(!DiagnosticsBaseHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new boolean[]{this.jtr, this.jtt, this.jtv, this.jtx, this.jtz}, new boolean[]{this.jts, this.jtu, this.jtw, this.jty, this.jtA})) {
            if(DataFlycGetPushSmartBattery.getInstance().isGetted()) {
                this.isSingleBattery = DataFlycGetPushSmartBattery.getInstance().getIsSingleBatteryMode();
                this.jtC = DataFlycGetPushSmartBattery.getInstance().getIsFakeSingleBatteryMode();
                this.jtB = this.isSingleBattery;
                this.jtD = this.jtC;
            }
            this.cZm();
            List list0 = this.cZh();
            if(list0 != null) {
                for(Object object0: list0) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("BatteryCommonPush " + ((DJIDiagnostics)object0).getReason(), DataCenterGetPushBatteryCommon.getInstance());
                }
            }
        }
        this.jts = this.jtr;
        this.jtu = this.jtt;
        this.jtw = this.jtv;
        this.jty = this.jtx;
        this.jtA = this.jtz;
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataFlycGetPushSmartBattery dataFlycGetPushSmartBattery0) {
        if(dataFlycGetPushSmartBattery0.getRecDataLen() != 0) {
            this.isSingleBattery = dataFlycGetPushSmartBattery0.getIsSingleBatteryMode();
            this.jtC = dataFlycGetPushSmartBattery0.getIsFakeSingleBatteryMode();
            if(this.jtC != this.jtD || this.isSingleBattery != this.jtB) {
                if(DataCenterGetPushBatteryCommon.getInstance().isGetted()) {
                    this.Gr(DataCenterGetPushBatteryCommon.getInstance().getErrorType());
                    this.jts = this.jtr;
                    this.jtu = this.jtt;
                    this.jtw = this.jtv;
                    this.jty = this.jtx;
                    this.jtA = this.jtz;
                }
                this.cZm();
                List list0 = this.cZh();
                if(list0 != null) {
                    for(Object object0: list0) {
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("SmartBatteryPush " + ((DJIDiagnostics)object0).getReason(), DataFlycGetPushSmartBattery.getInstance());
                    }
                }
            }
            this.jtB = this.isSingleBattery;
            this.jtD = this.jtC;
        }
    }

    public void onEvent3BackgroundThread(DataSmartBatteryGetPushDynamicData dataSmartBatteryGetPushDynamicData0) {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }
}

