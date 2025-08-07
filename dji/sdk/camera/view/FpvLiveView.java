package dji.sdk.camera.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceHolder.Callback;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import dji.midware.media.DJIVideoDecoder;
import dji.midware.media.opengl.SurfaceManager;
import dji.midware.media.opengl.surface.SurfaceInterface;
import dji.midware.natives.FPVController;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;

public class FpvLiveView extends SurfaceView implements SurfaceHolder.Callback {
    public static final String TAG;
    public DJIVideoDecoder decoder;
    private SurfaceInterface renderManager;

    public FpvLiveView(Context context0, AttributeSet attributeSet0) {
    }

    private void init() {
    }

    @Override  // android.view.SurfaceHolder$Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder0, int v, int v1, int v2) {
    }

    @Override  // android.view.SurfaceHolder$Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder0) {
        this.renderManager = SurfaceManager.dCT();
        this.renderManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(surfaceHolder0, this.getWidth(), this.getHeight(), 0, 0, false, false);
        this.decoder = new DJIVideoDecoder(this.getContext().getApplicationContext(), true, this.renderManager, VideoStreamSource.Fpv);
        FPVController.native_setDecodeMode(false);
    }

    @Override  // android.view.SurfaceHolder$Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder0) {
    }
}

