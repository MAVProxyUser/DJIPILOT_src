package dji.sdksharedlib.hardware.abstractions.mobilenetwork;

import dji.common.airlink.PhysicalSource;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.internal.airlink.CameraVideoStream.VideoStreamIndex;
import dji.internal.liveview.DJIVideoStreamManagerProvider;
import dji.internal.liveview.PM430VideoStreamManager;
import dji.midware.data.model.P3.DataDm368PushLiveVideoStatus;
import dji.midware.util.save.StreamDataObserver.IStreamDataObserverGlobalListener;
import dji.midware.util.save.StreamDataObserver;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import java.util.Map;

public class DJIPM430MobileNetworkAbstraction extends DJIMobileNetworkAbstraction implements IStreamDataObserverGlobalListener, DJIParamAccessListener {
    private PM430VideoStreamManager lPg;
    private static final int mbh;
    private static final int mbi;
    private int mbj;
    private int mbk;

    @Override  // dji.midware.util.save.StreamDataObserver$IStreamDataObserverGlobalListener
    public void Wwwww(Map map0) {
    }

    private VideoStreamIndex Wwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.mobilenetwork.DJIMobileNetworkAbstraction
    protected dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhysicalSource physicalSource0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhysicalSource physicalSource0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.mobilenetwork.DJIMobileNetworkAbstraction
    protected PhysicalSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType dataCameraGetPushStateInfo$CameraType0, DataDm368PushLiveVideoStatus dataDm368PushLiveVideoStatus0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.mobilenetwork.DJIMobileNetworkAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v, dJISDKCacheStoreLayer0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
        this.lPg = (PM430VideoStreamManager)DJIVideoStreamManagerProvider.getInstance().daD();
        StreamDataObserver.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    public void cY(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.mobilenetwork.DJIMobileNetworkAbstraction
    protected PhysicalSource dVo() {
    }

    private void dVq() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.mobilenetwork.DJIMobileNetworkAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.mobilenetwork.DJIMobileNetworkAbstraction
    public void destroy() {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }
}

