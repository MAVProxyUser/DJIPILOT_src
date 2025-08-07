package dji.midware.media.opengl.surface;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.media.DJIDecodeServer.FrameFovType;
import dji.midware.media.IDJIVideoDecoder;
import dji.midware.media.opengl.DJILiveviewRenderController.DlogRenderEvent;
import dji.midware.media.opengl.GLContextMgr.ExtraSurfaceInfo;
import dji.midware.media.opengl.GLContextMgr;
import dji.midware.media.opengl.extra.ExtraRenderThread;
import dji.midware.media.opengl.extra.FrameBufferTexturePair;
import dji.midware.media.opengl.renderer.GLFellowRender;
import dji.midware.media.opengl.renderer.GLGrayRender;
import dji.midware.media.opengl.renderer.GLIdentityRender;
import dji.midware.media.opengl.renderer.GLLutRender;
import dji.midware.media.opengl.renderer.GLRGB2YUVRender;
import dji.midware.media.opengl.renderer.GLRenderBase;
import dji.midware.media.opengl.renderer.OverExposureWarner;
import dji.midware.media.opengl.renderer.PeakingFocusPresenter;
import dji.midware.util.DJIEventBusUtil;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class GLYUVSurface implements SurfaceInterface {
    public interface BitmapCallback {
        void onResult(Bitmap arg1);
    }

    class GetDataTask implements Runnable {
        private CountDownLatch cdl;
        private int height;
        final GLYUVSurface laQ;
        private Object laW;
        private ByteBuffer laX;
        private boolean laY;
        private int width;

        GetDataTask() {
            this.laW = new Object();
        }

        public ByteBuffer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, TimeUnit timeUnit0, boolean z) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, TimeUnit timeUnit0) {
        }

        @Override
        public void run() {
        }
    }

    class GetYuvDataTask implements Runnable {
        public CountDownLatch cdl;
        public int height;
        final GLYUVSurface laQ;
        public ByteBuffer laX;
        public int width;

        GetYuvDataTask(GLYUVSurface gLYUVSurface0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, TimeUnit timeUnit0) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, TimeUnit timeUnit0) {
        }

        @Override
        public void run() {
        }
    }

    interface ReadPixelResultListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer arg1);

        void onFailure();
    }

    class ReadPixelSeperatlyTask implements Runnable {
        private int height;
        final GLYUVSurface laQ;
        private ByteBuffer laZ;
        private ReadPixelResultListener lba;
        private int lbb;
        private boolean lbc;
        private int lbd;
        private int lbe;
        private int width;

        public ReadPixelSeperatlyTask(GLYUVSurface gLYUVSurface0, ByteBuffer byteBuffer0, int v, int v1, ReadPixelResultListener gLYUVSurface$ReadPixelResultListener0) {
        }

        public void execute() {
            if(this.laZ == null) {
                return;
            }
            this.lbd = 0;
            this.lbb = 0;
            this.laZ.clear();
            GLYUVSurface.Wwwwwwwwwwwwwwwwwwwwww(this.laQ).getTransformMatrix(GLYUVSurface.Wwwwwwwwwwwwwwwwwwwwwww(this.laQ));
            FrameBufferTexturePair frameBufferTexturePair0 = GLYUVSurface.Wwww(this.laQ);
            GLYUVSurface.Www(this.laQ).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(frameBufferTexturePair0, GLYUVSurface.Wwwwwwwwwwwwwwwwwwww(this.laQ), 0x8D65, GLYUVSurface.Wwwwwwwwwwwwwwwwwwwwwww(this.laQ), false, 0.0f, 0, 0, this.width, this.height);
        }

        @Override
        public void run() {
        }
    }

    public static final boolean DEBUG;
    private static final boolean DEBUG_SYNC;
    public static final String TAG;
    boolean bks;
    private int interval;
    private boolean jKL;
    private int jLj;
    private int kSi;
    private static final int kSm;
    private long kSn;
    private volatile int kXU;
    private volatile int kXV;
    private long kXW;
    private byte[] kYA;
    private int kYB;
    private int kYC;
    private boolean kYt;
    private byte[] kYz;
    public static final boolean kZJ;
    private boolean kZK;
    private float kZL;
    private boolean kZM;
    private int kZN;
    private boolean kZO;
    private boolean kZP;
    private boolean kZQ;
    private SurfaceTexture kZR;
    private Surface kZS;
    private int kZT;
    private float[] kZU;
    private GLContextMgr kZV;
    private GLContextMgr kZW;
    private GLIdentityRender kZX;
    private GLIdentityRender kZY;
    private GLIdentityRender kZZ;
    private ByteBuffer laA;
    private int laB;
    private int laC;
    private long laD;
    private GetDataTask laE;
    private GetDataTask laF;
    private FrameBufferTexturePair laG;
    private GLRGB2YUVRender laH;
    private GLGrayRender laI;
    private ReadPixelSeperatlyTask laJ;
    public static int laK;
    private static int laL;
    private FrameBufferTexturePair laM;
    private FrameBufferTexturePair laN;
    private ExtraRenderThread laO;
    private final Object laP;
    private GLFellowRender laa;
    private GLIdentityRender lab;
    private PeakingFocusPresenter lac;
    private OverExposureWarner lad;
    private OverExposureWarner lae;
    private GLLutRender laf;
    private GLLutRender lag;
    private GLRenderBase lah;
    private boolean lai;
    private HandlerThread laj;
    private final Object lak;
    private Handler lal;
    private BlockingQueue lam;
    private boolean lan;
    private Surface lao;
    private IDJIVideoDecoder lap;
    private List laq;
    private boolean lar;
    private int las;
    private FrameBufferTexturePair[] lau;
    private CacheContainer lav;
    private int law;
    private int lax;
    private Runnable lay;
    private Bitmap laz;
    private Object listenerSync;
    private int maxSize;
    private volatile int viewportHeight;
    private volatile int viewportWidth;

    static {
    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public void Illlllllllllllllllllllll(String s, int v) {
        if(s != null) {
            ExtraRenderThread extraRenderThread0 = this.laO;
            if(extraRenderThread0 != null) {
                extraRenderThread0.setAsyncRenderInterval(s, v);
            }
        }
    }

    private void Kkkkkkkkkkkkkkkkk(int v, int v1, int v2, int v3) {
    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public void Kkkkkkkkkkkkkkkkkk(int v, int v1, int v2, int v3) {
    }

    static FrameBufferTexturePair Kkkkkkkkkkkkkkkkkkkkkkkkkk(GLYUVSurface gLYUVSurface0) {
        return gLYUVSurface0.laG;
    }

    private void Rz(int v) {
        if(this.laO == null) {
            return;
        }
        Object object0 = this.laP;
        synchronized(object0) {
            this.laO.Rx(v);
            return;
        }
    }

    static GLIdentityRender Www(GLYUVSurface gLYUVSurface0) {
    }

    static FrameBufferTexturePair Wwww(GLYUVSurface gLYUVSurface0) {
        return gLYUVSurface0.dDt();
    }

    static GLRGB2YUVRender Wwwww(GLYUVSurface gLYUVSurface0) {
    }

    static HandlerThread Wwwwww(GLYUVSurface gLYUVSurface0) {
        return gLYUVSurface0.laj;
    }

    static void Wwwwwww(GLYUVSurface gLYUVSurface0) {
    }

    static Bitmap Wwwwwwww(GLYUVSurface gLYUVSurface0) {
    }

    static ByteBuffer Wwwwwwwww(GLYUVSurface gLYUVSurface0) {
    }

    static int Wwwwwwwwww(GLYUVSurface gLYUVSurface0) {
    }

    static int Wwwwwwwwwww(GLYUVSurface gLYUVSurface0) {
    }

    static int Wwwwwwwwwwww(GLYUVSurface gLYUVSurface0) {
    }

    static int Wwwwwwwwwwwww(GLYUVSurface gLYUVSurface0) {
    }

    static GLGrayRender Wwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0) {
        return gLYUVSurface0.laI;
    }

    static int Wwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0) {
    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public void Wwwwwwwwwwwwwww(boolean z, int v) {
    }

    static int Wwwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0) {
    }

    static int Wwwwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0) {
        return gLYUVSurface0.kXU;
    }

    static GLIdentityRender Wwwwwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0) {
    }

    static int Wwwwwwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0) {
    }

    static int Wwwwwwwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0) {
    }

    static FrameBufferTexturePair Wwwwwwwwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(Runnable runnable0) {
    }

    static SurfaceTexture Wwwwwwwwwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0) {
    }

    static float[] Wwwwwwwwwwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0) {
    }

    static GLContextMgr Wwwwwwwwwwwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0) {
        return gLYUVSurface0.kZW;
    }

    static GLContextMgr Wwwwwwwwwwwwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0) {
    }

    static IDJIVideoDecoder Wwwwwwwwwwwwwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0) {
    }

    static Runnable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0) {
    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0) {
        return gLYUVSurface0.las;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0) {
        return gLYUVSurface0.maxSize;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0) {
        return gLYUVSurface0.interval;
    }

    static CacheContainer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0, int v) {
    }

    static SurfaceTexture Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0) {
    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Object object0, int v, int v1, int v2) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0, int v) {
    }

    static Bitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0, Bitmap bitmap0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0, Handler handler0) {
        gLYUVSurface0.lal = handler0;
        return handler0;
    }

    static ReadPixelSeperatlyTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0, ReadPixelSeperatlyTask gLYUVSurface$ReadPixelSeperatlyTask0) {
        gLYUVSurface0.laJ = gLYUVSurface$ReadPixelSeperatlyTask0;
        return gLYUVSurface$ReadPixelSeperatlyTask0;
    }

    static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0) {
    }

    static ByteBuffer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0, ByteBuffer byteBuffer0) {
        gLYUVSurface0.laA = byteBuffer0;
        return byteBuffer0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FrameBufferTexturePair frameBufferTexturePair0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0, FrameBufferTexturePair frameBufferTexturePair0) {
        gLYUVSurface0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(frameBufferTexturePair0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GLYUVSurface gLYUVSurface0, Runnable runnable0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0, int v, int v1, ReadPixelResultListener gLYUVSurface$ReadPixelResultListener0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, int v1, int v2) {
    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, BitmapCallback gLYUVSurface$BitmapCallback0) {

        class dji.midware.media.opengl.surface.GLYUVSurface.6 implements Runnable {
            final GLYUVSurface laQ;
            final int laR;
            final int laS;
            final BitmapCallback laT;

            dji.midware.media.opengl.surface.GLYUVSurface.6(int v, int v1, BitmapCallback gLYUVSurface$BitmapCallback0) {
                GLYUVSurface.this = gLYUVSurface0;
                this.laR = v;
                this.laS = v1;
                this.laT = gLYUVSurface$BitmapCallback0;
                super();
            }

            @Override
            public void run() {

                class dji.midware.media.opengl.surface.GLYUVSurface.6.1 implements Runnable {
                    final dji.midware.media.opengl.surface.GLYUVSurface.6 laU;

                    dji.midware.media.opengl.surface.GLYUVSurface.6.1(dji.midware.media.opengl.surface.GLYUVSurface.6 gLYUVSurface$60) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        }

    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType dataCameraGetPushStateInfo$CameraType0, int v, int v1, int v2, FrameFovType dJIDecodeServer$FrameFovType0) {
    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IDJIVideoDecoder iDJIVideoDecoder0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BitmapCallback gLYUVSurface$BitmapCallback0) {
    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1, int v2, int v3) {
    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1, int v2, int v3, boolean z, boolean z1) {

        class dji.midware.media.opengl.surface.GLYUVSurface.1 implements Handler.Callback {
            final GLYUVSurface laQ;

            dji.midware.media.opengl.surface.GLYUVSurface.1(GLYUVSurface gLYUVSurface0) {
            }

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
            }
        }


        class dji.midware.media.opengl.surface.GLYUVSurface.2 implements Runnable {
            final GLYUVSurface laQ;

            dji.midware.media.opengl.surface.GLYUVSurface.2(GLYUVSurface gLYUVSurface0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void bj() {
    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public void cV(int v, int v1) {
    }

    public void cW(int v, int v1) {
        if(this.law != v || this.lax != v1) {
            this.law = v;
            this.lax = v1;
            if(this.kZM) {
                FrameBufferTexturePair[] arr_frameBufferTexturePair = this.lau;
                for(int v2 = 0; v2 < arr_frameBufferTexturePair.length; ++v2) {
                    FrameBufferTexturePair frameBufferTexturePair0 = arr_frameBufferTexturePair[v2];
                    frameBufferTexturePair0.destroy();
                    frameBufferTexturePair0.Kkkkkkkkkkkkk(this.law, this.lax);
                }
                this.laG.destroy();
                this.laG.Kkkkkkkkkkkkk(this.law, this.lax);
            }
            FrameBufferTexturePair frameBufferTexturePair1 = this.laM;
            if(frameBufferTexturePair1 != null) {
                frameBufferTexturePair1.destroy();
                this.laM = null;
            }
            FrameBufferTexturePair frameBufferTexturePair2 = this.laN;
            if(frameBufferTexturePair2 != null) {
                frameBufferTexturePair2.destroy();
                this.laN = null;
            }
        }
    }

    // String Decryptor: 1 succeeded, 0 failed
    static int dDA() {
        return GLYUVSurface.laL;
    }

    public boolean dDi() {
    }

    private SurfaceTexture dDj() {
    }

    public void dDk() {
    }

    private void dDl() {
    }

    private void dDm() {
    }

    private void dDn() {
    }

    private FrameBufferTexturePair dDo() {
    }

    private void dDp() {
    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public void dDq() {

        class dji.midware.media.opengl.surface.GLYUVSurface.4 implements Runnable {
            final GLYUVSurface laQ;

            dji.midware.media.opengl.surface.GLYUVSurface.4(GLYUVSurface gLYUVSurface0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public void dDr() {

        class dji.midware.media.opengl.surface.GLYUVSurface.5 implements Runnable {
            final GLYUVSurface laQ;

            dji.midware.media.opengl.surface.GLYUVSurface.5() {
                GLYUVSurface.this = gLYUVSurface0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    private void dDs() {
    }

    private FrameBufferTexturePair dDt() {
        if(this.laG == null) {
            this.laG = new FrameBufferTexturePair(this.law, this.lax);
        }
        if(this.laG.kXY < 0) {
            this.laG.Kkkkkkkkkkkkk(this.law, this.lax);
        }
        return this.laG;
    }

    private void dDu() {
        ReadPixelSeperatlyTask gLYUVSurface$ReadPixelSeperatlyTask0 = this.laJ;
        if(gLYUVSurface$ReadPixelSeperatlyTask0 != null) {
            gLYUVSurface$ReadPixelSeperatlyTask0.run();
        }
    }

    private void dDv() {
    }

    private void dDw() {
    }

    private FrameBufferTexturePair dDx() {
    }

    private FrameBufferTexturePair dDy() {
    }

    private boolean dDz() {
    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public void destroy() {

        class dji.midware.media.opengl.surface.GLYUVSurface.7 implements Runnable {
            final GLYUVSurface laQ;
            final CountDownLatch laV;

            dji.midware.media.opengl.surface.GLYUVSurface.7(GLYUVSurface gLYUVSurface0, CountDownLatch countDownLatch0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public void dn(float f) {
    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public void fh(Object object0) {
    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public Surface getInputSurface() {
    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public long getLastExtraDrawTime(String s) {
    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public boolean getPeakFocusEnable() {
    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public float getPeakFocusThreshold() {
    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public byte[] getRgbaData(int v, int v1) {
    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public int getSecondaryOutputInterval(String s) {
        ExtraSurfaceInfo gLContextMgr$ExtraSurfaceInfo0 = this.kZW.zn(s);
        return gLContextMgr$ExtraSurfaceInfo0 == null ? -1 : gLContextMgr$ExtraSurfaceInfo0.kXG;
    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public byte[] getYuvData(int v, int v1) {
    }

    @Override  // android.graphics.SurfaceTexture$OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture0) {
    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public void setPeakFocusEnable(boolean z) {
    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public void setPeakFocusThreshold(float f) {
    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public void setSecondaryOutputInterval(String s, int v) {
        ExtraSurfaceInfo gLContextMgr$ExtraSurfaceInfo0 = this.kZW.zn(s);
        if(gLContextMgr$ExtraSurfaceInfo0 != null) {
            gLContextMgr$ExtraSurfaceInfo0.kXG = v;
        }
    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public void setSecondaryOutputSurface(String s, Object object0, int v, int v1, int v2, int v3) {
    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public void uQ(boolean z) {
        if(this.kZP != z) {
            this.kZP = z;
            this.lar = true;
            DJIEventBusUtil.getDefault().post((z ? DlogRenderEvent.Open : DlogRenderEvent.Close));
        }
    }

    private void uR(boolean z) {
    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public void uS(boolean z) {
    }

    private void updateTexImage() {
    }

    @Override  // dji.midware.media.opengl.surface.SurfaceInterface
    public int zs(String s) {
    }

    class dji.midware.media.opengl.surface.GLYUVSurface.3 implements Runnable {
        final GLYUVSurface laQ;

        dji.midware.media.opengl.surface.GLYUVSurface.3(GLYUVSurface gLYUVSurface0) {
        }

        @Override
        public void run() {
        }
    }

}

