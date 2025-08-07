package dji.sdksharedlib.hardware.abstractions.mobilenetwork;

import dji.common.airlink.PhysicalSource;
import dji.common.mobilenetwork.MobileNetworkState;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.data.model.P3.DataDm368PushLiveVideoStatus;
import dji.midware.data.model.P3.DataModule4GGetPushOperator;
import dji.midware.data.model.P3.DataModule4GGetPushSignal;
import dji.midware.data.model.P3.DataModule4GLteTokenError;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.mobilenetwork.link.DJIMobileNetworkLinkAbstraction;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class DJIMobileNetworkAbstraction extends DJISDKCacheHWAbstraction {
    private MobileNetworkState lIR;
    private MobileNetworkState lIS;
    private MobileNetworkState lIT;
    private DJIMobileNetworkLinkAbstraction maY;
    private DJIMobileNetworkLinkAbstraction maZ;

    protected CameraType Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhysicalSource physicalSource0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataBase dataBase0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheStoreLayer dJISDKCacheStoreLayer0) {
    }

    protected PhysicalSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType dataCameraGetPushStateInfo$CameraType0, DataDm368PushLiveVideoStatus dataDm368PushLiveVideoStatus0) {
        return PhysicalSource.UNKNOWN;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhysicalSource physicalSource0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheStoreLayer dJISDKCacheStoreLayer0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v, dJISDKCacheStoreLayer0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
        this.lIR = new MobileNetworkState();
        this.lIS = new MobileNetworkState();
        this.lIT = new MobileNetworkState();
        DJIEventBusUtil.register(this);
    }

    public void cX(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private void dVn() {
    }

    protected PhysicalSource dVo() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
    }

    public void onEvent3BackgroundThread(DataModule4GGetPushOperator dataModule4GGetPushOperator0) {
    }

    public void onEvent3BackgroundThread(DataModule4GGetPushSignal dataModule4GGetPushSignal0) {
    }

    public void onEvent3BackgroundThread(DataModule4GLteTokenError dataModule4GLteTokenError0) {
    }

    class dji.sdksharedlib.hardware.abstractions.mobilenetwork.DJIMobileNetworkAbstraction.1 {
        static final int[] $SwitchMap$dji$midware$data$config$P3$DeviceType;

        static {
        }
    }

}

