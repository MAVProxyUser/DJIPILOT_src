package com.dji.active.controller;

import com.dji.active.ActivateStatusEvent;
import com.dji.active.ActivateUtils;
import com.dji.active.IActiveInject;
import com.dji.active.ui.ActivateDataManager;
import dji.midware.component.DJIComponentManager.PlatformType;
import dji.midware.component.DJIComponentManager.RcComponentType;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.data.model.P3.DataCameraActiveStatus;
import dji.midware.data.model.P3.DataCameraGetSensorID;
import dji.midware.data.model.P3.DataCommonGetDeviceSerialNumber;
import dji.midware.data.model.P3.DataCommonGetSNOfMavicRC;
import dji.midware.data.model.P3.DataEagleActiveStatus;
import dji.midware.data.model.P3.DataFlycActiveStatus;
import dji.midware.data.model.P3.DataOsdActiveStatus;
import dji.midware.data.model.common.DataCommonActiveGetVer;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import dji.midware.util.RepeatDataBase;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DjiSnManager extends Enum {
    public static final enum DjiSnManager Instance;
    private static final String TAG;
    private IActiveInject activeInject;
    public static long activeTime;
    private static final DjiSnManager[] bIQ;
    private DataCameraActiveStatus cameraActiveStatus;
    public static String cameraSn;
    private DataFlycActiveStatus flycActiveStatus;
    public static String flycSn;
    public static String mLastFlycSn;
    private DataOsdActiveStatus rcActiveStatus;
    public static String rcSn;

    static {
        DjiSnManager.Instance = new DjiSnManager("Instance", 0);
        DjiSnManager.bIQ = new DjiSnManager[]{DjiSnManager.Instance};
        DjiSnManager.TAG = "DjiSnManager";
        DjiSnManager.flycSn = "";
        DjiSnManager.mLastFlycSn = "";
        DjiSnManager.cameraSn = "";
        DjiSnManager.rcSn = "";
    }

    private DjiSnManager(String s, int v) {
    }

    private void HO() {

        class com.dji.active.controller.DjiSnManager.1 implements DJIDataCallBack {
            final DataEagleActiveStatus bIR;
            final DjiSnManager bIS;

            com.dji.active.controller.DjiSnManager.1(DjiSnManager djiSnManager0, DataEagleActiveStatus dataEagleActiveStatus0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void HP() {

        class com.dji.active.controller.DjiSnManager.2 implements DJIDataCallBack {
            final DjiSnManager bIS;
            final DataCommonGetDeviceSerialNumber bIT;

            com.dji.active.controller.DjiSnManager.2(DjiSnManager djiSnManager0, DataCommonGetDeviceSerialNumber dataCommonGetDeviceSerialNumber0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void HQ() {

        class com.dji.active.controller.DjiSnManager.6 implements DJIDataCallBack {
            final DjiSnManager bIS;

            com.dji.active.controller.DjiSnManager.6(DjiSnManager djiSnManager0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void HR() {
        DataCommonActiveGetVer dataCommonActiveGetVer0 = new DataCommonActiveGetVer();
        dataCommonActiveGetVer0.Wwwwwww(DeviceType.CAMERA);
        new RepeatDataBase(dataCommonActiveGetVer0, new DJIDataCallBack(dataCommonActiveGetVer0) {
            final DjiSnManager bIS;
            final DataCommonActiveGetVer bIW;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }).start();
    }

    private void HS() {

        class com.dji.active.controller.DjiSnManager.8 implements DJIDataCallBack {
            final DjiSnManager bIS;

            com.dji.active.controller.DjiSnManager.8(DjiSnManager djiSnManager0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void HT() {

        class com.dji.active.controller.DjiSnManager.9 implements DJIDataCallBack {
            final DjiSnManager bIS;
            final DataCommonActiveGetVer bIX;

            com.dji.active.controller.DjiSnManager.9(DjiSnManager djiSnManager0, DataCommonActiveGetVer dataCommonActiveGetVer0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void HU() {

        class com.dji.active.controller.DjiSnManager.10 implements DJIDataCallBack {
            final DjiSnManager bIS;

            com.dji.active.controller.DjiSnManager.10() {
                DjiSnManager.this = djiSnManager0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                DjiSnManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DjiSnManager.this, DjiSnManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DjiSnManager.this).getSN());
                DjiSnManager.activeTime = DjiSnManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DjiSnManager.this).getTime();
                ActivateStatusEvent activateStatusEvent0 = DjiSnManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DjiSnManager.this).getFirstByteWhenGet() == 0 ? ActivateStatusEvent.UnActive : ActivateStatusEvent.Actived;
                if(DjiSnManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DjiSnManager.this).isDebug()) {
                    DjiSnManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DjiSnManager.this, "getFlycSn success=" + DjiSnManager.flycSn + " active=" + activateStatusEvent0);
                }
                else {
                    DjiSnManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DjiSnManager.this, "getFlycSn success active=" + activateStatusEvent0);
                }
                ActivateDataManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activateStatusEvent0);
                DJIEventBusUtil.getDefault().post(activateStatusEvent0);
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(DjiSnManager djiSnManager0) {
    }

    static DataFlycActiveStatus Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DjiSnManager djiSnManager0) {
    }

    static DataCameraActiveStatus Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DjiSnManager djiSnManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DjiSnManager djiSnManager0) {
    }

    static DataOsdActiveStatus Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DjiSnManager djiSnManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DjiSnManager djiSnManager0) {
    }

    static IActiveInject Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DjiSnManager djiSnManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DjiSnManager djiSnManager0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DjiSnManager djiSnManager0) {
        djiSnManager0.HP();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DjiSnManager djiSnManager0, String s) {
    }

    static String access$400() {
    }

    private void ap(String s) {
    }

    public String getCurCameracSn() {
        return DjiSnManager.cameraSn;
    }

    public String getCurFlycSn() {
    }

    public String getCurRCcSn() {
    }

    public void getEagleCameraSN() {

        class com.dji.active.controller.DjiSnManager.3 implements DJIDataCallBack {
            final DjiSnManager bIS;
            final DataCameraGetSensorID bIU;

            com.dji.active.controller.DjiSnManager.3(DataCameraGetSensorID dataCameraGetSensorID0) {
                DjiSnManager.this = djiSnManager0;
                this.bIU = dataCameraGetSensorID0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public String getLastFlycSn() {
    }

    public void init() {
    }

    private void l(boolean z) {

        class com.dji.active.controller.DjiSnManager.4 implements DJIDataCallBack {
            final DjiSnManager bIS;
            final DataCommonGetSNOfMavicRC bIV;

            com.dji.active.controller.DjiSnManager.4(DjiSnManager djiSnManager0, DataCommonGetSNOfMavicRC dataCommonGetSNOfMavicRC0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }


        class com.dji.active.controller.DjiSnManager.5 implements DJIDataCallBack {
            final DjiSnManager bIS;

            com.dji.active.controller.DjiSnManager.5() {
                DjiSnManager.this = djiSnManager0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void log(String s) {
        ActivateUtils.log((DjiSnManager.TAG + "：" + s));
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(PlatformType dJIComponentManager$PlatformType0) {
        this.log("===============================get component type=" + dJIComponentManager$PlatformType0);
        if(dJIComponentManager$PlatformType0 != PlatformType.None && dJIComponentManager$PlatformType0 != PlatformType.Unknown && (ServiceManager.getInstance().isRemoteOK())) {
            if(dJIComponentManager$PlatformType0 != PlatformType.WM230 && dJIComponentManager$PlatformType0 != PlatformType.WM240) {
                this.HT();
                this.HR();
                return;
            }
            this.HO();
            this.getEagleCameraSN();
        }
    }

    public void onEvent3BackgroundThread(RcComponentType dJIComponentManager$RcComponentType0) {
    }

    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
    }

    public static DjiSnManager valueOf(String s) {
    }

    public static DjiSnManager[] values() {
    }
}

