package dji.midware.media;

import android.media.MediaCodec.BufferInfo;
import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.Comparator;
import java.util.List;

public class DJIVideoHardwareEncoder {
    class RawFrame {
        private long cLS;
        private byte[] data;
        final DJIVideoHardwareEncoder kPt;

        public RawFrame(DJIVideoHardwareEncoder dJIVideoHardwareEncoder0, byte[] arr_b) {
        }

        public long aaf() {
        }

        public byte[] getData() {
            return this.data;
        }
    }

    public interface VideoHardwareEncoderListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer arg1, MediaCodec.BufferInfo arg2, int arg3, int arg4, boolean arg5);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arg1, MediaCodec.BufferInfo arg2, int arg3, int arg4, boolean arg5);
    }

    private static final boolean DEBUG;
    private static final String TAG;
    public int height;
    private ByteBuffer[] inputBuffers;
    private List jOt;
    private MediaCodec.BufferInfo jkQ;
    private static final String kPb;
    private static final int kPc;
    private static final int kPd;
    private static final int kPe;
    private boolean kPf;
    private Surface kPg;
    public byte[] kPh;
    public byte[] kPi;
    private boolean kPj;
    private int kPk;
    private int kPl;
    private int kPm;
    private Object kPn;
    private List kPo;
    private MediaCodec kPp;
    private HandlerThread kPq;
    private Handler kPr;
    TreeSetPool kPs;
    private ByteBuffer[] outputBuffers;
    public int width;

    public void Illlllllllllllll(int v, int v1, int v2) {
    }

    private static int Oooooo(byte[] arr_b) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3, int v4) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVideoHardwareEncoder dJIVideoHardwareEncoder0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVideoHardwareEncoder dJIVideoHardwareEncoder0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVideoHardwareEncoder dJIVideoHardwareEncoder0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVideoHardwareEncoder dJIVideoHardwareEncoder0) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, byte[] arr_b1) {
        if(arr_b == null) {
            return arr_b1;
        }
        if(arr_b1 == null) {
            return arr_b;
        }
        byte[] arr_b2 = new byte[arr_b.length + arr_b1.length];
        System.arraycopy(arr_b, 0, arr_b2, 0, arr_b.length);
        System.arraycopy(arr_b1, 0, arr_b2, arr_b.length, arr_b1.length);
        return arr_b2;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoHardwareEncoderListener dJIVideoHardwareEncoder$VideoHardwareEncoderListener0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVideoHardwareEncoder dJIVideoHardwareEncoder0) throws IllegalStateException {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVideoHardwareEncoder dJIVideoHardwareEncoder0, ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVideoHardwareEncoder dJIVideoHardwareEncoder0, byte[] arr_b, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0) {

        class dji.midware.media.DJIVideoHardwareEncoder.3 implements Runnable {
            final DJIVideoHardwareEncoder kPt;
            final boolean kPv;
            final byte[] kPw;
            final ByteBuffer kPx;
            final MediaCodec.BufferInfo kPy;

            dji.midware.media.DJIVideoHardwareEncoder.3(boolean z, byte[] arr_b, ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0) {
                DJIVideoHardwareEncoder.this = dJIVideoHardwareEncoder0;
                this.kPv = z;
                this.kPw = arr_b;
                this.kPx = byteBuffer0;
                this.kPy = mediaCodec$BufferInfo0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoHardwareEncoderListener dJIVideoHardwareEncoder$VideoHardwareEncoderListener0) {
    }

    public void cM(int v, int v1) {
    }

    private void dAk() {
        this.outputBuffers = this.kPp.getOutputBuffers();
    }

    public boolean dAm() {
    }

    private void dAn() {

        class dji.midware.media.DJIVideoHardwareEncoder.1 extends Handler {
            final DJIVideoHardwareEncoder kPt;

            dji.midware.media.DJIVideoHardwareEncoder.1(DJIVideoHardwareEncoder dJIVideoHardwareEncoder0, Looper looper0) {
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {

                class dji.midware.media.DJIVideoHardwareEncoder.1.1 implements Runnable {
                    final dji.midware.media.DJIVideoHardwareEncoder.1 kPu;

                    dji.midware.media.DJIVideoHardwareEncoder.1.1() {
                        dji.midware.media.DJIVideoHardwareEncoder.1.this = dJIVideoHardwareEncoder$10;
                        super();
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        }

    }

    private void dAo() {
    }

    public boolean dAp() {
        return this.kPr != null && (this.kPq != null && (this.kPq.isAlive()));
    }

    private void dAq() throws IllegalStateException {
    }

    private void dAr() {
        Object object0 = this.kPn;
        synchronized(object0) {
            if(this.kPp == null) {
                return;
            }
            try {
                this.kPp.flush();
                this.kPp.release();
                goto label_23;
            }
            catch(IllegalStateException illegalStateException0) {
            }
            catch(Throwable throwable1) {
                goto label_17;
            }
            try {
                illegalStateException0.printStackTrace();
            }
            catch(Throwable throwable1) {
                goto label_17;
            }
            this.kPp = null;
            this.kPf = false;
            if(this.kPg != null) {
                this.kPg.release();
                this.kPg = null;
                return;
            label_17:
                this.kPp = null;
                this.kPf = false;
                if(this.kPg != null) {
                    this.kPg.release();
                    this.kPg = null;
                }
                throw throwable1;
            label_23:
                this.kPp = null;
                this.kPf = false;
                if(this.kPg != null) {
                    this.kPg.release();
                    this.kPg = null;
                }
            }
            return;
        }
    }

    private void dzY() {
    }

    public Surface getInputSurface() {
    }

    private void logd(String s) {
    }

    public void pause() {
    }

    public void resume() {
    }

    public void stop() {
    }

    class dji.midware.media.DJIVideoHardwareEncoder.2 implements Comparator {
        final DJIVideoHardwareEncoder kPt;

        dji.midware.media.DJIVideoHardwareEncoder.2() {
            DJIVideoHardwareEncoder.this = dJIVideoHardwareEncoder0;
            super();
        }

        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0, ByteBuffer byteBuffer1) {
        }

        @Override
        public int compare(Object object0, Object object1) {
        }
    }

}

