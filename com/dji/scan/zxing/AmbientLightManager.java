package com.dji.scan.zxing;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.Handler;
import com.dji.scan.qr.camera.CameraManager;
import com.dji.scan.qr.camera.CameraSettings;

public final class AmbientLightManager implements SensorEventListener {
    private Context context;
    private Handler handler;
    private CameraSettings hjQ;
    private CameraManager hlx;
    private static final float hmj;
    private static final float hmk;
    private Sensor hml;

    public AmbientLightManager(Context context0, CameraManager cameraManager0, CameraSettings cameraSettings0) {
        this.context = context0;
        this.hlx = cameraManager0;
        this.hjQ = cameraSettings0;
        this.handler = new Handler();
    }

    static CameraManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AmbientLightManager ambientLightManager0) {
    }

    @Override  // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor0, int v) {
    }

    @Override  // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent0) {
    }

    private void setTorch(boolean z) {
        this.handler.post(new Runnable(z) {
            final boolean hlE;
            final AmbientLightManager hmm;

            @Override
            public void run() {
            }
        });
    }

    public void start() {
    }

    public void stop() {
    }
}

