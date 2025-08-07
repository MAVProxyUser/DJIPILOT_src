package dji.internal.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.SurfaceHolder.Callback;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.log.DJILog;
import dji.midware.interfaces.RecvDataCallback;
import dji.midware.media.opengl.surface.GLYUVSurface.BitmapCallback;
import dji.midware.media.opengl.surface.SurfaceInterface;

public class VideoSurfaceView extends SurfaceView implements SurfaceHolder.Callback, RecvDataCallback {
    public interface DJIGLSurfaceViewListener {
        DJIVideoDecoderController onRenderCreated(SurfaceInterface arg1);

        void onRenderCreatedPrepared();

        void onRenderDestroy();
    }

    private static final String TAG;
    private DJIGLSurfaceViewListener jOP;
    private int jOQ;
    private int jOR;
    private SurfaceInterface renderManager;

    public VideoSurfaceView(Context context0) {
        super(context0);
        this.init();
    }

    public VideoSurfaceView(Context context0, AttributeSet attributeSet0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.internal.view.VideoSurfaceView.1 implements BitmapCallback {
            final VideoSurfaceView jOS;
            final CompletionCallbackWith val$callback;

            dji.internal.view.VideoSurfaceView.1(VideoSurfaceView videoSurfaceView0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.midware.media.opengl.surface.GLYUVSurface$BitmapCallback
            public void onResult(Bitmap bitmap0) {
            }
        }

    }

    public void dhv() {
    }

    private void init() {
    }

    @Override  // android.view.SurfaceView
    protected void onMeasure(int v, int v1) {
    }

    @Override  // dji.midware.interfaces.RecvDataCallback
    public void oneFrameComeIn() {
    }

    @Override  // dji.midware.interfaces.RecvDataCallback
    public void resetVideoSurface(int v, int v1) {
    }

    public void setRenderListener(DJIGLSurfaceViewListener videoSurfaceView$DJIGLSurfaceViewListener0) {
        this.jOP = videoSurfaceView$DJIGLSurfaceViewListener0;
    }

    public void setRotateDegree(int v) {
    }

    public void setViewX(int v) {
    }

    @Override  // android.view.SurfaceHolder$Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder0, int v, int v1, int v2) {
        DJILog.d("VideoSurfaceView", "surfaceChanged", new Object[0]);
        SurfaceInterface surfaceInterface0 = this.renderManager;
        if(surfaceInterface0 != null) {
            surfaceInterface0.Kkkkkkkkkkkkkkkkkk(v1, v2, 0, this.jOQ);
            this.renderManager.onFrameAvailable(null);
        }
    }

    @Override  // android.view.SurfaceHolder$Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder0) {
    }

    @Override  // android.view.SurfaceHolder$Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder0) {
    }
}

