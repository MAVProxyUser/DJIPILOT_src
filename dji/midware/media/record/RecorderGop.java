package dji.midware.media.record;

import android.media.MediaCodec.BufferInfo;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.util.Log;
import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.media.DJIVideoUtil;
import dji.midware.media.MediaLogger;
import java.io.BufferedOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;

public class RecorderGop extends RecorderBase implements H264FrameListener, RecorderInterface {
    private static String TAG;
    private MediaMuxer kWO;
    private BufferedOutputStream kWR;
    private OutputStream kWS;
    private static RecorderGop ldp;
    private long ldq;
    private long ldr;
    private Object lds;
    private boolean ldt;
    private MediaCodec.BufferInfo ldu;
    private boolean ldv;
    private int ldw;
    boolean start;

    static {
    }

    private boolean Lll(byte[] arr_b) {
    }

    static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecorderGop recorderGop0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecorderGop recorderGop0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecorderGop recorderGop0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecorderGop recorderGop0, long v) {
        recorderGop0.ldq = v;
        return v;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecorderGop recorderGop0, boolean z) {
    }

    @Override  // dji.midware.media.record.H264FrameListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, long v1, boolean z) {
        try {
            if(this.lcQ == RecorderStatus.RECORDING) {
                boolean z1 = this.Lll(arr_b);
                if(!this.start) {
                    goto label_15;
                }
                if(!z1) {
                    ++this.ldw;
                    return;
                }
                this.lcR.Ro(this.ldw);
                this.lcS.dCv();
                this.start = false;
                MediaFormat mediaFormat0 = MediaFormat.createVideoFormat(DJIVideoUtil.kPS[0], 0x500, 720);
                mediaFormat0.setInteger("frame-rate", 30);
                mediaFormat0.setByteBuffer("csd-0", ByteBuffer.wrap(arr_b, 6, 38));
                mediaFormat0.setByteBuffer("csd-1", ByteBuffer.wrap(arr_b, 44, 8));
                this.kWO.addTrack(mediaFormat0);
                this.kWO.start();
                goto label_15;
            }
            return;
        }
        catch(Exception exception0) {
            goto label_36;
        }
        try {
        label_15:
            this.dEo();
            if((this.ldv) && this.kWR != null) {
                this.kWR.write(arr_b, 0, v);
                if(this.kWT > 0 && this.kWT % 15 == 0) {
                    this.kWR.flush();
                }
            }
            this.ldu.offset = 0;
            this.ldu.size = v;
            MediaCodec.BufferInfo mediaCodec$BufferInfo0 = this.ldu;
            mediaCodec$BufferInfo0.presentationTimeUs = (long)(((int)(((double)(this.kWT + 1)) * DJIVideoUtil.dAw() * 1000.0)));
            this.ldu.flags = 0;
            if(z1) {
                this.ldu.flags |= 2;
                this.ldu.flags |= 1;
            }
            this.kWO.writeSampleData(0, ByteBuffer.wrap(arr_b, 0, v), this.ldu);
            ++this.kWT;
            return;
        }
        catch(Exception exception1) {
        }
        try {
            Log.e(RecorderGop.TAG, "error when writing H264 frames to File");
            exception1.printStackTrace();
            return;
        }
        catch(Exception exception0) {
        }
    label_36:
        MediaLogger.Wwwwwwwwwwwwwwwww(exception0);
    }

    @Override  // dji.midware.media.record.RecorderBase
    protected String dCQ() {
    }

    private void dDW() {
    }

    private void dDX() {
    }

    @Override  // dji.midware.media.record.RecorderBase
    protected void dEa() {
    }

    @Override  // dji.midware.media.record.RecorderBase
    protected void dEb() {
    }

    public void dEt() {
    }

    public void dEu() {
    }

    private void dEv() {

        class dji.midware.media.record.RecorderGop.1 implements DJIDataCallBack {
            final RecorderGop ldx;

            dji.midware.media.record.RecorderGop.1(RecorderGop recorderGop0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public static void destroy() {
    }

    public static RecorderGop getInstance() {
    }
}

