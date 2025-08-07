package dji.sdksharedlib.hardware;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import dji.common.battery.BatteryOverview;
import dji.common.error.DJISDKCacheError;
import dji.internal.DJIComponentIndexMapper.ComponentType;
import dji.internal.DJIComponentIndexMapper;
import dji.log.DJILog;
import dji.midware.MidWare;
import dji.midware.component.DJIComponentManager.BaseStationType;
import dji.midware.component.DJIComponentManager.BatteryBoxComponentType;
import dji.midware.component.DJIComponentManager.CameraComponentType;
import dji.midware.component.DJIComponentManager.GimbalComponentType;
import dji.midware.component.DJIComponentManager.PayloadComponentType;
import dji.midware.component.DJIComponentManager.PlatformType;
import dji.midware.component.DJIComponentManager.RcComponentType;
import dji.midware.component.DJIComponentManager.SmartBatteryComponentType;
import dji.midware.component.DJIComponentManager;
import dji.midware.component.radar.DJIRadarDetectHelper;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DJIProductManager;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataDm368SetActiveTrackCamera;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.data.model.P3.DataSingleSetMainCameraBandwidthPercent;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DjiSharedPreferencesManager;
import dji.midware.util.DoubleCameraSupportUtil;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.UpdateStoreForGetterCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.airlink.DJIAirLinkAbstraction;
import dji.sdksharedlib.hardware.abstractions.mobilenetwork.DJIPM420MobileNetworkAbstraction;
import dji.sdksharedlib.hardware.abstractions.mobilenetwork.DJIPM420PROMobileNetworkAbstraction;
import dji.sdksharedlib.hardware.abstractions.mobilenetwork.DJIPM430MobileNetworkAbstraction;
import dji.sdksharedlib.hardware.abstractions.payload.DJIPayloadAbstraction;
import dji.sdksharedlib.hardware.abstractions.payload.DJISkyPort2PayloadAbstraction;
import dji.sdksharedlib.hardware.extension.DJISDKCacheAutoGetterVerifier;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISDKCacheListenerLayer;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue.Source;
import dji.sdksharedlib.store.DJISDKCacheParamValue.Status;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.TimerTask;

public class DJISDKCacheHWAbstractionLayer {
    public static class AbstractionChangeEvent {
    }

    protected final String TAG;
    public static final int XT2_IR_CAMERA_INDEX;
    protected static final String lMA;
    protected static final String lMB;
    protected static final String lMC;
    protected static final String lMD;
    protected static final String lME;
    protected static final String lMF;
    protected static final String lMG;
    private static final long lMH;
    private long lMI;
    private long lMJ;
    private DJISDKCacheError lMK;
    OnValueChangeListener lML;
    public Map lMM;
    protected DJISDKCacheAutoGetterVerifier lMN;
    private Runnable lMO;
    private int lMP;
    private boolean lMQ;
    private DJIParamAccessListener lMR;
    protected Runnable lMS;
    private TimerTask lMT;
    public static final int lMm;
    public static final int lMn;
    public static final int lMo;
    protected static final String lMp;
    protected static final String lMq;
    protected static final String lMr;
    protected static final String lMs;
    protected static final String lMt;
    protected static final String lMu;
    protected static final String lMv;
    protected static final String lMw;
    protected static final String lMx;
    protected static final String lMy;
    protected static final String lMz;
    protected DJISDKCacheStoreLayer storeLayer;

    protected void AX(String s) {
    }

    protected void Kkkkkkkkkkkkk(int v, String s) {
        synchronized(this) {
            SparseArray sparseArray0 = (SparseArray)this.lMM.get(s);
            if(sparseArray0 != null) {
                int v1 = sparseArray0.indexOfKey(v);
                if(v1 >= 0) {
                    DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0 = (DJISDKCacheHWAbstraction)sparseArray0.valueAt(v1);
                    dJISDKCacheHWAbstraction0.destroy();
                    this.storeLayer.Illlllllllllllll(s, dJISDKCacheHWAbstraction0.dRW());
                    sparseArray0.remove(v);
                }
            }
        }
    }

    private void Kkkkkkkkkkkkkkkkkkkkkk(ArrayList arrayList0) {
    }

    private void Ta(int v) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
    }

    private DJISDKCacheHWAbstraction Wwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
        DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheKey0);
        return dJISDKCacheHWAbstraction0 == null || (TextUtils.isEmpty(dJISDKCacheKey0.dXw())) ? dJISDKCacheHWAbstraction0 : dJISDKCacheHWAbstraction0.Wwwwwwwwwwwwww(dJISDKCacheKey0);
    }

    private DJISDKCacheHWAbstraction Wwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
    }

    private DJISDKCacheHWAbstraction Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0) {
        if(dJISDKCacheKey0 != null && dJISDKCacheKey0.dXv() != null) {
            Map map0 = this.lMM;
            if(map0 != null) {
                SparseArray sparseArray0 = (SparseArray)map0.get(dJISDKCacheKey0.dXv());
                return sparseArray0 == null ? null : ((DJISDKCacheHWAbstraction)sparseArray0.get(dJISDKCacheKey0.getIndex()));
            }
        }
        return null;
    }

    private ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryOverview[] arr_batteryOverview) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadComponentType dJIComponentManager$PayloadComponentType0, int v) {
        if(dJIComponentManager$PayloadComponentType0 == PayloadComponentType.SkyPort1) {
            try {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, "Payload", DJIPayloadAbstraction.class);
                return;
            label_3:
                if(dJIComponentManager$PayloadComponentType0 == PayloadComponentType.SkyPort2) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, "Payload", DJISkyPort2PayloadAbstraction.class);
                    return;
                }
            }
            catch(Exception exception0) {
                DJILog.e(this.TAG, "DJISDKCacheHWAbstractionLayer addAbstraction Exception  : Payload" + DJILog.exceptionToString(exception0), new Object[0]);
            }
            return;
        }
        goto label_3;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryOverview[] arr_batteryOverview) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, Class class0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJISDKCacheKey dJISDKCacheKey0, Status dJISDKCacheParamValue$Status0, Source dJISDKCacheParamValue$Source0, UpdateStoreForGetterCallback dJISDKCacheHWAbstraction$UpdateStoreForGetterCallback0) {
    }

    private DJISDKCacheHWAbstraction Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, String s) {
        return dJISDKCacheHWAbstraction0.toString() + "." + s;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraComponentType dJIComponentManager$CameraComponentType0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalComponentType dJIComponentManager$GimbalComponentType0, CameraComponentType dJIComponentManager$CameraComponentType0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlatformType dJIComponentManager$PlatformType0, CameraComponentType dJIComponentManager$CameraComponentType0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheHWAbstractionLayer dJISDKCacheHWAbstractionLayer0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, Object object0, UpdateStoreForGetterCallback dJISDKCacheHWAbstraction$UpdateStoreForGetterCallback0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheHWAbstractionLayer dJISDKCacheHWAbstractionLayer0, Object object0, DJISDKCacheKey dJISDKCacheKey0, Status dJISDKCacheParamValue$Status0, Source dJISDKCacheParamValue$Source0, UpdateStoreForGetterCallback dJISDKCacheHWAbstraction$UpdateStoreForGetterCallback0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJISDKCacheKey dJISDKCacheKey0, Status dJISDKCacheParamValue$Status0, Source dJISDKCacheParamValue$Source0, UpdateStoreForGetterCallback dJISDKCacheHWAbstraction$UpdateStoreForGetterCallback0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, Class class0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAirLinkAbstraction dJIAirLinkAbstraction0) {
        synchronized(this) {
            dJIAirLinkAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("AirLink", 0, this.storeLayer, this.lML);
            SparseArray sparseArray0 = new SparseArray();
            sparseArray0.put(0, dJIAirLinkAbstraction0);
            this.lMM.put("AirLink", sparseArray0);
            dJIAirLinkAbstraction0.dej();
            Iterator iterator0 = dJIAirLinkAbstraction0.dSi().values().iterator();
        label_7:
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                Iterator iterator1 = ((Map)object0).values().iterator();
                while(true) {
                    if(!iterator1.hasNext()) {
                        continue label_7;
                    }
                    Object object1 = iterator1.next();
                    ((DJISDKCacheHWAbstraction)object1).dej();
                }
            }
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, DJISDKCacheListenerLayer dJISDKCacheListenerLayer0) {
    }

    public void addMockAbstraction(int v, String s, Class class0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, s, class0);
    }

    private void caq() {
    }

    protected void dRA() {
    }

    private void dRB() {
    }

    private void dRC() {
    }

    private void dRD() {
    }

    private void dRE() {
    }

    private void dRF() {
    }

    private void dRG() {
    }

    private void dRH() {
        CameraComponentType dJIComponentManager$CameraComponentType0 = DJIComponentManager.getInstance().dmG();
        int v = DJIComponentIndexMapper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(1, ComponentType.CAMERA);
        CameraComponentType dJIComponentManager$CameraComponentType1 = DJIComponentManager.getInstance().Ir(v);
        DoubleCameraSupportUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIComponentManager$CameraComponentType1);
        DoubleCameraSupportUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIComponentManager$CameraComponentType0);
        DJISDKCacheKey dJISDKCacheKey0 = KeyHelper.getLightbridgeLinkKey("BandwidthAllocationForLeftCamera");
        if(dJIComponentManager$CameraComponentType1 != CameraComponentType.None && dJIComponentManager$CameraComponentType0 != CameraComponentType.None) {
            if(MidWare.bOJ.get() == null) {
                new DataSingleSetMainCameraBandwidthPercent().PO(5).start(new DJIDataCallBack(dJISDKCacheKey0) {
                    final DJISDKCacheKey gRL;
                    final DJISDKCacheHWAbstractionLayer lMU;

                    {
                        DJISDKCacheHWAbstractionLayer.this = dJISDKCacheHWAbstractionLayer0;
                        this.gRL = dJISDKCacheKey0;
                        super();
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                    }
                });
            }
            else {
                int v1 = DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Context)MidWare.bOJ.get()), "UserSetMainCameraBandwidthPercent", 5);
                new DataSingleSetMainCameraBandwidthPercent().PO(v1).start(new DJIDataCallBack(v1, dJISDKCacheKey0) {
                    final DJISDKCacheKey gRL;
                    final DJISDKCacheHWAbstractionLayer lMU;
                    final int lMV;

                    {
                        DJISDKCacheHWAbstractionLayer.this = dJISDKCacheHWAbstractionLayer0;
                        this.lMV = v;
                        this.gRL = dJISDKCacheKey0;
                        super();
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                    }
                });
            }
            DataDm368SetActiveTrackCamera dataDm368SetActiveTrackCamera0 = new DataDm368SetActiveTrackCamera();
            ((DataDm368SetActiveTrackCamera)dataDm368SetActiveTrackCamera0.setReceiverId(dataDm368SetActiveTrackCamera0.Illlllllllllllllllllllllllll(DJIProductManager.getInstance().dpo()), DataDm368SetActiveTrackCamera.class)).Kkkkkkkkkkkkkkkkkkkkkkkkkk(DataCameraGetPushStateInfo.getInstance().getCameraType(0)).start(null);
            DoubleCameraSupportUtil.Sj(0);
            return;
        }
        if(!dJIComponentManager$CameraComponentType1.equals(CameraComponentType.None)) {
            new DataSingleSetMainCameraBandwidthPercent().PO(0).start(new DJIDataCallBack(dJISDKCacheKey0) {
                final DJISDKCacheKey gRL;
                final DJISDKCacheHWAbstractionLayer lMU;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            });
            DataDm368SetActiveTrackCamera dataDm368SetActiveTrackCamera1 = new DataDm368SetActiveTrackCamera();
            ((DataDm368SetActiveTrackCamera)dataDm368SetActiveTrackCamera1.setReceiverId(dataDm368SetActiveTrackCamera1.Illlllllllllllllllllllllllll(DJIProductManager.getInstance().dpo()), DataDm368SetActiveTrackCamera.class)).Kkkkkkkkkkkkkkkkkkkkkkkkkk(DataCameraGetPushStateInfo.getInstance().getCameraType(2)).start(null);
            DoubleCameraSupportUtil.Sj(2);
            return;
        }
        if(!dJIComponentManager$CameraComponentType0.equals(CameraComponentType.None)) {
            new DataSingleSetMainCameraBandwidthPercent().PO(10).start(new DJIDataCallBack(dJISDKCacheKey0) {
                final DJISDKCacheKey gRL;
                final DJISDKCacheHWAbstractionLayer lMU;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            });
            DataDm368SetActiveTrackCamera dataDm368SetActiveTrackCamera2 = new DataDm368SetActiveTrackCamera();
            ((DataDm368SetActiveTrackCamera)dataDm368SetActiveTrackCamera2.setReceiverId(dataDm368SetActiveTrackCamera2.Illlllllllllllllllllllllllll(DJIProductManager.getInstance().dpo()), DataDm368SetActiveTrackCamera.class)).Kkkkkkkkkkkkkkkkkkkkkkkkkk(DataCameraGetPushStateInfo.getInstance().getCameraType(0)).start(null);
            DoubleCameraSupportUtil.Sj(0);
        }
    }

    private void dRI() {
        this.AX("Diagnostics");
        this.dRJ();
    }

    protected void dRJ() {
    }

    private void dRK() {
    }

    private void dRL() {
    }

    private void dRM() {
    }

    private void dRN() {
    }

    private void dRO() {
    }

    private void dRP() {
    }

    private void dRQ() {
    }

    protected void dRR() {
    }

    private void dRS() {
    }

    protected void dRT() {
        switch(dji.sdksharedlib.hardware.DJISDKCacheHWAbstractionLayer.9.kfO[DataOsdGetPushCommon.getInstance().getDroneType().ordinal()]) {
            case 1: {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(1, "MobileNetwork", DJIPM420MobileNetworkAbstraction.class);
                return;
            }
            case 2: 
            case 3: {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(1, "MobileNetwork", DJIPM420PROMobileNetworkAbstraction.class);
                return;
            }
            case 4: {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(1, "MobileNetwork", DJIPM430MobileNetworkAbstraction.class);
                return;
            }
            default: {
                return;
            }
        }
    }

    protected void dRU() {
    }

    public DJISDKCacheAutoGetterVerifier dRV() {
    }

    private void dRh() {
    }

    private void dRi() {
    }

    private void dRj() {
    }

    private void dRk() {
    }

    private void dRl() {
    }

    private void dRm() {
    }

    private void dRn() {
        this.dRp();
    }

    private void dRo() {
    }

    private void dRp() {
    }

    private void dRq() {
    }

    private void dRr() {
        this.AX("AirLink");
        this.ddW();
    }

    private void dRs() {
    }

    private void dRt() {
    }

    protected void dRu() {
        SparseArray sparseArray0 = DJIComponentManager.getInstance().dmN();
        if(sparseArray0 != null && sparseArray0.size() != 0) {
            for(int v = 0; v < sparseArray0.size(); ++v) {
                try {
                    int v1 = sparseArray0.keyAt(v);
                    PayloadComponentType dJIComponentManager$PayloadComponentType0 = DJIComponentManager.getInstance().Is(v1);
                    int v2 = DJIComponentIndexMapper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIComponentManager$PayloadComponentType0, v1);
                    if(dJIComponentManager$PayloadComponentType0 != PayloadComponentType.None && v2 >= 0) {
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIComponentManager$PayloadComponentType0, v2);
                    }
                }
                catch(Exception exception0) {
                    DJILog.e(this.TAG, "DJISDKCacheHWAbstractionLayer addAbstraction Exception  : Payload id " + DJILog.exceptionToString(exception0), new Object[0]);
                }
            }
            return;
        }
        DJILog.d(this.TAG, "addPayloadAbstraction componentIdxSet = null or length = 0", new Object[0]);
    }

    private void dRv() {
    }

    private void dRw() {
    }

    protected void dRx() {
    }

    private void dRy() {
    }

    private void dRz() {
    }

    protected void ddR() {
    }

    protected void ddS() {
    }

    protected void ddT() {
    }

    protected void ddU() {
    }

    protected void ddV() {
        SparseArray sparseArray0 = DJIComponentManager.getInstance().dmI();
        if(sparseArray0 != null && sparseArray0.size() != 0) {
            for(int v = 0; v < sparseArray0.size(); ++v) {
                int v1 = sparseArray0.keyAt(v);
                GimbalComponentType dJIComponentManager$GimbalComponentType0 = DJIComponentManager.getInstance().It(v1);
                CameraComponentType dJIComponentManager$CameraComponentType0 = DJIComponentManager.getInstance().Ir(v1);
                int v2 = DJIComponentIndexMapper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, ComponentType.GIMBAL);
                if(dJIComponentManager$GimbalComponentType0 != null && v2 >= 0) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIComponentManager$GimbalComponentType0, dJIComponentManager$CameraComponentType0, v2);
                }
            }
            return;
        }
        DJILog.d(this.TAG, "addGimbalAbstraction componentIdxSet = null or length = 0", new Object[0]);
    }

    protected void ddW() {
    }

    protected void ddX() {
    }

    public void destroy() {
    }

    public void getValue(DJISDKCacheKey dJISDKCacheKey0, DJIGetCallback dJIGetCallback0) {
    }

    public boolean isKeySupported(DJISDKCacheKey dJISDKCacheKey0) {
    }

    public void lambda$new$0$DJISDKCacheHWAbstractionLayer(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    public void onEvent3BackgroundThread(BaseStationType dJIComponentManager$BaseStationType0) {
    }

    public void onEvent3BackgroundThread(BatteryBoxComponentType dJIComponentManager$BatteryBoxComponentType0) {
    }

    public void onEvent3BackgroundThread(CameraComponentType dJIComponentManager$CameraComponentType0) {
    }

    public void onEvent3BackgroundThread(GimbalComponentType dJIComponentManager$GimbalComponentType0) {
    }

    public void onEvent3BackgroundThread(PayloadComponentType dJIComponentManager$PayloadComponentType0) {
    }

    public void onEvent3BackgroundThread(PlatformType dJIComponentManager$PlatformType0) {
    }

    public void onEvent3BackgroundThread(RcComponentType dJIComponentManager$RcComponentType0) {
    }

    public void onEvent3BackgroundThread(SmartBatteryComponentType dJIComponentManager$SmartBatteryComponentType0) {
    }

    public void onEvent3BackgroundThread(DJIRadarDetectHelper dJIRadarDetectHelper0) {
    }

    public void performAction(DJISDKCacheKey dJISDKCacheKey0, DJIActionCallback dJIActionCallback0, Object[] arr_object) {
    }

    public void setValue(DJISDKCacheKey dJISDKCacheKey0, Object object0, DJISetCallback dJISetCallback0) {
    }

    class dji.sdksharedlib.hardware.DJISDKCacheHWAbstractionLayer.2 implements Runnable {
        final DJISDKCacheHWAbstractionLayer lMU;

        dji.sdksharedlib.hardware.DJISDKCacheHWAbstractionLayer.2(DJISDKCacheHWAbstractionLayer dJISDKCacheHWAbstractionLayer0) {
        }

        @Override
        public void run() {
            DJISDKCacheHWAbstractionLayer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lMU);
        }
    }


    class dji.sdksharedlib.hardware.DJISDKCacheHWAbstractionLayer.7 implements Runnable {
        final DJISDKCacheHWAbstractionLayer lMU;

        dji.sdksharedlib.hardware.DJISDKCacheHWAbstractionLayer.7(DJISDKCacheHWAbstractionLayer dJISDKCacheHWAbstractionLayer0) {
        }

        @Override
        public void run() {
        }
    }


    class dji.sdksharedlib.hardware.DJISDKCacheHWAbstractionLayer.8 extends TimerTask {
        final DJISDKCacheHWAbstractionLayer lMU;

        dji.sdksharedlib.hardware.DJISDKCacheHWAbstractionLayer.8(DJISDKCacheHWAbstractionLayer dJISDKCacheHWAbstractionLayer0) {
        }

        @Override
        public void run() {
        }
    }


    class dji.sdksharedlib.hardware.DJISDKCacheHWAbstractionLayer.9 {
        static final int[] $SwitchMap$dji$midware$component$DJIComponentManager$BaseStationType;
        static final int[] $SwitchMap$dji$midware$component$DJIComponentManager$CameraComponentType;
        static final int[] $SwitchMap$dji$midware$component$DJIComponentManager$GimbalComponentType;
        static final int[] $SwitchMap$dji$midware$component$DJIComponentManager$PlatformType;
        static final int[] $SwitchMap$dji$midware$component$DJIComponentManager$RcComponentType;
        static final int[] kfO;
        static final int[] lMW;

        static {
        }
    }


    class dji.sdksharedlib.hardware.DJISDKCacheHWAbstractionLayer.1 implements OnValueChangeListener {
        final DJISDKCacheHWAbstractionLayer lMU;

        dji.sdksharedlib.hardware.DJISDKCacheHWAbstractionLayer.1(DJISDKCacheHWAbstractionLayer dJISDKCacheHWAbstractionLayer0) {
        }

        @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$OnValueChangeListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJISDKCacheKey dJISDKCacheKey0) {
        }

        @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$OnValueChangeListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJISDKCacheKey dJISDKCacheKey0) {
            DJISDKCacheHWAbstractionLayer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lMU, object0, dJISDKCacheKey0, Status.Valid, Source.Set, null);
        }

        @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$OnValueChangeListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJISDKCacheKey dJISDKCacheKey0, UpdateStoreForGetterCallback dJISDKCacheHWAbstraction$UpdateStoreForGetterCallback0) {
        }
    }

}

