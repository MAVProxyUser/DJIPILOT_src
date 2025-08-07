package com.dji.scan.qr.camera;

import android.hardware.Camera.AutoFocusCallback;
import android.hardware.Camera;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.util.Collection;

public final class AutoFocusManager {
    private static final String TAG;
    private Handler handler;
    private static final long hlk;
    private boolean hll;
    private boolean hlm;
    private final boolean hln;
    private final Camera hlo;
    private int hlp;
    private static final Collection hlq;
    private final Handler.Callback hlr;
    private final Camera.AutoFocusCallback hls;

    static {
    }

    public AutoFocusManager(Camera camera0, CameraSettings cameraSettings0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoFocusManager autoFocusManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoFocusManager autoFocusManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoFocusManager autoFocusManager0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoFocusManager autoFocusManager0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AutoFocusManager autoFocusManager0, boolean z) {
    }

    private void caV() {
    }

    private void caW() {
    }

    private void caX() {
    }

    public void start() {
    }

    public void stop() {
        this.hll = true;
        this.hlm = false;
        this.caX();
        if(this.hln) {
            try {
                this.hlo.cancelAutoFocus();
            }
            catch(RuntimeException runtimeException0) {
                Log.w("AutoFocusManager", "Unexpected exception while cancelling focusing", runtimeException0);
            }
            return;
        }
    }

    class com.dji.scan.qr.camera.AutoFocusManager.1 implements Handler.Callback {
        final AutoFocusManager hlt;

        com.dji.scan.qr.camera.AutoFocusManager.1(AutoFocusManager autoFocusManager0) {
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
        }
    }


    class com.dji.scan.qr.camera.AutoFocusManager.2 implements Camera.AutoFocusCallback {
        final AutoFocusManager hlt;

        com.dji.scan.qr.camera.AutoFocusManager.2(AutoFocusManager autoFocusManager0) {
        }

        @Override  // android.hardware.Camera$AutoFocusCallback
        public void onAutoFocus(boolean z, Camera camera0) {

            class com.dji.scan.qr.camera.AutoFocusManager.2.1 implements Runnable {
                final com.dji.scan.qr.camera.AutoFocusManager.2 hlu;

                com.dji.scan.qr.camera.AutoFocusManager.2.1(com.dji.scan.qr.camera.AutoFocusManager.2 autoFocusManager$20) {
                }

                @Override
                public void run() {
                    AutoFocusManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hlu.hlt, false);
                    AutoFocusManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hlu.hlt);
                }
            }

        }
    }

}

