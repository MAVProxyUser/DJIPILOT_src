package dji.internal.camera.Lens;

import dji.common.camera.ThermalAreaTemperatureAggregations;
import dji.common.camera.ThermalExternalSceneSettings.Callback;
import dji.common.camera.ThermalExternalSceneSettings;
import dji.sdk.camera.Lens.TemperatureDataCallback;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class GD610ThermalLens extends BaseLens {
    private static final String TAG;
    private TemperatureDataCallback jrc;
    private Callback jrd;
    private dji.common.camera.ThermalAreaTemperatureAggregations.Callback jre;
    private ThermalExternalSceneSettings jrf;
    private ThermalAreaTemperatureAggregations jrg;
    private DJIParamAccessListener listener;
    private float temperature;

    static {
    }

    static ThermalExternalSceneSettings Wwwwwwwwwwwwwwwwwwwwwwwwwwww(GD610ThermalLens gD610ThermalLens0) {
    }

    static Callback Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(GD610ThermalLens gD610ThermalLens0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GD610ThermalLens gD610ThermalLens0) {
    }

    static ThermalAreaTemperatureAggregations Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GD610ThermalLens gD610ThermalLens0) {
    }

    static dji.common.camera.ThermalAreaTemperatureAggregations.Callback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GD610ThermalLens gD610ThermalLens0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GD610ThermalLens gD610ThermalLens0) {
        gD610ThermalLens0.cYa();
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GD610ThermalLens gD610ThermalLens0, float f) {
        gD610ThermalLens0.temperature = f;
        return f;
    }

    static ThermalAreaTemperatureAggregations Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GD610ThermalLens gD610ThermalLens0, ThermalAreaTemperatureAggregations thermalAreaTemperatureAggregations0) {
        gD610ThermalLens0.jrg = thermalAreaTemperatureAggregations0;
        return thermalAreaTemperatureAggregations0;
    }

    static ThermalExternalSceneSettings Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GD610ThermalLens gD610ThermalLens0, ThermalExternalSceneSettings thermalExternalSceneSettings0) {
    }

    @Override  // dji.internal.camera.Lens.BaseLens
    protected void cXU() {

        class dji.internal.camera.Lens.GD610ThermalLens.1 implements DJIParamAccessListener {
            final GD610ThermalLens jrh;

            dji.internal.camera.Lens.GD610ThermalLens.1(GD610ThermalLens gD610ThermalLens0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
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

        class dji.internal.camera.Lens.GD610ThermalLens.2 implements Runnable {
            final GD610ThermalLens jrh;

            dji.internal.camera.Lens.GD610ThermalLens.2(GD610ThermalLens gD610ThermalLens0) {
            }

            @Override
            public void run() {
                if(this.jrh.jrc != null) {
                    float f = this.jrh.temperature;
                    this.jrh.jrc.onUpdate(f);
                }
            }
        }

    }

    private void cYb() {

        class dji.internal.camera.Lens.GD610ThermalLens.3 implements Runnable {
            final GD610ThermalLens jrh;

            dji.internal.camera.Lens.GD610ThermalLens.3(GD610ThermalLens gD610ThermalLens0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void cYc() {

        class dji.internal.camera.Lens.GD610ThermalLens.4 implements Runnable {
            final GD610ThermalLens jrh;

            dji.internal.camera.Lens.GD610ThermalLens.4(GD610ThermalLens gD610ThermalLens0) {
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
        super.removeAllListeners();
        DJIParamAccessListener dJIParamAccessListener0 = this.listener;
        if(dJIParamAccessListener0 != null) {
            CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIParamAccessListener0);
        }
    }

    @Override  // dji.sdk.camera.Lens
    public void setThermalAreaTemperatureAggregationsCallback(dji.common.camera.ThermalAreaTemperatureAggregations.Callback thermalAreaTemperatureAggregations$Callback0) {
        this.jre = thermalAreaTemperatureAggregations$Callback0;
        if(this.jre != null && this.jrg != null) {
            this.cYb();
        }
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

