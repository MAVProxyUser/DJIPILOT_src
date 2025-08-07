package dji.sdksharedlib.hardware.abstractions.flightcontroller.modules;

import android.os.Handler;
import android.os.Message;
import com.dji.mapkit.core.models.DJILatLng;
import dji.midware.data.model.P3.RidWorkingStatus;
import dji.midware.util.BackgroundLooper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.module.BaseModule;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class RIDModule extends BaseModule {
    private static final String TAG;
    private final Handler handler;
    private static final int lYv;
    private final DJILatLng lYw;

    static {
    }

    public RIDModule() {
        this.lYw = new DJILatLng(0.0, 0.0);
        this.handler = new Handler(BackgroundLooper.getLooper()) {
            final RIDModule lYx;

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
                if(message0.what == 1) {
                    this.lYx.dUU();
                    this.lYx.handler.sendEmptyMessageDelayed(1, 500L);
                }
            }
        };
    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public int dTr() {
    }

    void dUU() {
    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void destroy() {
    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public int getExpectedSenderIdByIndex() {
    }

    public void onEvent3BackgroundThread(RidWorkingStatus ridWorkingStatus0) {
    }
}

