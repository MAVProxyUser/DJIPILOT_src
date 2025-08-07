package dji.internal.view;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import dji.midware.interfaces.RecvDataCallback;
import dji.midware.media.DJIVideoDecoder.VideoDecodeStatus;
import dji.midware.media.DJIVideoDecoder;
import dji.midware.media.opengl.surface.SurfaceInterface;
import java.lang.ref.WeakReference;

public class DJIVideoDecoderController {
    static final class ViewHandler extends Handler {
        private final WeakReference jOO;

        public ViewHandler(DJIVideoDecoderController dJIVideoDecoderController0) {
            super(Looper.getMainLooper());
            this.jOO = new WeakReference(dJIVideoDecoderController0);
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private static final String TAG;
    private Context context;
    public DJIVideoDecoder decoder;
    private static final boolean jOJ;
    private static final int jOK;
    private static final int jOL;
    private RecvDataCallback jOM;
    private ViewHandler jON;
    private SurfaceInterface renderManager;

    public DJIVideoDecoderController(Context context0, SurfaceInterface surfaceInterface0) {
    }

    static RecvDataCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVideoDecoderController dJIVideoDecoderController0) {
    }

    static SurfaceInterface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVideoDecoderController dJIVideoDecoderController0) {
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVideoDecoderController dJIVideoDecoderController0) {
        return dJIVideoDecoderController0.context;
    }

    public void dhu() {
    }

    public void onEvent3MainThread(VideoDecodeStatus dJIVideoDecoder$VideoDecodeStatus0) {
    }

    public void resetToManager() {
    }

    public void setRecvDataCallBack(RecvDataCallback recvDataCallback0) {
        this.jOM = recvDataCallback0;
        DJIVideoDecoder dJIVideoDecoder0 = this.decoder;
        if(dJIVideoDecoder0 != null) {
            dJIVideoDecoder0.setRecvDataCallBack(recvDataCallback0);
        }
    }

    public void setSurface(SurfaceInterface surfaceInterface0) {
    }
}

