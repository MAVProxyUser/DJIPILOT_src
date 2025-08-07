package dji.midware.media.muxer;

import android.media.MediaCodec.BufferInfo;
import android.media.MediaFormat;
import android.util.Log;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

public class EmptyMuxer implements DJIMuxerInterface {
    private static final String TAG;
    private static final int kWQ;
    private BufferedOutputStream kWR;
    private OutputStream kWS;
    private int kWT;

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, long v1) {
    }

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public int addTrack(MediaFormat mediaFormat0) {
    }

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public int dCB() {
    }

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public void release() {
    }

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public void start() {
    }

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public void stop() {
    }

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public void wp(String s) throws IOException {
        this.kWT = 0;
        this.kWS = new FileOutputStream(s);
        OutputStream outputStream0 = this.kWS;
        if(outputStream0 != null) {
            this.kWR = new BufferedOutputStream(outputStream0);
            Log.i("EmptyMuxer", "An H264 File has been opened");
            return;
        }
        Log.e("EmptyMuxer", "error in creating H264 File");
    }
}

