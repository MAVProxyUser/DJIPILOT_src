package com.dji.industry.pilot.flightbase.livevideo;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.SurfaceHolder.Callback;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView.SurfaceTextureListener;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.view.SwappableLayout.ViewState;
import dji.log.DJILog;
import dji.midware.data.manager.Dpad.DJISysPropManager;
import dji.midware.data.manager.Dpad.DpadProductManager;
import io.reactivex.disposables.Disposable;

public class VideoProxyView extends FrameLayout implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public interface VideoProxySurfaceListener {
        void Wwwwwwwwwwwwwwwwwwwwww(Object arg1, int arg2, int arg3);

        void Wwwwwwwwwwwwwwwwwwwwwww(Object arg1, int arg2, int arg3);

        void as(Object arg1);
    }

    private static final String TAG;
    private View aJY;
    private ViewState dDf;
    private VideoProxySurfaceListener dFF;
    private static int dFG;
    private boolean dFH;
    private long dFI;
    private boolean dFJ;
    private Disposable dFK;

    public VideoProxyView(Context context0) {
    }

    public VideoProxyView(Context context0, AttributeSet attributeSet0) {
    }

    public VideoProxyView(Context context0, AttributeSet attributeSet0, int v) {
    }

    static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoProxyView videoProxyView0) {
    }

    static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoProxyView videoProxyView0, View view0) {
        videoProxyView0.aJY = view0;
        return view0;
    }

    static VideoProxySurfaceListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoProxyView videoProxyView0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, ViewState swappableLayout$ViewState0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex cameraIndex0, ViewState swappableLayout$ViewState0, boolean z) {
    }

    private void axt() {

        class com.dji.industry.pilot.flightbase.livevideo.VideoProxyView.1 implements SurfaceHolder.Callback {
            final SurfaceView dFL;
            final VideoProxyView dFM;

            com.dji.industry.pilot.flightbase.livevideo.VideoProxyView.1(SurfaceView surfaceView0) {
                VideoProxyView.this = videoProxyView0;
                this.dFL = surfaceView0;
                super();
            }

            @Override  // android.view.SurfaceHolder$Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder0, int v, int v1, int v2) {
            }

            @Override  // android.view.SurfaceHolder$Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder0) {
            }

            @Override  // android.view.SurfaceHolder$Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder0) {
            }
        }

    }

    public void axu() {
    }

    private SurfaceView axv() {
    }

    private TextureView axw() {
    }

    private void dA(boolean z) {
    }

    public void dz(boolean z) {
    }

    private void initParams() {
    }

    public static void lambda$GlJd8vZKWXBTqRmjrF7_id3raQU(VideoProxyView videoProxyView0, boolean z) {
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

    public void setCallback(VideoProxySurfaceListener videoProxyView$VideoProxySurfaceListener0) {
        this.dFF = videoProxyView$VideoProxySurfaceListener0;
    }

    @Override  // android.view.SurfaceHolder$Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder0, int v, int v1, int v2) {
        if(this.dFF != null) {
            DJILog.d("VideoProxyView", "surface changed width %d height %d", new Object[]{v1, v2});
            this.dFF.Wwwwwwwwwwwwwwwwwwwwww(surfaceHolder0, v1, v2);
        }
    }

    @Override  // android.view.SurfaceHolder$Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder0) {
    }

    @Override  // android.view.SurfaceHolder$Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder0) {
        if(this.dFF != null) {
            DJILog.d("VideoProxyView", "surface destroyed", new Object[0]);
            this.dFF.as(surfaceHolder0);
        }
        --VideoProxyView.dFG;
        if(VideoProxyView.dFG <= 0 && (DpadProductManager.getInstance().isPM430())) {
            DJISysPropManager.setFpv(0);
        }
    }
}

