package dji.internal.camera.Lens;

import dji.common.camera.ThermalAreaTemperatureAggregations;
import dji.common.camera.ThermalExternalSceneSettings.Callback;
import dji.common.camera.ThermalExternalSceneSettings;
import dji.internal.callback.CallbackThreadMgr;
import dji.sdk.camera.Lens.TemperatureDataCallback;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class WM247ThermalLens extends BaseLens {
    private TemperatureDataCallback jrc;
    private Callback jrd;
    private dji.common.camera.ThermalAreaTemperatureAggregations.Callback jre;
    private ThermalExternalSceneSettings jrf;
    private ThermalAreaTemperatureAggregations jrg;
    private DJIParamAccessListener listener;
    private float temperature;

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwww(WM247ThermalLens wM247ThermalLens0) {
    }

    static ThermalExternalSceneSettings Wwwwwwwwwwwwwwwwwwwwwwwwwwww(WM247ThermalLens wM247ThermalLens0) {
    }

    static Callback Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(WM247ThermalLens wM247ThermalLens0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WM247ThermalLens wM247ThermalLens0) {
    }

    static ThermalAreaTemperatureAggregations Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WM247ThermalLens wM247ThermalLens0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WM247ThermalLens wM247ThermalLens0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WM247ThermalLens wM247ThermalLens0, float f) {
    }

    static ThermalAreaTemperatureAggregations Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WM247ThermalLens wM247ThermalLens0, ThermalAreaTemperatureAggregations thermalAreaTemperatureAggregations0) {
    }

    static ThermalExternalSceneSettings Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WM247ThermalLens wM247ThermalLens0, ThermalExternalSceneSettings thermalExternalSceneSettings0) {
    }

    static TemperatureDataCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WM247ThermalLens wM247ThermalLens0) {
    }

    @Override  // dji.internal.camera.Lens.BaseLens
    protected void cXU() {

        class dji.internal.camera.Lens.WM247ThermalLens.1 implements DJIParamAccessListener {
            final WM247ThermalLens jro;

            dji.internal.camera.Lens.WM247ThermalLens.1(WM247ThermalLens wM247ThermalLens0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
                if(CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheKey0, dJISDKCacheParamValue1)) {
                    if("ThermalTemperatureData".equals(dJISDKCacheKey0.dXy())) {
                        WM247ThermalLens.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jro, ((Float)dJISDKCacheParamValue1.getData()).floatValue());
                        if(WM247ThermalLens.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jro) != null) {
                            WM247ThermalLens.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jro);
                            return;
                        }
                    }
                    else if("ThermalAreaTemperatureAggregations".equals(dJISDKCacheKey0.dXy())) {
                        WM247ThermalLens.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jro, ((ThermalAreaTemperatureAggregations)dJISDKCacheParamValue1.getData()));
                        if(this.jro.jre != null && WM247ThermalLens.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jro) != null) {
                            WM247ThermalLens.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jro);
                            return;
                        }
                    }
                    else if("ThermalExternalSceneSettings".equals(dJISDKCacheKey0.dXy())) {
                        WM247ThermalLens.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jro, ((ThermalExternalSceneSettings)dJISDKCacheParamValue1.getData()));
                        if(WM247ThermalLens.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jro) != null && WM247ThermalLens.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jro) != null) {
                            WM247ThermalLens.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jro);
                        }
                    }
                }
            }
        }

    }

    @Override  // dji.internal.camera.Lens.BaseLens
    protected void cXV() {
        super.cXV();
        this.temperature = CacheHelper.toFloat(CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cameraIndex, this.lensIndex, "ThermalTemperatureData"));
        this.jrg = (ThermalAreaTemperatureAggregations)CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cameraIndex, this.lensIndex, "ThermalAreaTemperatureAggregations");
        this.jrf = (ThermalExternalSceneSettings)CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cameraIndex, this.lensIndex, "ThermalExternalSceneSettings");
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.listener, this.cameraIndex, this.lensIndex, new String[]{"ThermalTemperatureData", "ThermalAreaTemperatureAggregations", "ThermalExternalSceneSettings"});
    }

    private void cYa() {
        CallbackThreadMgr.post(new Runnable() {
            final WM247ThermalLens jro;

            {
                WM247ThermalLens.this = wM247ThermalLens0;
                super();
            }

            @Override
            public void run() {
            }
        });
    }

    private void cYb() {
        CallbackThreadMgr.post(new Runnable() {
            final WM247ThermalLens jro;

            @Override
            public void run() {
                if(this.jro.jre != null && WM247ThermalLens.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jro) != null) {
                    this.jro.jre.onUpdate(WM247ThermalLens.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jro));
                }
            }
        });
    }

    private void cYc() {

        class dji.internal.camera.Lens.WM247ThermalLens.4 implements Runnable {
            final WM247ThermalLens jro;

            dji.internal.camera.Lens.WM247ThermalLens.4(WM247ThermalLens wM247ThermalLens0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // dji.internal.camera.Lens.BaseLens
    public void destroy() {
    }

    @Override  // dji.internal.camera.Lens.BaseLens
    protected void removeAllListeners() {
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalAreaTemperatureAggregationsCallback(dji.common.camera.ThermalAreaTemperatureAggregations.Callback thermalAreaTemperatureAggregations$Callback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalExternalSceneSettingsCallback(Callback thermalExternalSceneSettings$Callback0) {
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalTemperatureCallback(TemperatureDataCallback lens$TemperatureDataCallback0) {
        this.jrc = lens$TemperatureDataCallback0;
        if(this.jrc != null) {
            this.cYa();
        }
    }
}

