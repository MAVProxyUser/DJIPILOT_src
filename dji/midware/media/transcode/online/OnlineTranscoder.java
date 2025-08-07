package dji.midware.media.transcode.online;

import android.media.MediaCodec.BufferInfo;
import android.util.Log;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.link.DJILinkDaemonService;
import dji.midware.media.DJIVideoDecoder;
import dji.midware.media.DJIVideoUtil;
import dji.midware.media.MediaLogger;
import dji.midware.media.record.H264FrameListener;
import dji.midware.util.save.StreamDataObserver.ObservingContext;
import dji.midware.util.save.StreamDataObserver.ObservingPoint;
import dji.midware.util.save.StreamDataObserver;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.Locale;

public class OnlineTranscoder implements H264FrameListener, DecoderTranscodeListener, Runnable {
    public interface OnlineTranscoderListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer arg1, MediaCodec.BufferInfo arg2, int arg3, int arg4, int arg5);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class OnlineTranscoderStatus extends Enum {
        public static final enum OnlineTranscoderStatus STANDBY;
        public static final enum OnlineTranscoderStatus TRANSCODING;
        private static final OnlineTranscoderStatus[] lge;

        static {
        }

        private OnlineTranscoderStatus(String s, int v) {
        }

        public static OnlineTranscoderStatus valueOf(String s) {
        }

        public static OnlineTranscoderStatus[] values() {
        }
    }

    public static boolean DEBUG;
    private boolean bks;
    private LinkedList kPG;
    private BufferedOutputStream kWR;
    private OutputStream kWS;
    private int kWT;
    DJILinkDaemonService kfq;
    private MediaCodec.BufferInfo ldu;
    int ldw;
    public static String lfL;
    public static String lfM;
    public static String lfN;
    public static String lfO;
    private static boolean lfP;
    private static boolean lfQ;
    private static OnlineTranscoder lfR;
    private IFrameMaker lfS;
    boolean lfT;
    private FrameBuffer lfU;
    private FrameBuffer lfV;
    boolean lfW;
    Object lfX;
    private Thread lfY;
    private long lfZ;
    private OnlineTranscoderStatus lga;
    private int lgb;
    private int lgc;
    private ProductType lgd;
    private Object listenerSync;

    static {
    }

    @Override  // dji.midware.media.transcode.online.DecoderTranscodeListener
    public void RH(int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Frame frame0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Frame frame0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0, int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0) throws IOException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnlineTranscoderListener onlineTranscoder$OnlineTranscoderListener0) {
    }

    @Override  // dji.midware.media.transcode.online.DecoderTranscodeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Frame frame0) {
        if(!this.bks) {
            if(frame0 != null) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(frame0);
            }
            return;
        }
        if(frame0 == null) {
            if(DJIVideoUtil.uF(OnlineTranscoder.DEBUG)) {
                Log.e("Transcoder_Decoder", "error: feed a null raw frame");
            }
            return;
        }
        if(DJIVideoUtil.uF(OnlineTranscoder.DEBUG)) {
            Log.i("Transcoder_Decoder", "receive a frame from decoder with pts=" + frame0.getIndex());
        }
        try {
            this.lfV.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(frame0);
        }
        catch(Exception exception0) {
            Log.e("Transcoder_Decoder", MediaLogger.Wwwwwwwwwwwwwwww(exception0));
        }
        Object object0 = this.lfX;
        synchronized(object0) {
            this.lfX.notify();
            return;
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnlineTranscoderListener onlineTranscoder$OnlineTranscoderListener0) {
    }

    @Override  // dji.midware.media.record.H264FrameListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, long v1, boolean z) {
        if(!this.bks) {
            return;
        }
        long v2 = 1L;
        StreamDataObserver streamDataObserver0 = StreamDataObserver.getInstance(ObservingPoint.OnlineTranscoderFrameInput).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservingContext.FrameRate, 1L).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservingContext.ByteRate, ((long)v));
        ObservingContext streamDataObserver$ObservingContext0 = ObservingContext.KeyframeNum;
        if(!z) {
            v2 = 0L;
        }
        streamDataObserver0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(streamDataObserver$ObservingContext0, v2);
        try {
            DJIVideoDecoder dJIVideoDecoder0 = ServiceManager.getInstance().dpM();
            if(dJIVideoDecoder0 == null) {
                return;
            }
            if((z) && !this.isGDR()) {
                Frame frame0 = this.lfU.dFt();
                if(frame0 == null) {
                    if(DJIVideoUtil.uF(OnlineTranscoder.DEBUG)) {
                        Log.i(OnlineTranscoder.lfM, "notKeyFrame h264 frame pool is empty");
                    }
                    return;
                }
                frame0.dFr().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer.wrap(arr_b, 0, v));
                frame0.aq(v1);
                frame0.uX(true);
                this.lfU.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(frame0);
                return;
            }
            Frame frame1 = this.lfU.dFt();
            if(frame1 == null) {
                if(DJIVideoUtil.uF(OnlineTranscoder.DEBUG)) {
                    Log.i(OnlineTranscoder.lfM, "notKeyFrame h264 frame pool is empty");
                }
                return;
            }
            frame1.dFr().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer.wrap(arr_b, 0, v));
            frame1.aq(v1);
            frame1.uX(false);
            this.lfU.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(frame1);
        }
        catch(Exception exception0) {
            Log.e(OnlineTranscoder.lfM, MediaLogger.Wwwwwwwwwwwwwwww(exception0));
        }
    }

    @Override  // dji.midware.media.transcode.online.DecoderTranscodeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, byte[] arr_b1, int v1, byte[] arr_b2, int v2) {
    }

    @Override  // dji.midware.media.transcode.online.DecoderTranscodeListener
    public boolean ap(long v) {
    }

    private boolean ar(long v) {
        boolean z;
        int v1 = DJIVideoUtil.ai(v);
        int v2 = DJIVideoUtil.ah(v);
        long v3 = DJIVideoUtil.ag(v);
        if(v1 != 0) {
            z = false;
        }
        else if(this.lfW) {
            z = true;
        }
        else {
            z = ((long)v2) - this.lfZ >= 0x1FL;
        }
        if(DJIVideoUtil.uF(OnlineTranscoder.DEBUG)) {
            Log.i("needWaitIFrame", "Thread " + Thread.currentThread().getName() + String.format(Locale.US, " queries needWaitIFrame com_pts=%s, frame_index=%d frame_num=%d, org_pts=%d, re=%b", Long.toHexString(v), v2, v1, v3, Boolean.valueOf(z)));
        }
        return z;
    }

    private void atm() {
    }

    public void dEt() {
    }

    public void dEu() {
    }

    private Frame dFA() {
    }

    @Override  // dji.midware.media.transcode.online.DecoderTranscodeListener
    public Frame dFq() {
    }

    private Frame dFt() {
    }

    private void dFx() {
    }

    private void dFy() {
    }

    private void dFz() {
        Log.i("Transcoder_Internal", "OnlineTranscoder service is being stopped");
        this.dEu();
        Log.i("Transcoder_Internal", "OnlineTranscoder has detached from upstream");
        this.bks = false;
        try {
            this.lfY.join();
        }
        catch(InterruptedException interruptedException0) {
            interruptedException0.printStackTrace();
        }
        Log.i("Transcoder_Internal", "Transcoding thread has ended");
        this.dFy();
        this.lfS.bjJ();
        this.lfU.bjJ();
        this.lfV.bjJ();
        Log.i("Transcoder_Internal", "OnlineTranscoder service has stopped");
    }

    @Override  // dji.midware.media.transcode.online.DecoderTranscodeListener
    public void da(int v, int v1) {
    }

    public void destroy() {
        this.lfS.bjJ();
    }

    public static OnlineTranscoder getInstance() {
    }

    private boolean isGDR() {
    }

    @Override
    public void run() {
    }

    class dji.midware.media.transcode.online.OnlineTranscoder.1 {
        static final int[] lfD;

        static {
        }
    }

}

