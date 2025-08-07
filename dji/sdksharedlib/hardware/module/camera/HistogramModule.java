package dji.sdksharedlib.hardware.module.camera;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetPushChart;
import dji.midware.data.model.P3.DataCameraGetPushChartInfo;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class HistogramModule extends BaseCameraModule {
    private static final String TAG;

    static {
    }

    @Getter("HistogramEnabled")
    public void QQOOOOOO(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCameraGetPushChart dataCameraGetPushChart0 = new DataCameraGetPushChart();
        dataCameraGetPushChart0.setReceiverId(this.dTr());
        dataCameraGetPushChart0.start(new DJIDataCallBack(dataCameraGetPushChart0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DataCameraGetPushChart lRY;
            final HistogramModule mfD;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushChartInfo dataCameraGetPushChartInfo0) {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
    }
}

