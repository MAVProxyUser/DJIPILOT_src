package com.dji.scan.qr.camera;

import android.content.Context;
import android.hardware.Camera.CameraInfo;
import android.hardware.Camera.Parameters;
import android.hardware.Camera.PreviewCallback;
import android.hardware.Camera;
import android.view.SurfaceHolder;
import com.dji.scan.qr.Size;
import com.dji.scan.zxing.AmbientLightManager;
import java.io.IOException;
import java.util.List;

public final class CameraManager {
    final class CameraPreviewCallback implements Camera.PreviewCallback {
        private PreviewCallback hlP;
        private Size hlQ;
        final CameraManager hlR;

        public CameraPreviewCallback(CameraManager cameraManager0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Size size0) {
            this.hlQ = size0;
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreviewCallback previewCallback0) {
        }

        @Override  // android.hardware.Camera$PreviewCallback
        public void onPreviewFrame(byte[] arr_b, Camera camera0) {
        }
    }

    private static final String TAG;
    private Context context;
    private DisplayConfiguration hjP;
    private Size hjS;
    private Camera.CameraInfo hlH;
    private AutoFocusManager hlI;
    private AmbientLightManager hlJ;
    private boolean hlK;
    private String hlL;
    private CameraSettings hlM;
    private Size hlN;
    private final CameraPreviewCallback hlO;
    private Camera hlo;
    private int rotationDegrees;

    static {
    }

    public CameraManager(Context context0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSurface cameraSurface0) throws IOException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreviewCallback previewCallback0) {
    }

    private static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Camera.Parameters camera$Parameters0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DisplayConfiguration displayConfiguration0) {
    }

    static String access$000() {
    }

    public DisplayConfiguration caY() {
    }

    public Size caZ() {
    }

    public int cba() {
    }

    public void cbg() {
    }

    public boolean cbh() {
    }

    private Camera.Parameters cbi() {
    }

    private int cbj() {
    }

    private void cbk() {
    }

    public Size cbl() {
    }

    public boolean cbm() {
    }

    public Camera cbn() {
        return this.hlo;
    }

    public void close() {
    }

    public CameraSettings getCameraSettings() {
    }

    public boolean isOpen() {
        return this.hlo != null;
    }

    private void mI(boolean z) {
    }

    public void open() {
    }

    public void setCameraSettings(CameraSettings cameraSettings0) {
    }

    public void setPreviewDisplay(SurfaceHolder surfaceHolder0) throws IOException {
    }

    public void setTorch(boolean z) {
    }

    public void startPreview() {
    }

    public void stopPreview() {
        AutoFocusManager autoFocusManager0 = this.hlI;
        if(autoFocusManager0 != null) {
            autoFocusManager0.stop();
            this.hlI = null;
        }
        AmbientLightManager ambientLightManager0 = this.hlJ;
        if(ambientLightManager0 != null) {
            ambientLightManager0.stop();
            this.hlJ = null;
        }
        Camera camera0 = this.hlo;
        if(camera0 != null && (this.hlK)) {
            camera0.stopPreview();
            this.hlO.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
            this.hlK = false;
        }
    }

    private void ze(int v) {
    }
}

