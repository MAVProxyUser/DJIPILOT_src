package com.dji.scan.qr;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.SurfaceHolder.Callback;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView.SurfaceTextureListener;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.dji.pubmodule.R.styleable;
import com.dji.scan.qr.camera.CameraInstance;
import com.dji.scan.qr.camera.CameraSettings;
import com.dji.scan.qr.camera.CameraSurface;
import com.dji.scan.qr.camera.CenterCropStrategy;
import com.dji.scan.qr.camera.DisplayConfiguration;
import com.dji.scan.qr.camera.FitCenterStrategy;
import com.dji.scan.qr.camera.FitXYStrategy;
import com.dji.scan.qr.camera.PreviewScalingStrategy;
import java.util.ArrayList;
import java.util.List;

public class CameraPreview extends ViewGroup {
    public interface StateListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwww(Exception arg1);

        void cah();

        void cau();

        void cav();

        void caw();
    }

    private static final String TAG;
    private TextureView dxx;
    private CameraInstance hjG;
    private WindowManager hjH;
    private Handler hjI;
    private boolean hjJ;
    private boolean hjK;
    private RotationListener hjL;
    private int hjM;
    private static final int hjN;
    private List hjO;
    private DisplayConfiguration hjP;
    private CameraSettings hjQ;
    private Size hjR;
    private Size hjS;
    private Rect hjT;
    private Size hjU;
    private Rect hjV;
    private Rect hjW;
    private Size hjX;
    private double hjY;
    private PreviewScalingStrategy hjZ;
    private boolean hka;
    private final SurfaceHolder.Callback hkb;
    private final Handler.Callback hkc;
    private RotationCallback hkd;
    private final StateListener hke;
    private SurfaceView surfaceView;

    static {
    }

    public CameraPreview(Context context0) {
    }

    public CameraPreview(Context context0, AttributeSet attributeSet0) {
    }

    public CameraPreview(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.hjJ = false;
        this.hjK = false;
        this.hjM = -1;
        this.hjO = new ArrayList();
        this.hjQ = new CameraSettings();
        this.hjV = null;
        this.hjW = null;
        this.hjX = null;
        this.hjY = 0.1;
        this.hjZ = null;
        this.hka = false;
        this.hkb = new SurfaceHolder.Callback() {
            final CameraPreview hkf;

            @Override  // android.view.SurfaceHolder$Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder0, int v, int v1, int v2) {
            }

            @Override  // android.view.SurfaceHolder$Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder0) {
            }

            @Override  // android.view.SurfaceHolder$Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder0) {
            }
        };
        this.hkc = new Handler.Callback() {
            final CameraPreview hkf;

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
            }
        };
        this.hkd = new RotationCallback() {
            final CameraPreview hkf;

            @Override  // com.dji.scan.qr.RotationCallback
            public void zb(int v) {
                CameraPreview.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hkf).postDelayed(new Runnable() {
                    final com.dji.scan.qr.CameraPreview.4 hkg;

                    {
                        com.dji.scan.qr.CameraPreview.4.this = cameraPreview$40;
                        super();
                    }

                    @Override
                    public void run() {
                    }
                }, 0xFAL);
            }
        };
        this.hke = new StateListener() {
            final CameraPreview hkf;

            {
                CameraPreview.this = cameraPreview0;
                super();
            }

            @Override  // com.dji.scan.qr.CameraPreview$StateListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwww(Exception exception0) {
            }

            @Override  // com.dji.scan.qr.CameraPreview$StateListener
            public void cah() {
            }

            @Override  // com.dji.scan.qr.CameraPreview$StateListener
            public void cau() {
            }

            @Override  // com.dji.scan.qr.CameraPreview$StateListener
            public void cav() {
            }

            @Override  // com.dji.scan.qr.CameraPreview$StateListener
            public void caw() {
            }
        };
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, attributeSet0, v, 0);
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0) {
        TypedArray typedArray0 = this.getContext().obtainStyledAttributes(attributeSet0, styleable.zxing_camera_preview);
        int v = (int)typedArray0.getDimension(styleable.zxing_camera_preview_zxing_framing_rect_width, -1.0f);
        int v1 = (int)typedArray0.getDimension(styleable.zxing_camera_preview_zxing_framing_rect_height, -1.0f);
        if(v > 0 && v1 > 0) {
            this.hjX = new Size(v, v1);
        }
        this.hjJ = typedArray0.getBoolean(styleable.zxing_camera_preview_zxing_use_texture_view, true);
        int v2 = typedArray0.getInteger(styleable.zxing_camera_preview_zxing_preview_scaling_strategy, -1);
        if(v2 == 1) {
            this.hjZ = new CenterCropStrategy();
        }
        else {
            switch(v2) {
                case 2: {
                    this.hjZ = new FitCenterStrategy();
                    break;
                }
                case 3: {
                    this.hjZ = new FitXYStrategy();
                }
            }
        }
        typedArray0.recycle();
    }

    protected Rect Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, Rect rect1) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPreview cameraPreview0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPreview cameraPreview0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPreview cameraPreview0) {
    }

    static StateListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPreview cameraPreview0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPreview cameraPreview0, Size size0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Size size0) {
    }

    static Size Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPreview cameraPreview0, Size size0) {
        cameraPreview0.hjU = size0;
        return size0;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraPreview cameraPreview0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Size size0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSurface cameraSurface0) {
    }

    protected Matrix Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Size size0, Size size1) {
        float f3;
        float f = ((float)size0.width) / ((float)size0.height);
        float f1 = ((float)size1.width) / ((float)size1.height);
        float f2 = 1.0f;
        if((f < f1)) {
            f2 = f1 / f;
            f3 = 1.0f;
        }
        else {
            f3 = f / f1;
        }
        Matrix matrix0 = new Matrix();
        matrix0.setScale(f2, f3);
        matrix0.postTranslate((((float)size0.width) - ((float)size0.width) * f2) / 2.0f, (((float)size0.height) - ((float)size0.height) * f3) / 2.0f);
        return matrix0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StateListener cameraPreview$StateListener0) {
    }

    static String access$200() {
    }

    protected void cah() {
    }

    private TextureView.SurfaceTextureListener caj() {

        class com.dji.scan.qr.CameraPreview.1 implements TextureView.SurfaceTextureListener {
            final CameraPreview hkf;

            com.dji.scan.qr.CameraPreview.1() {
                CameraPreview.this = cameraPreview0;
                super();
            }

            @Override  // android.view.TextureView$SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture0, int v, int v1) {
            }

            @Override  // android.view.TextureView$SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture0) {
            }

            @Override  // android.view.TextureView$SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture0, int v, int v1) {
            }

            @Override  // android.view.TextureView$SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture0) {
            }
        }

    }

    private void cak() {
    }

    private void cal() {
    }

    private void cam() {
    }

    private void can() {
    }

    public void cao() {
    }

    public boolean cap() {
    }

    private void caq() {
    }

    protected CameraInstance car() {
    }

    public boolean cas() {
    }

    public boolean cat() {
        return this.hjG == null || (this.hjG.cat());
    }

    public CameraInstance getCameraInstance() {
    }

    public CameraSettings getCameraSettings() {
        return this.hjQ;
    }

    private int getDisplayRotation() {
    }

    public Rect getFramingRect() {
    }

    public Size getFramingRectSize() {
    }

    public double getMarginFraction() {
    }

    public Rect getPreviewFramingRect() {
        return this.hjW;
    }

    public PreviewScalingStrategy getPreviewScalingStrategy() {
        PreviewScalingStrategy previewScalingStrategy0 = this.hjZ;
        if(previewScalingStrategy0 != null) {
            return previewScalingStrategy0;
        }
        return this.dxx != null ? new CenterCropStrategy() : new FitCenterStrategy();
    }

    protected boolean isActive() {
        return this.hjG != null;
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable0) {
    }

    @Override  // android.view.View
    protected Parcelable onSaveInstanceState() {
    }

    public void pause() {
    }

    public void resume() {
    }

    public void setCameraSettings(CameraSettings cameraSettings0) {
    }

    public void setFramingRectSize(Size size0) {
        this.hjX = size0;
    }

    public void setMarginFraction(double f) {
    }

    public void setPreviewScalingStrategy(PreviewScalingStrategy previewScalingStrategy0) {
    }

    public void setTorch(boolean z) {
    }

    public void setUseTextureView(boolean z) {
    }
}

