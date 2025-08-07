package dji.internal.camera;

import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.PIPPosition;
import dji.common.camera.SettingsDefinitions.TemperatureUnit;
import dji.common.camera.SettingsDefinitions.ThermalIsothermUnit;
import dji.common.camera.StorageState.Builder;
import dji.common.camera.StorageState.Callback;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.midware.data.model.P3.DataCameraGetPushShotParams;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.util.DoubleCameraSupportUtil;

public class XT2Camera extends BaseCamera {
    private static final String TAG;
    private Builder jta;
    private Callback jtb;

    static {
    }

    static Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XT2Camera xT2Camera0) {
        return xT2Camera0.jta;
    }

    static Callback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XT2Camera xT2Camera0) {
    }

    private int cZg() {
        return DoubleCameraSupportUtil.Sl(2);
    }

    @Override  // dji.internal.camera.BaseCamera
    public void destroy() {
    }

    @Override  // dji.sdk.camera.Camera
    public void getDisplayMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getDualFeedHorizontalAlignmentOffset(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getDualFeedVerticalAlignmentOffset(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getMSXLevel(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getPIPPosition(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.internal.camera.BaseCamera
    public void getThermalIsothermUnit(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void getThermalTemperatureUnit(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.internal.camera.BaseCamera
    public boolean isConnected() {
    }

    @Override  // dji.internal.camera.BaseCamera
    public void onEvent3BackgroundThread(DataCameraGetPushShotParams dataCameraGetPushShotParams0) {

        class dji.internal.camera.XT2Camera.2 implements Runnable {
            final XT2Camera jtc;

            dji.internal.camera.XT2Camera.2(XT2Camera xT2Camera0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // dji.internal.camera.BaseCamera
    public void onEvent3BackgroundThread(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {

        class dji.internal.camera.XT2Camera.1 implements Runnable {
            final XT2Camera jtc;

            dji.internal.camera.XT2Camera.1(XT2Camera xT2Camera0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // dji.sdk.camera.Camera
    public void setDisplayMode(DisplayMode settingsDefinitions$DisplayMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setDualFeedHorizontalAlignmentOffset(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setDualFeedVerticalAlignmentOffset(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setMSXLevel(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setPIPPosition(PIPPosition settingsDefinitions$PIPPosition0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setSDCardStateCallBackForXT(Callback storageState$Callback0) {
    }

    @Override  // dji.internal.camera.BaseCamera
    public void setThermalIsothermUnit(ThermalIsothermUnit settingsDefinitions$ThermalIsothermUnit0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.camera.Camera
    public void setThermalTemperatureUnit(TemperatureUnit settingsDefinitions$TemperatureUnit0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }
}

