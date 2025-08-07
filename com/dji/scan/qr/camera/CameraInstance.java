package com.dji.scan.qr.camera;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import android.view.SurfaceHolder;
import com.dji.pubmodule.R.id;
import com.dji.scan.qr.Size;
import com.dji.scan.qr.Util;

public class CameraInstance {
    private static final String TAG;
    private DisplayConfiguration hjP;
    private CameraSettings hjQ;
    private Runnable hlA;
    private Runnable hlB;
    private Runnable hlC;
    private Runnable hlD;
    private CameraThread hlv;
    private CameraSurface hlw;
    private CameraManager hlx;
    private Handler hly;
    private boolean hlz;
    private boolean open;

    static {
    }

    public CameraInstance(Context context0) {
        this.open = false;
        this.hlz = true;
        this.hjQ = new CameraSettings();
        this.hlA = new Runnable() {
            final CameraInstance hlF;

            @Override
            public void run() {
                try {
                    Log.d(CameraInstance.access$100(), "Opening camera");
                    CameraInstance.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hlF).open();
                }
                catch(Exception exception0) {
                    CameraInstance.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hlF, exception0);
                    Log.e(CameraInstance.access$100(), "Failed to open camera", exception0);
                }
            }
        };
        this.hlB = new Runnable() {
            final CameraInstance hlF;

            {
                CameraInstance.this = cameraInstance0;
                super();
            }

            @Override
            public void run() {
                try {
                    Log.d("CameraInstance", "Configuring camera");
                    CameraInstance.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraInstance.this).cbg();
                    if(CameraInstance.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraInstance.this) != null) {
                        Size size0 = CameraInstance.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraInstance.this);
                        CameraInstance.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraInstance.this).obtainMessage(id.zxing_prewiew_size_ready, size0).sendToTarget();
                        return;
                    }
                }
                catch(Exception exception0) {
                    CameraInstance.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraInstance.this, exception0);
                    Log.e("CameraInstance", "Failed to configure camera", exception0);
                    return;
                }
            }
        };
        this.hlC = new Runnable() {
            final CameraInstance hlF;

            @Override
            public void run() {
                try {
                    Log.d(CameraInstance.access$100(), "Starting preview");
                    CameraInstance.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hlF).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraInstance.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hlF));
                    CameraInstance.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hlF).startPreview();
                }
                catch(Exception exception0) {
                    CameraInstance.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hlF, exception0);
                    Log.e(CameraInstance.access$100(), "Failed to start preview", exception0);
                }
            }
        };
        this.hlD = new Runnable() {
            final CameraInstance hlF;

            @Override
            public void run() {
            }
        };
        Util.caS();
        this.hlv = CameraThread.getInstance();
        this.hlx = new CameraManager(context0);
        this.hlx.setCameraSettings(this.hjQ);
    }

    public CameraInstance(CameraManager cameraManager0) {
        this.open = false;
        this.hlz = true;
        this.hjQ = new CameraSettings();
        this.hlA = new Runnable() {
            final CameraInstance hlF;

            @Override
            public void run() {
                try {
                    Log.d(CameraInstance.access$100(), "Opening camera");
                    CameraInstance.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hlF).open();
                }
                catch(Exception exception0) {
                    CameraInstance.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hlF, exception0);
                    Log.e(CameraInstance.access$100(), "Failed to open camera", exception0);
                }
            }
        };
        this.hlB = new Runnable() {
            final CameraInstance hlF;

            {
                CameraInstance.this = cameraInstance0;
                super();
            }

            @Override
            public void run() {
                try {
                    Log.d("CameraInstance", "Configuring camera");
                    CameraInstance.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraInstance.this).cbg();
                    if(CameraInstance.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraInstance.this) != null) {
                        Size size0 = CameraInstance.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraInstance.this);
                        CameraInstance.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraInstance.this).obtainMessage(id.zxing_prewiew_size_ready, size0).sendToTarget();
                        return;
                    }
                }
                catch(Exception exception0) {
                    CameraInstance.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraInstance.this, exception0);
                    Log.e("CameraInstance", "Failed to configure camera", exception0);
                    return;
                }
            }
        };
        this.hlC = new Runnable() {
            final CameraInstance hlF;

            @Override
            public void run() {
                try {
                    Log.d(CameraInstance.access$100(), "Starting preview");
                    CameraInstance.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hlF).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraInstance.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hlF));
                    CameraInstance.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hlF).startPreview();
                }
                catch(Exception exception0) {
                    CameraInstance.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hlF, exception0);
                    Log.e(CameraInstance.access$100(), "Failed to start preview", exception0);
                }
            }
        };
        this.hlD = new Runnable() {
            final CameraInstance hlF;

            @Override
            public void run() {
            }
        };
        Util.caS();
        this.hlx = cameraManager0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(Exception exception0) {
    }

    static CameraThread Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraInstance cameraInstance0) {
    }

    static CameraSurface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraInstance cameraInstance0) {
    }

    static Size Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraInstance cameraInstance0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraInstance cameraInstance0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSurface cameraSurface0) {
        this.hlw = cameraSurface0;
    }

    static CameraManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraInstance cameraInstance0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraInstance cameraInstance0, Exception exception0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraInstance cameraInstance0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Handler handler0) {
        this.hly = handler0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SurfaceHolder surfaceHolder0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DisplayConfiguration displayConfiguration0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreviewCallback previewCallback0) {

        class com.dji.scan.qr.camera.CameraInstance.2 implements Runnable {
            final CameraInstance hlF;
            final PreviewCallback hlG;

            com.dji.scan.qr.camera.CameraInstance.2(PreviewCallback previewCallback0) {
                CameraInstance.this = cameraInstance0;
                this.hlG = previewCallback0;
                super();
            }

            @Override
            public void run() {
                CameraInstance.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraInstance.this).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hlG);
            }
        }

    }

    // String Decryptor: 2 succeeded, 0 failed
    static String access$100() {
    }

    public DisplayConfiguration caY() {
    }

    private Size caZ() {
        return this.hlx.caZ();
    }

    public boolean cat() {
        return this.hlz;
    }

    public int cba() {
        return this.hlx.cba();
    }

    public void cbb() {
    }

    private void cbc() {
    }

    protected CameraManager cbd() {
    }

    protected CameraThread cbe() {
        return this.hlv;
    }

    protected CameraSurface cbf() {
    }

    public void close() {
        Util.caS();
        if(this.open) {
            this.hlv.Wwwwwwwwwwwwwwwwwwwwwwww(this.hlD);
        }
        else {
            this.hlz = true;
        }
        this.open = false;
    }

    public CameraSettings getCameraSettings() {
    }

    public boolean isOpen() {
    }

    public void open() {
        Util.caS();
        this.open = true;
        this.hlz = false;
        this.hlv.Wwwwwwwwwwwwwwwwwwwwwww(this.hlA);
    }

    public void setCameraSettings(CameraSettings cameraSettings0) {
    }

    public void setTorch(boolean z) {

        class com.dji.scan.qr.camera.CameraInstance.1 implements Runnable {
            final boolean hlE;
            final CameraInstance hlF;

            com.dji.scan.qr.camera.CameraInstance.1(CameraInstance cameraInstance0, boolean z) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void startPreview() {
    }
}

