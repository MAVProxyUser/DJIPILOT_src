package dji.ui.widget;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.TextureView.SurfaceTextureListener;
import dji.common.error.DJIError;
import dji.common.product.Model;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.ProductKey;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;
import dji.sdk.airlink.LightbridgeLink;
import dji.sdk.camera.VideoFeeder.VideoDataListener;
import dji.sdk.camera.VideoFeeder.VideoFeed;
import dji.sdk.codec.DJICodecManager;
import dji.ui.R.styleable;
import dji.ui.base.DULTextureViewWidget;
import dji.ui.utils.ViewUtils;

public class FPVWidget extends DULTextureViewWidget implements TextureView.SurfaceTextureListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class VideoSource extends Enum {
        public static final enum VideoSource AUTO;
        public static final enum VideoSource PRIMARY;
        public static final enum VideoSource SECONDARY;
        private static final VideoSource[] mVj;
        private int value;

        static {
        }

        private VideoSource(String s, int v, int v1) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoSource fPVWidget$VideoSource0) {
        }

        private boolean _equals(int v) {
            return this.value == v;
        }

        public static VideoSource find(int v) {
        }

        public int value() {
        }

        public static VideoSource valueOf(String s) {
        }

        public static VideoSource[] values() {
            return (VideoSource[])VideoSource.mVj.clone();
        }
    }

    private static final String TAG;
    private VideoDataListener jsP;
    private Model mVa;
    protected DJICodecManager mVb;
    private SurfaceTexture mVc;
    private VideoSource mVd;
    private ProductKey mVe;
    private boolean mVf;
    private VideoFeed mVg;
    private int videoHeight;
    private int videoWidth;

    public FPVWidget(Context context0) {
        this(context0, null, 0);
    }

    public FPVWidget(Context context0, AttributeSet attributeSet0) {
    }

    public FPVWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private boolean Illlll(Model model0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
        if(dJIKey0.equals(this.mVe)) {
            if(this.mVb == null) {
                this.onSurfaceTextureAvailable(this.mVc, this.videoWidth, this.videoHeight);
            }
            this.ecG();
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LightbridgeLink lightbridgeLink0, boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FPVWidget fPVWidget0, LightbridgeLink lightbridgeLink0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FPVWidget fPVWidget0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFeed videoFeeder$VideoFeed0, boolean z) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private void dC(int v, int v1) {
    }

    @Override  // dji.ui.base.TrackableWidget
    public boolean dXU() {
        return true;
    }

    private void ecG() {
    }

    private void ecH() {

        class dji.ui.widget.FPVWidget.2 implements CompletionCallback {
            final FPVWidget mVh;
            final LightbridgeLink mVi;

            dji.ui.widget.FPVWidget.2(FPVWidget fPVWidget0, LightbridgeLink lightbridgeLink0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }

    public VideoSource getVideoSource() {
    }

    @Override  // dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
        if(this.isInEditMode()) {
            return;
        }
        this.mVd = VideoSource.find(ViewUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, attributeSet0, styleable.FPVWidget, styleable.FPVWidget_videoSource, VideoSource.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoSource.AUTO)));
        this.mVf = this.mVd != VideoSource.SECONDARY;
        this.jsP = new VideoDataListener() {
            final FPVWidget mVh;

            @Override  // dji.sdk.camera.VideoFeeder$VideoDataListener
            public void onReceive(byte[] arr_b, int v) {
                if(this.mVh.mVb != null) {
                    this.mVh.mVb.sendDataToDecoder(arr_b, v, (FPVWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mVh) ? VideoStreamSource.Camera.getIndex() : VideoStreamSource.Fpv.getIndex()));
                }
            }
        };
        this.setSurfaceTextureListener(this);
    }

    @Override  // dji.ui.base.DULTextureViewWidget
    public void onDetachedFromWindow() {
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture0, int v, int v1) {
        if(this.mVb == null) {
            if(KeyManager.getInstance() == null) {
                this.mVc = surfaceTexture0;
                this.videoWidth = v;
                this.videoHeight = v1;
                return;
            }
            this.mVb = new DJICodecManager(this.getContext(), surfaceTexture0, v, v1, (this.mVf ? VideoStreamSource.Camera : VideoStreamSource.Fpv));
        }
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

    private void setDJICameraChannel(LightbridgeLink lightbridgeLink0) {

        class dji.ui.widget.FPVWidget.3 implements CompletionCallback {
            final FPVWidget mVh;

            dji.ui.widget.FPVWidget.3(FPVWidget fPVWidget0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }

    public void setVideoSource(VideoSource fPVWidget$VideoSource0) {
    }
}

