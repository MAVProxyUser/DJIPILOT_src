package dji.midware.media;

import android.media.MediaCodec.BufferInfo;
import android.os.Looper;
import java.nio.ByteBuffer;

public class DJIDecodeServerApi16 extends DJIDecodeServer {
    private static final String TAG;
    private ByteBuffer[] inputBuffers;
    private String kOF;
    private StringBuffer kOG;
    private ByteBuffer[] outputBuffers;

    public DJIDecodeServerApi16(Looper looper0, DJIVideoDecoder dJIVideoDecoder0) {
        super(looper0, dJIVideoDecoder0);
        this.kOF = "Decoder output outputBufferIndex = ";
        this.kOG = new StringBuffer(this.kOF);
    }

    @Override  // dji.midware.media.DJIDecodeServer
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, MediaCodec.BufferInfo mediaCodec$BufferInfo0) throws Exception {
        if(v == -3) {
            this.dAk();
            return;
        }
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, mediaCodec$BufferInfo0);
    }

    @Override  // dji.midware.media.DJIDecodeServer
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputFrame dJIDecodeServer$InputFrame0) {
    }

    protected void dAi() throws Exception {
    }

    protected void dAj() throws Exception {
    }

    private void dAk() {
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
}

