package dji.midware.media.transcode.offline;

import android.media.MediaCodec.BufferInfo;
import android.media.MediaCodec;
import android.media.MediaFormat;
import dji.midware.media.MediaLogger;
import dji.midware.media.record.H264FrameListener;
import java.nio.ByteBuffer;

public class OfflineDecoder implements H264FrameListener {
    public class DecoderOutputMonitor extends Thread {
        final OfflineDecoder lfi;

        protected DecoderOutputMonitor(OfflineDecoder offlineDecoder0) {
        }

        @Override
        public void run() {
        }
    }

    private static String TAG;
    int height;
    public MediaCodec kME;
    private boolean leK;
    int leM;
    int leN;
    int leO;
    private int leP;
    private EncoderMuxer lfc;
    MediaFormat lfd;
    private MediaCodec.BufferInfo lfe;
    private ByteBuffer lff;
    DecoderOutputMonitor lfg;
    boolean lfh;
    int width;

    static {
    }

    private void Kkkkkkkkkkkkk(byte[] arr_b, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EncoderMuxer encoderMuxer0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineDecoder offlineDecoder0) throws Exception {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineDecoder offlineDecoder0) {
        return offlineDecoder0.leK;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaCodec mediaCodec0, int v, int v1, int v2) {
    }

    @Override  // dji.midware.media.record.H264FrameListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, long v1, boolean z) {
    }

    static String access$000() {
    }

    private void dAi() throws Exception {
    }

    public boolean dEW() {
        this.leK = false;
        try {
            this.lfg.join();
            return true;
        }
        catch(InterruptedException interruptedException0) {
            MediaLogger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OfflineDecoder.TAG, interruptedException0);
            return false;
        }
    }

    public void dFb() {
    }

    private void initDecoder() {
    }
}

