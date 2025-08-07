package dji.sdksharedlib.hardware.abstractions.airlink.ocusync;

import android.content.Context;
import android.os.Looper;
import dji.common.airlink.OcuSyncBandwidth;
import dji.common.airlink.PhysicalSource;
import dji.common.error.DJIError;
import dji.internal.airlink.CameraVideoStream;
import dji.internal.airlink.VideoCameraStateManager;
import dji.midware.MidWare;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.data.model.P3.DataDm368CameraVideoStreams;
import dji.midware.data.model.P3.DataDm368PushLiveVideoStatus;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.usb.P3.SdrLteVideoController;
import dji.midware.util.DjiSharedPreferencesManager;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class DJIOcuSyncDualBandLinkPM420Abstraction extends DJIOcuSyncDualBandLinkAbstraction {
    public static class SdrVideoCamStateManager extends VideoCameraStateManager {
        private CameraType lOW;
        private CameraType lOX;
        private int lOY;
        private int lOZ;
        private CameraType lPa;
        private CameraType lPb;
        private int lPc;
        private int lPd;
        private boolean lPe;
        private boolean lPf;

        public SdrVideoCamStateManager(Looper looper0) {
        }

        private SdrLteVideoController Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataDm368CameraVideoStreams dataDm368CameraVideoStreams0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType dataCameraGetPushStateInfo$CameraType0, CameraType dataCameraGetPushStateInfo$CameraType1, int v, int v1) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType dataCameraGetPushStateInfo$CameraType0, CameraType dataCameraGetPushStateInfo$CameraType1, int v, int v1, boolean z, boolean z1) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType dataCameraGetPushStateInfo$CameraType0, CameraType dataCameraGetPushStateInfo$CameraType1, boolean z, boolean z1) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SdrLteVideoController sdrLteVideoController0) {
        }

        @Override  // dji.internal.airlink.VideoCameraStateManager
        public void cWs() {
        }

        @Override  // dji.internal.airlink.VideoCameraStateManager
        public DJIDataSyncListener cWv() {
        }

        @Override  // dji.internal.airlink.VideoCameraStateManager
        public boolean cWw() {
        }

        @Override  // dji.internal.airlink.VideoCameraStateManager
        public boolean cWx() {
        }

        @Override  // dji.internal.airlink.VideoCameraStateManager
        public void eM(Object object0) {
        }

        @Override  // dji.internal.airlink.VideoCameraStateManager
        public boolean eN(Object object0) {
        }
    }

    private static final String TAG;
    private static final int lOP;
    private static final int lOQ;
    private SdrVideoCamStateManager lOR;
    private DJISDKCacheKey lOS;
    private DJIParamAccessListener lOT;

    public void Kkkkkkkk(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkPM420Abstraction.1 implements DJIGetCallback {
            final DJIOcuSyncDualBandLinkPM420Abstraction lOU;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkPM420Abstraction.1(DJIOcuSyncDualBandLinkPM420Abstraction dJIOcuSyncDualBandLinkPM420Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {

                class dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkPM420Abstraction.1.1 implements DJIDataCallBack {
                    final dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkPM420Abstraction.1 lOV;

                    dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkPM420Abstraction.1.1(dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkPM420Abstraction.1 dJIOcuSyncDualBandLinkPM420Abstraction$10) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                    }
                }

            }
        }

    }

    protected PhysicalSource Kkkkkkkkkkkkkkk(CameraType dataCameraGetPushStateInfo$CameraType0) {
    }

    protected boolean Kkkkkkkkkkkkkkkk(CameraType dataCameraGetPushStateInfo$CameraType0) {
    }

    private dji.common.camera.SettingsDefinitions.CameraType Kkkkkkkkkkkkkkkkk(CameraType dataCameraGetPushStateInfo$CameraType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkPM420Abstraction.2 implements InnerCallback {
            final DJIOcuSyncDualBandLinkPM420Abstraction lOU;
            final int lOe;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkPM420Abstraction.2(DJIOcuSyncDualBandLinkPM420Abstraction dJIOcuSyncDualBandLinkPM420Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, int v) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(object0);
                }
                if(MidWare.bOJ.get() != null) {
                    DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Context)MidWare.bOJ.get()), "UserSetMainCameraBandwidthPercent", this.lOe);
                }
            }
        }

    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwww(PhysicalSource physicalSource0) {
    }

    protected CameraType Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhysicalSource physicalSource0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static SdrVideoCamStateManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIOcuSyncDualBandLinkPM420Abstraction dJIOcuSyncDualBandLinkPM420Abstraction0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static dji.common.camera.SettingsDefinitions.CameraType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIOcuSyncDualBandLinkPM420Abstraction dJIOcuSyncDualBandLinkPM420Abstraction0, CameraType dataCameraGetPushStateInfo$CameraType0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIOcuSyncDualBandLinkPM420Abstraction dJIOcuSyncDualBandLinkPM420Abstraction0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OcuSyncBandwidth ocuSyncBandwidth0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraVideoStream cameraVideoStream0, DeviceType deviceType0, boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraVideoStream cameraVideoStream0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, PhysicalSource physicalSource0, PhysicalSource physicalSource1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncLinkAbstraction
    protected boolean dSD() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkAbstraction
    public void destroy() {
    }

    public void onEvent3BackgroundThread(DataDm368PushLiveVideoStatus dataDm368PushLiveVideoStatus0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkAbstraction
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    class dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkPM420Abstraction.3 implements DJIParamAccessListener {
        final DJIOcuSyncDualBandLinkPM420Abstraction lOU;

        dji.sdksharedlib.hardware.abstractions.airlink.ocusync.DJIOcuSyncDualBandLinkPM420Abstraction.3(DJIOcuSyncDualBandLinkPM420Abstraction dJIOcuSyncDualBandLinkPM420Abstraction0) {
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        }
    }

}

