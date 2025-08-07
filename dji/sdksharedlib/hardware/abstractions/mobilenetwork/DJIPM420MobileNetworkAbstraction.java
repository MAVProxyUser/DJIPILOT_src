package dji.sdksharedlib.hardware.abstractions.mobilenetwork;

import android.os.Looper;
import dji.common.airlink.PhysicalSource;
import dji.internal.airlink.VideoCameraStateManager;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.data.model.P3.DataDm368PushLiveVideoStatus;
import dji.midware.data.model.P3.DataModule4GVideoCamera;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.media.DJIVideoDecoder;
import dji.midware.usb.P3.SdrLteVideoController;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJIPM420MobileNetworkAbstraction extends DJIMobileNetworkAbstraction implements DJIParamAccessListener {
    public static class LteVideoCamStateManager extends VideoCameraStateManager {
        private CameraType mbc;
        private CameraType mbd;
        private int mbe;
        private int mbf;
        private boolean mbg;

        public LteVideoCamStateManager(Looper looper0) {
        }

        public void Kkkkkkkkkkkk(CameraType dataCameraGetPushStateInfo$CameraType0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType dataCameraGetPushStateInfo$CameraType0, int v) {
            this.mbc = dataCameraGetPushStateInfo$CameraType0;
            this.mbe = v;
            if(this.cWx()) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
            }
        }

        private SdrLteVideoController Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataModule4GVideoCamera dataModule4GVideoCamera0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType dataCameraGetPushStateInfo$CameraType0, int v, boolean z) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType dataCameraGetPushStateInfo$CameraType0, boolean z) {
        }

        @Override  // dji.internal.airlink.VideoCameraStateManager
        public void cWs() {
            this.mbc = this.dVp();
            this.mbe = SdrLteVideoController.getInstance().dIq();
            this.resetCodec();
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

        private CameraType dVp() {
        }

        @Override  // dji.internal.airlink.VideoCameraStateManager
        public void eM(Object object0) {
        }

        @Override  // dji.internal.airlink.VideoCameraStateManager
        public boolean eN(Object object0) {
            if(((DataModule4GVideoCamera)object0) != null && (((DataModule4GVideoCamera)object0).isGetted())) {
                SdrLteVideoController sdrLteVideoController0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DataModule4GVideoCamera)object0));
                CameraType dataCameraGetPushStateInfo$CameraType0 = sdrLteVideoController0.dIp();
                boolean z = ((DataModule4GVideoCamera)object0).isOpen();
                CameraType dataCameraGetPushStateInfo$CameraType1 = ((DataModule4GVideoCamera)object0).getCameraType();
                int v = ((DataModule4GVideoCamera)object0).dqn();
                return !z && dataCameraGetPushStateInfo$CameraType0 == CameraType.OTHER || (z) && (dataCameraGetPushStateInfo$CameraType0 == dataCameraGetPushStateInfo$CameraType1 || sdrLteVideoController0.dIq() != v);
            }
            return false;
        }

        private void resetCodec() {
            DJIVideoDecoder dJIVideoDecoder0 = ServiceManager.getInstance().dpM();
            if(dJIVideoDecoder0 != null) {
                dJIVideoDecoder0.resetCodec();
            }
            DJIVideoDecoder dJIVideoDecoder1 = ServiceManager.getInstance().dpN();
            if(dJIVideoDecoder1 != null) {
                dJIVideoDecoder1.resetCodec();
            }
        }
    }

    private LteVideoCamStateManager mba;
    private DJISDKCacheKey mbb;

    @Override  // dji.sdksharedlib.hardware.abstractions.mobilenetwork.DJIMobileNetworkAbstraction
    protected CameraType Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhysicalSource physicalSource0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhysicalSource physicalSource0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.mobilenetwork.DJIMobileNetworkAbstraction
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheStoreLayer dJISDKCacheStoreLayer0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.mobilenetwork.DJIMobileNetworkAbstraction
    protected PhysicalSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType dataCameraGetPushStateInfo$CameraType0, DataDm368PushLiveVideoStatus dataDm368PushLiveVideoStatus0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.mobilenetwork.DJIMobileNetworkAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v, dJISDKCacheStoreLayer0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.mbb);
    }

    public void cY(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.mobilenetwork.DJIMobileNetworkAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.mobilenetwork.DJIMobileNetworkAbstraction
    public void destroy() {
        synchronized(this) {
            if(this.mba != null) {
                this.mba.destroy();
            }
            super.destroy();
        }
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataDm368PushLiveVideoStatus dataDm368PushLiveVideoStatus0) {
        if(dataDm368PushLiveVideoStatus0 != null && (dataDm368PushLiveVideoStatus0.isGetted())) {
            SdrLteVideoController.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataDm368PushLiveVideoStatus0);
            CameraType dataCameraGetPushStateInfo$CameraType0 = (dataDm368PushLiveVideoStatus0.getLeftGimbalCameraVideoStream().dqo()) || (dataDm368PushLiveVideoStatus0.getRightGimbalCameraVideoStream().dqo()) || (dataDm368PushLiveVideoStatus0.getFpvCameraVideoStream().dqo()) ? CameraType.OTHER : SdrLteVideoController.getInstance().dIp();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataCameraGetPushStateInfo$CameraType0, dataDm368PushLiveVideoStatus0), this.AY("ImageTransmissionSource"));
            this.mba.Kkkkkkkkkkkk(dataCameraGetPushStateInfo$CameraType0);
        }
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }
}

