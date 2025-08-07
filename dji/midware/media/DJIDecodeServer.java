package dji.midware.media;

import android.media.MediaCodec.BufferInfo;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build.VERSION;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.Surface;
import androidx.core.util.Pools.SynchronizedPool;
import dji.log.DJILog;
import dji.log.DJILogHelper;
import dji.midware.data.manager.Dpad.DJISysPropManager;
import dji.midware.data.manager.Dpad.DpadProductManager;
import dji.midware.liveview.CodecFormat;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;
import dji.midware.util.DebugFlag;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class DJIDecodeServer extends Handler {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FrameFovType extends Enum {
        public static final enum FrameFovType Narrow;
        public static final enum FrameFovType NoGdc;
        public static final enum FrameFovType Unknown;
        public static final enum FrameFovType Wide;
        private static volatile FrameFovType[] kOm;
        private static final FrameFovType[] kOn;
        private int value;

        static {
        }

        private FrameFovType(String s, int v, int v1) {
        }

        public static FrameFovType find(int v) {
            if(FrameFovType.kOm == null) {
                FrameFovType.kOm = FrameFovType.values();
            }
            FrameFovType[] arr_dJIDecodeServer$FrameFovType = FrameFovType.kOm;
            for(int v1 = 0; v1 < arr_dJIDecodeServer$FrameFovType.length; ++v1) {
                FrameFovType dJIDecodeServer$FrameFovType0 = arr_dJIDecodeServer$FrameFovType[v1];
                if(dJIDecodeServer$FrameFovType0.value == v) {
                    return dJIDecodeServer$FrameFovType0;
                }
            }
            return FrameFovType.Unknown;
        }

        public int getValue() {
            return this.value;
        }

        public static FrameFovType valueOf(String s) {
        }

        public static FrameFovType[] values() {
        }
    }

    static class InputFrame {
        protected byte[] dpx;
        protected int frameNum;
        protected int height;
        private static final SynchronizedPool kHp;
        public int kOA;
        public int kOB;
        public long kOC;
        public boolean kOD;
        public boolean kOE;
        protected long kOo;
        protected long kOp;
        protected long kOq;
        protected long kOr;
        protected boolean kOs;
        protected long kOt;
        private int kOu;
        private int kOv;
        private int kOw;
        private int kOx;
        public FrameFovType kOy;
        public int kOz;
        protected int size;
        public int timeStamp;
        protected int width;

        static {
            InputFrame.kHp = new SynchronizedPool(0x20);
        }

        private InputFrame(byte[] arr_b, int v, long v1, long v2, boolean z, int v3, long v4, int v5, int v6, int v7, int v8, int v9, int v10) {
        }

        public static InputFrame Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, long v1, long v2, boolean z, int v3, long v4, int v5, int v6, int v7, int v8, int v9, int v10) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, long v1, long v2, boolean z, int v3, long v4, int v5, int v6, int v7, int v8, int v9, int v10) {
        }

        public long dAf() {
        }

        public long dAg() {
        }

        public long dAh() {
        }

        public void recycle() {
        }
    }

    protected static final boolean DEBUG;
    private static final String TAG;
    protected MediaCodec codec;
    private int count;
    protected DJIVideoDecoder decoder;
    static final int gVF;
    MediaCodec.BufferInfo jkQ;
    private static final int kNA;
    protected static final int kNB;
    protected static final int kNC;
    protected static final int kND;
    public static final int kNE;
    public static final int kNF;
    protected BlockingQueue kNG;
    protected final BlockingQueue kNH;
    protected boolean kNI;
    protected boolean kNJ;
    boolean kNK;
    private boolean kNL;
    private int kNM;
    protected int kNN;
    protected static final int kNO;
    protected int kNP;
    protected AtomicInteger kNQ;
    protected boolean kNR;
    protected FileOutputStream kNS;
    private boolean kNT;
    private AvgCalculator kNU;
    long kNV;
    int kNW;
    LinkedList kNX;
    protected long kNY;
    private long kNZ;
    static final int kNu;
    static final int kNv;
    static final int kNw;
    static final int kNx;
    static final int kNy;
    protected static final int kNz;
    private long kOa;
    private long kOb;
    private long kOc;
    private static final int kOd;
    private static final int kOe;
    private long kOf;
    private long kOg;
    private static final int kOh;
    private int kOi;
    private int kOj;
    private boolean kOk;
    private long kOl;
    private long lastT;

    public DJIDecodeServer(Looper looper0, DJIVideoDecoder dJIVideoDecoder0) {
        super(looper0);
        this.kNG = new LinkedBlockingQueue(15);
        this.kNH = new LinkedBlockingQueue(15);
        this.codec = null;
        this.kNI = false;
        this.kNJ = false;
        this.kNK = false;
        this.kNL = false;
        this.kNM = 0;
        this.kNN = 20;
        this.kNP = 0;
        this.kNQ = new AtomicInteger(0);
        this.kNR = false;
        this.kNT = false;
        this.jkQ = new MediaCodec.BufferInfo();
        this.kNX = new LinkedList();
        this.kNY = System.currentTimeMillis();
        this.kNZ = -1L;
        this.kOa = -1L;
        this.kOb = -1L;
        this.kOc = -1L;
        this.kOf = -1L;
        this.kOg = -1L;
        this.lastT = 0L;
        this.count = 0;
        this.kOk = false;
        this.kOl = -1L;
        this.decoder = dJIVideoDecoder0;
        this.kNU = new AvgCalculator(20.0, 70.0, 30);
    }

    protected void Kkkkkkkkkkkkkkkkkkkkkkk(boolean z, boolean z1) {
        int v;
        Surface surface0;
        if(DJIVideoDecoder.TEST_RESTART_MECHANISM) {
            this.kNQ.addAndGet(1);
            MediaLogger.yQ(("\n ... time_initialized = " + this.kNQ + "\n "));
        }
        DJIVideoDecoder.log2File("init codec!");
        this.kOl = System.currentTimeMillis();
        this.decoder.getRenderManagerReadLock().lock();
        if(this.decoder.getRenderManager() == null) {
            try {
                DJILogHelper.getInstance().LOGE("DJIDecodeServer", "call initVideoDecoder with renderManager==null");
            }
            catch(Throwable throwable0) {
                this.decoder.getRenderManagerReadLock().unlock();
                throw throwable0;
            }
            this.decoder.getRenderManagerReadLock().unlock();
            return;
        }
        try {
            surface0 = this.decoder.getRenderManager().getInputSurface();
        }
        catch(Throwable throwable0) {
            this.decoder.getRenderManagerReadLock().unlock();
            throw throwable0;
        }
        this.decoder.getRenderManagerReadLock().unlock();
        this.kOk = true;
        if(this.codec != null) {
            this.releaseDecoder();
        }
        this.kNJ = false;
        this.kNK = false;
        this.kOf = -1L;
        CodecFormat codecFormat0 = this.decoder.getCodecFormat();
        String s = codecFormat0 == CodecFormat.H265 ? DJIVideoUtil.kPS[2] : DJIVideoUtil.kPS[0];
        MediaFormat mediaFormat0 = MediaFormat.createVideoFormat(s, this.dAc(), this.dAd());
        if(surface0 == null) {
            mediaFormat0.setInteger("color-format", 19);
        }
        else {
            mediaFormat0.setInteger("color-format", 0x7F000789);
        }
        mediaFormat0.setInteger("flags", 2);
        if(Build.VERSION.SDK_INT < 21) {
            mediaFormat0.setInteger("color-format", 21);
        }
        try {
            if((DpadProductManager.getInstance().dpd()) && !DpadProductManager.getInstance().aDt()) {
                DJILog.logWriteE("DpadFpsManager", "initVideoDecoder, source = " + this.decoder, "DpadFpsManager");
                if(DJISysPropManager.getEnableGo4Fps()) {
                    if(this.decoder.getStreamSource() == VideoStreamSource.Camera) {
                        v = 1;
                        goto label_45;
                    }
                    if(this.decoder.getStreamSource() == VideoStreamSource.Fpv) {
                        v = 2;
                        goto label_45;
                    }
                    if(this.decoder.getStreamSource() != VideoStreamSource.SecondaryCamera) {
                        goto label_44;
                    }
                    v = 3;
                }
                else {
                label_44:
                    v = 0;
                }
            label_45:
                DJISysPropManager.setFpv(v);
            }
            this.codec = MediaCodecFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(codecFormat0, s);
            Log.e("VideoDecoder", "initVideoDecoder create format " + s + " " + this.decoder.getStreamSource());
            if(!DJIVideoDecoder.TEST_RESTART_MECHANISM || this.kNQ.get() % 3 != 0) {
                this.codec.configure(mediaFormat0, surface0, null, 0);
            }
            Log.e("VideoDecoder", "initVideoDecoder configure width : " + this.dAc() + " height : " + this.dAd());
            if(this.codec == null) {
                Log.e("VideoDecoder", "Can\'t find video info!");
                return;
            }
            this.dzU();
            this.codec.start();
            this.dzV();
            this.kNI = true;
            this.kOa = -1L;
            this.kOb = -1L;
            if(z) {
                this.removeMessages(1);
            }
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            Log.e("DJIDecodeServer", "start failed, do it again");
            this.codec = null;
        }
        this.kOk = false;
        this.kNZ = -1L;
        if(z1) {
            this.decoder.setErrorStatus(true);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputFrame dJIDecodeServer$InputFrame0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputFrame dJIDecodeServer$InputFrame0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, MediaCodec.BufferInfo mediaCodec$BufferInfo0) throws Exception {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputFrame dJIDecodeServer$InputFrame0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, MediaCodec.BufferInfo mediaCodec$BufferInfo0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputFrame dJIDecodeServer$InputFrame0) {
        return dJIDecodeServer$InputFrame0 == null ? false : dJIDecodeServer$InputFrame0.frameNum == 1;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, MediaCodec.BufferInfo mediaCodec$BufferInfo0) throws Exception {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaCodec mediaCodec0, byte[] arr_b, int v, int v1, int v2, long v3, int v4) {
    }

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputFrame arg1);

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputFrame dJIDecodeServer$InputFrame0, int v, ByteBuffer byteBuffer0) {
    }

    public InputFrame ad(long v) {
        while(!this.kNH.isEmpty()) {
            InputFrame dJIDecodeServer$InputFrame0 = (InputFrame)this.kNH.peek();
            if(dJIDecodeServer$InputFrame0 == null || dJIDecodeServer$InputFrame0.kOo > v) {
                return null;
            }
            InputFrame dJIDecodeServer$InputFrame1 = (InputFrame)this.kNH.poll();
            if(dJIDecodeServer$InputFrame1.kOo == v) {
                return dJIDecodeServer$InputFrame1;
            }
            dJIDecodeServer$InputFrame1.recycle();
        }
        return null;
    }

    public byte[] cK(int v, int v1) {
    }

    private boolean cL(int v, int v1) {
    }

    public boolean dAa() {
        return this.kOk;
    }

    protected void dAb() {
        this.Kkkkkkkkkkkkkkkkkkkkkkk(true, true);
    }

    private int dAc() {
    }

    private int dAd() {
    }

    public void dAe() {
    }

    protected abstract void dzU();

    protected abstract void dzV();

    protected abstract void dzW();

    protected void dzX() {
    }

    protected void dzY() {
    }

    private void dzZ() {
    }

    private void eW(String s) {
    }

    public double getFrameQueueinIntervalAvgValue() {
    }

    public long getLastFrameOutTime() {
    }

    public long getLastInitCodecOutputTime() {
    }

    @Override  // android.os.Handler
    public void handleMessage(Message message0) {
    }

    private boolean isNeedResetCodecWhenResolutionChanged() {
    }

    public void onStop() {
    }

    void releaseDecoder() {
        DJIVideoDecoder.log2File("release codec! ┌─────────────────────────────────────────────────────────────────────────────────────────────────\n│ dji.log.DJILog.getCurrentStack(Unknown Source)\n│ dji.midware.media.DJIDecodeServer.releaseDecoder(Unknown Source)\n└─────────────────────────────────────────────────────────────────────────────────────────────────");
        MediaLogger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false, "DJIDecodeServer", "releaseDecoder() start");
        DebugFlag.M("DJIDecodeServer", "releaseDecoder() start");
        MediaCodec mediaCodec0 = this.codec;
        if(mediaCodec0 != null) {
            try {
                mediaCodec0.flush();
            }
            catch(Exception exception0) {
                MediaLogger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("DJIDecodeServer", exception0);
            }
            try {
                this.codec.release();
            }
            catch(Exception exception1) {
                try {
                    exception1.printStackTrace();
                }
                catch(Throwable throwable0) {
                    this.codec = null;
                    throw throwable0;
                }
            }
            catch(Throwable throwable0) {
                this.codec = null;
                throw throwable0;
            }
            this.codec = null;
        }
        this.kNI = false;
        this.kNJ = false;
        this.kNK = false;
        this.dzX();
        DebugFlag.M("DJIDecodeServer", "releaseDecoder() end");
    }

    public void resetCodec() {
    }
}

