package dji.sdk.camera;

import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class LensCapabilities {
    public interface ThermalGainModeTemperatureRangeCallback {
        void onUpdate(Float[] arg1);
    }

    protected int cameraIndex;
    protected int lensIndex;
    private DJIParamAccessListener listener;
    protected Float[] thermalGainModeTemperatureRange;
    protected ThermalGainModeTemperatureRangeCallback thermalGainModeTemperatureRangeCallback;

    public LensCapabilities(int v, int v1) {
    }

    static void access$000(LensCapabilities lensCapabilities0) {
        lensCapabilities0.updateThermalGainModeTemperatureRange();
    }

    public void destroy() {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.listener);
    }

    public void initListener() {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.listener, this.cameraIndex, this.lensIndex, new String[]{"CurrentThermalGainModeTemperatureRange"});
        this.thermalGainModeTemperatureRange = (Float[])CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cameraIndex, this.lensIndex, "CurrentThermalGainModeTemperatureRange");
    }

    public void setThermalGainModeTemperatureRangeCallback(ThermalGainModeTemperatureRangeCallback lensCapabilities$ThermalGainModeTemperatureRangeCallback0) {
    }

    private void updateThermalGainModeTemperatureRange() {
    }

    class dji.sdk.camera.LensCapabilities.1 implements DJIParamAccessListener {
        dji.sdk.camera.LensCapabilities.1(LensCapabilities lensCapabilities0) {
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        }
    }

}

