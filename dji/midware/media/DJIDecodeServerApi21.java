package dji.midware.media;

import android.media.MediaCodec.BufferInfo;
import android.media.MediaCodec.Callback;
import android.media.MediaCodec.CodecException;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Looper;
import android.os.Message;
import java.util.Queue;

public class DJIDecodeServerApi21 extends DJIDecodeServer {
    private static final String TAG;
    private static final int kOH;
    private static final int kOI;
    private static final int kOJ;
    private static final int kOK;
    private static final int kOL;
    private Queue kOM;
    private MediaCodec.Callback kON;

    public DJIDecodeServerApi21(Looper looper0, DJIVideoDecoder dJIVideoDecoder0) {
    }

    @Override  // dji.midware.media.DJIDecodeServer
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputFrame dJIDecodeServer$InputFrame0) {
    }

    @Override  // dji.midware.media.DJIDecodeServer
    protected void dAb() {
    }

    @Override  // dji.midware.media.DJIDecodeServer
    protected void dzU() {
    }

    @Override  // dji.midware.media.DJIDecodeServer
    protected void dzV() {
    }

    @Override  // dji.midware.media.DJIDecodeServer
    protected void dzW() {
    }

    @Override  // dji.midware.media.DJIDecodeServer
    public void handleMessage(Message message0) {
    }

    @Override  // dji.midware.media.DJIDecodeServer
    void releaseDecoder() {
    }

    class dji.midware.media.DJIDecodeServerApi21.1 extends MediaCodec.Callback {
        final DJIDecodeServerApi21 kOO;

        dji.midware.media.DJIDecodeServerApi21.1() {
            DJIDecodeServerApi21.this = dJIDecodeServerApi210;
            super();
        }

        @Override  // android.media.MediaCodec$Callback
        public void onError(MediaCodec mediaCodec0, MediaCodec.CodecException mediaCodec$CodecException0) {
        }

        @Override  // android.media.MediaCodec$Callback
        public void onInputBufferAvailable(MediaCodec mediaCodec0, int v) {
        }

        @Override  // android.media.MediaCodec$Callback
        public void onOutputBufferAvailable(MediaCodec mediaCodec0, int v, MediaCodec.BufferInfo mediaCodec$BufferInfo0) {
        }

        @Override  // android.media.MediaCodec$Callback
        public void onOutputFormatChanged(MediaCodec mediaCodec0, MediaFormat mediaFormat0) {
            dji.midware.media.DJIDecodeServerApi21.1.1 dJIDecodeServerApi21$1$10 = new Runnable() {
                final dji.midware.media.DJIDecodeServerApi21.1 kOP;

                @Override
                public void run() {
                }
            };
            DJIDecodeServerApi21.this.post(dJIDecodeServerApi21$1$10);
        }
    }

}

