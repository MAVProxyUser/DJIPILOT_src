package dji.midware.media.muxer;

import android.media.MediaCodec.BufferInfo;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import java.io.IOException;
import java.nio.ByteBuffer;

public class AndroidMuxer implements DJIMuxerInterface {
    private static final String TAG;
    private MediaMuxer kWO;
    private int kWP;

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, long v1) {
    }

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public int addTrack(MediaFormat mediaFormat0) {
    }

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public int dCB() {
        return this.kWP;
    }

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public void release() {
        this.kWO.release();
    }

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public void start() {
    }

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public void stop() {
    }

    @Override  // dji.midware.media.muxer.DJIMuxerInterface
    public void wp(String s) throws IOException {
        this.kWO = new MediaMuxer(s, 0);
    }
}

