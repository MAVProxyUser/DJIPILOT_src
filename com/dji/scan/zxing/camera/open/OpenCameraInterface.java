package com.dji.scan.zxing.camera.open;

import android.hardware.Camera.CameraInfo;
import android.hardware.Camera;
import android.util.Log;

public final class OpenCameraInterface {
    private static final String TAG;
    public static final int hnv;

    static {
    }

    public static Camera open(int v) {
    }

    public static int zi(int v) {
        int v1 = Camera.getNumberOfCameras();
        if(v1 == 0) {
            Log.w(OpenCameraInterface.TAG, "No cameras!");
            return -1;
        }
        int v2 = v < 0 ? 0 : 1;
        if(v2 == 0) {
            for(v = 0; v < v1; ++v) {
                Camera.CameraInfo camera$CameraInfo0 = new Camera.CameraInfo();
                Camera.getCameraInfo(v, camera$CameraInfo0);
                if(camera$CameraInfo0.facing == 0) {
                    break;
                }
            }
        }
        if(v < v1) {
            return v;
        }
        return v2 == 0 ? 0 : -1;
    }
}

