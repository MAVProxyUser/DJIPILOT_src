package dji.sdksharedlib.hardware.module.camera;

import dji.common.camera.CameraStreamSettings;
import dji.common.camera.CameraVideoStreamSource;
import dji.common.error.DJICameraError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetCaptureRecordingStreams;
import dji.midware.data.model.P3.DataCameraGetPushLastStreamSource;
import dji.midware.data.model.P3.DataCameraSetCaptureRecordingStreams;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class StreamSourceModule extends BaseCameraModule {
    public static final int CAPTURE;
    private static final String TAG;
    public static final int lTg;

    static {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraStreamSettings cameraStreamSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Setter("CaptureCameraStreamSettings")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraStreamSettings cameraStreamSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        int v = cameraStreamSettings0.isRequestCurrentScreen();
        List list0 = cameraStreamSettings0.getCameraVideoStreamSources();
        int v1 = list0 == null || (list0.isEmpty()) ? v : list0.size() + v;
        if(v1 <= 0) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.COMMON_PARAM_ILLEGAL);
            return;
        }
        ArrayList arrayList0 = new ArrayList();
        if(list0 != null) {
            for(int v2 = 0; v2 < list0.size(); ++v2) {
                arrayList0.add(Integer.valueOf(((CameraVideoStreamSource)list0.get(v2)).value()));
            }
        }
        DataCameraSetCaptureRecordingStreams dataCameraSetCaptureRecordingStreams0 = new DataCameraSetCaptureRecordingStreams();
        dataCameraSetCaptureRecordingStreams0.setReceiverId(this.dTr());
        dataCameraSetCaptureRecordingStreams0.Jz(0).JA(v1).rb(((boolean)v)).fQ(arrayList0).start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.class));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraVideoStreamSource cameraVideoStreamSource0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
    }

    public void eN(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.StreamSourceModule.1 implements DJIDataCallBack {
            final DataCameraGetCaptureRecordingStreams mgj;
            final StreamSourceModule mgk;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.StreamSourceModule.1(StreamSourceModule streamSourceModule0, DataCameraGetCaptureRecordingStreams dataCameraGetCaptureRecordingStreams0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                int v = this.mgj.getRequestedStreamCount();
                boolean z = this.mgj.getRequestedCurrentScreen() == 1;
                List list0 = this.mgj.getOriginalStreams();
                CopyOnWriteArrayList copyOnWriteArrayList0 = new CopyOnWriteArrayList();
                for(Object object1: list0) {
                    copyOnWriteArrayList0.add(CameraVideoStreamSource.find(((Integer)object1).intValue()));
                }
                if(v < this.mgj.getRequestedCurrentScreen() + copyOnWriteArrayList0.size()) {
                    CallbackUtils.onFailure(this.val$callback, DJICameraError.COMMON_PARAM_INVALID);
                    return;
                }
                CameraStreamSettings cameraStreamSettings0 = new CameraStreamSettings(z, copyOnWriteArrayList0);
                CallbackUtils.onSuccess(this.val$callback, cameraStreamSettings0);
            }
        }

    }

    public void eO(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.StreamSourceModule.2 implements DJIDataCallBack {
            final DataCameraGetCaptureRecordingStreams mgj;
            final StreamSourceModule mgk;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.StreamSourceModule.2(DataCameraGetCaptureRecordingStreams dataCameraGetCaptureRecordingStreams0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                StreamSourceModule.this = streamSourceModule0;
                this.mgj = dataCameraGetCaptureRecordingStreams0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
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

    public void onEvent3BackgroundThread(DataCameraGetPushLastStreamSource dataCameraGetPushLastStreamSource0) {
    }
}

