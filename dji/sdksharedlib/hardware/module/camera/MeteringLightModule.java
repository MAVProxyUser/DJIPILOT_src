package dji.sdksharedlib.hardware.module.camera;

import android.graphics.Point;
import dji.common.camera.SettingsDefinitions.MeteringMode;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataBaseCameraGetting;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.module.configs.MeteringLightConfig;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class MeteringLightModule extends BaseCameraModule {
    private static final String TAG;
    private int mfN;
    private int mfO;

    static {
    }

    public MeteringLightModule(MeteringLightConfig meteringLightConfig0) {
    }

    @Getter("SpotMeteringTarget")
    public void QQOOOOOOOOO(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataBaseCameraGetting dataBaseCameraGetting0 = new DataBaseCameraGetting();
        dataBaseCameraGetting0.setCmdId("MeteringArea");
        dataBaseCameraGetting0.setReceiverId(this.dTr());
        dataBaseCameraGetting0.start(new DJIDataCallBack(dataBaseCameraGetting0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DataBaseCameraGetting lRX;
            final MeteringLightModule mfP;
            final InnerCallback val$callback;

            {
                MeteringLightModule.this = meteringLightModule0;
                this.lRX = dataBaseCameraGetting0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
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

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MeteringLightModule meteringLightModule0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, dJISDKCacheKey0, dJISDKCacheHWAbstraction0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.MeteringLightModule.2 implements DJIDataCallBack {
            final MeteringLightModule mfP;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.MeteringLightModule.2(MeteringLightModule meteringLightModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MeteringMode settingsDefinitions$MeteringMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.MeteringLightModule.1 implements DJIDataCallBack {
            final MeteringLightModule mfP;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.MeteringLightModule.1(MeteringLightModule meteringLightModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
    }
}

