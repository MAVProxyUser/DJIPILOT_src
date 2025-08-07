package com.dji.industry.pilot.utils;

import android.text.TextUtils;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.data.repository.AircraftDataRepository;
import com.dji.industry.pilot.data.repository.RemoteControllerDataRepository;
import com.dji.industry.pilot.domain.event.DataUpgradeIgnoreEvent;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.domain.model.RemoteControllerMode;
import com.hwangjr.rxbus.RxBus;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.product.Model;
import dji.common.remotecontroller.RCMode;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.KeyListener;
import dji.log.DJILog;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public class GlobalParamsManager {
    static class SingleHolder {
        private static GlobalParamsManager gEn;

        static {
        }

        static GlobalParamsManager bNT() {
        }
    }

    private static final String TAG;
    private DJIKey cUM;
    private KeyListener cUN;
    private KeyManager cUP;
    private Model dFC;
    private double dHO;
    private double dHP;
    private RemoteControllerMode dLJ;
    private CompositeDisposable dTP;
    private DJIKey dtv;
    private DJIKey dzJ;
    private String eFQ;
    private volatile CameraMode eUn;
    private volatile CameraMode eUo;
    private boolean eYY;
    private DJIKey fEg;
    private DJIKey fEh;
    private DJIKey fwN;
    private String fwS;
    private float fxV;
    private RemoteControllerDataRepository gDL;
    private AircraftDataRepository gDM;
    private boolean gDN;
    private boolean gDO;
    private boolean gDP;
    private boolean gDQ;
    private boolean gDR;
    private int gDS;
    private boolean gDT;
    private DJIKey gDU;
    private DJIKey gDV;
    private DJIKey gDW;
    private DJIKey gDX;
    private KeyListener gDY;
    private KeyListener gDZ;
    private KeyListener gEa;
    private KeyListener gEb;
    private KeyListener gEc;
    private KeyListener gEd;
    private KeyListener gEe;
    private KeyListener gEf;
    private KeyListener gEg;
    private Disposable gEh;
    private String gEi;
    private boolean gEj;
    private boolean gEk;
    private int gEl;
    private int gEm;
    private boolean isRcConnected;
    private String mFlycSn;

    private GlobalParamsManager() {
    }

    GlobalParamsManager(com.dji.industry.pilot.utils.GlobalParamsManager.1 globalParamsManager$10) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkk(Object object0, Object object1) {
        if(object1 == null) {
            LogUtil.d("GlobalParamsManager", "initFlySnKeyListener mFlycSn is null");
            return;
        }
        String s = String.valueOf(object1);
        if(!TextUtils.isEmpty(s)) {
            this.mFlycSn = s;
        }
        LogUtil.d("GlobalParamsManager", "initFlySnKeyListener newValue:" + s);
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkkk(Object object0, Object object1) {
    }

    private void Www(Object object0, Object object1) {
        if(object1 == null) {
            return;
        }
        this.gDP = ((Boolean)object1).booleanValue();
        LogUtil.d("GlobalParamsManager", "initMonitorOnListener:" + this.gDP);
    }

    private void Wwww(Object object0, Object object1) {
    }

    private void Wwwww(Object object0, Object object1) {
    }

    private void Wwwwww(Object object0, Object object1) {
    }

    private void Wwwwwww(Object object0, Object object1) {
    }

    private void Wwwwwwww(Object object0, Object object1) {
    }

    private void Wwwwwwwww(Object object0, Object object1) {
    }

    private void Wwwwwwwwww(Object object0, Object object1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Boolean boolean0) throws Exception {
        if(((RCMode)object0) != null) {
            this.dLJ = this.agy();
            DJILog.logWriteD("GlobalParamsManager", "current rcmode = " + this.dLJ + ", rcmode = " + ((RCMode)object0) + ", rcmode.value = " + ((RCMode)object0).value(), "RCMenuPresenter");
            RxBus.aWN().post(this.dLJ);
        }
    }

    public boolean aZM() {
    }

    public RemoteControllerMode agy() {
    }

    public String bCL() {
        return this.eFQ;
    }

    public String bNA() {
        return this.mFlycSn;
    }

    public String bNB() {
    }

    public boolean bNC() {
    }

    public boolean bND() {
    }

    public boolean bNE() {
    }

    public boolean bNF() {
    }

    public boolean bNG() {
    }

    public String bNH() {
    }

    public boolean bNI() {
        return this.gEj;
    }

    public boolean bNJ() {
    }

    public Model bNK() {
    }

    public double bNL() {
    }

    public double bNM() {
    }

    public float bNN() {
    }

    public boolean bNO() {
    }

    public boolean bNP() {
    }

    public int bNQ() {
    }

    public int bNR() {
    }

    public int bNS() {
    }

    public CameraMode bNw() {
    }

    public CameraMode bNx() {
    }

    private void bNy() {
    }

    public boolean bNz() {
    }

    private void clearData() {
    }

    public void destroy() {
    }

    public static GlobalParamsManager getInstance() {
        return SingleHolder.bNT();
    }

    public void init() {
        if(!this.eYY) {
            this.eYY = true;
            RxBus.aWN().register(this);
        }
        this.initKeyListener();
    }

    private void initKeyListener() {
    }

    public void lY(String s) {
    }

    public static void lambda$7upTiAF6ZXXFsCzI_uvL8Iz5IPw(GlobalParamsManager globalParamsManager0, Object object0, Object object1) {
    }

    public static void lambda$BcD2_Ku_-eGB_EXHhVxblfbIbGY(GlobalParamsManager globalParamsManager0, Object object0, Object object1) {
        globalParamsManager0.Wwww(object0, object1);
    }

    public static void lambda$EMoyB_C6niwbLmoi_nz-ek4CJoI(GlobalParamsManager globalParamsManager0, Object object0, Object object1) {
    }

    public static void lambda$HiVAeQfTnNqrZbHj6rbf55GIIFI(GlobalParamsManager globalParamsManager0, Object object0, Object object1) {
    }

    public static void lambda$MTLmc-oXRTwv0IWZrekDCUhqTbI(GlobalParamsManager globalParamsManager0, Object object0, Object object1) {
    }

    public static void lambda$ZsPdcwemdLvjf06x4bTy23wRIeg(GlobalParamsManager globalParamsManager0, Object object0, Object object1) {
    }

    public static void lambda$kCklj81waZOveNqJ3l4b9g8l5v4(GlobalParamsManager globalParamsManager0, Object object0, Object object1) {
    }

    public static void lambda$lfDA_zJlWZnDYBQE8Cez4H1ca9g(GlobalParamsManager globalParamsManager0, Object object0, Boolean boolean0) {
        globalParamsManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, boolean0);
    }

    public static void lambda$w3TRy_rIU7mEJP_8Nv45ckuJBGI(GlobalParamsManager globalParamsManager0, Object object0, Object object1) {
    }

    public static void lambda$zcoQSJnr9zkvSsxhlC5PV9pu98s(GlobalParamsManager globalParamsManager0, Object object0, Object object1) {
    }

    public void lj(boolean z) {
        this.gDN = z;
    }

    public void lk(boolean z) {
    }

    public void ll(boolean z) {
        this.gEk = z;
    }

    public void lm(boolean z) {
    }

    public void ln(boolean z) {
    }

    public void onEventDbUpgradeIgnore(DataUpgradeIgnoreEvent dataUpgradeIgnoreEvent0) {
    }

    @Subscribe(tags = {@Tag("drone_connection_changed")}, thread = EventThread.MAIN_THREAD)
    public void onEventDroneConnectedChanged(DroneEvent droneEvent0) {
        this.gDO = this.gDM.acg();
        this.isRcConnected = this.gDL.isConnected();
        if(!this.gDO) {
            this.gDT = false;
        }
    }

    public void onEventLoginEventIn(SimpleEvent simpleEvent0) {
    }

    public void onEventLoginEventOut(SimpleEvent simpleEvent0) {
    }

    public void unInit() {
    }

    public void xk(int v) {
    }

    public void xl(int v) {
    }

    public void xm(int v) {
    }

    class com.dji.industry.pilot.utils.GlobalParamsManager.1 {
    }

}

