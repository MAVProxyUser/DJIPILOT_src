package dji.internal.camera;

import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataCameraGetPushStorageInfo;

public class WM245DualIRCamera extends XT2Camera {
    @Override  // dji.internal.camera.XT2Camera
    public void onEvent3BackgroundThread(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
    }

    @Override  // dji.internal.camera.BaseCamera
    public void onEvent3BackgroundThread(DataCameraGetPushStorageInfo dataCameraGetPushStorageInfo0) {
    }
}

