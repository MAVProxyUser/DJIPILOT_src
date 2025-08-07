package dji.sdksharedlib.hardware.module.camera;

import android.os.Handler;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class SpecialPlaybackModule extends BaseCameraModule {
    private static final String TAG;
    protected Handler handler;
    private static final int lSp;
    private InnerCallback lSq;
    private InnerCallback lSr;
    private Object lSs;
    private Runnable lSt;
    private DJIParamAccessListener listener;

    static {
    }

    public void OO0000000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void OO00000000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static InnerCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpecialPlaybackModule specialPlaybackModule0) {
    }

    static InnerCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpecialPlaybackModule specialPlaybackModule0) {
        return specialPlaybackModule0.lSq;
    }

    static InnerCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpecialPlaybackModule specialPlaybackModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static InnerCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpecialPlaybackModule specialPlaybackModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpecialPlaybackModule specialPlaybackModule0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, dJISDKCacheKey0, dJISDKCacheHWAbstraction0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.listener, v, new String[]{"isInPlaybackMode"});
    }

    private void dTF() {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
    }

    public void lambda$new$0$SpecialPlaybackModule(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    private void vY(boolean z) {
    }

    class dji.sdksharedlib.hardware.module.camera.SpecialPlaybackModule.1 implements Runnable {
        final SpecialPlaybackModule mgh;

        dji.sdksharedlib.hardware.module.camera.SpecialPlaybackModule.1(SpecialPlaybackModule specialPlaybackModule0) {
        }

        @Override
        public void run() {
        }
    }

}

