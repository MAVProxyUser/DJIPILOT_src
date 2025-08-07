package dji.midware.media.record;

import android.media.MediaCodec.BufferInfo;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.media.DJIVideoHardwareEncoder;
import dji.midware.media.DJIVideoUtil;
import dji.midware.media.muxer.DJIMuxerInterface;
import dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder.FullFrameTranscoderListener;
import dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder;
import java.nio.ByteBuffer;

public class RecorderFullFrame extends RecorderBase implements RecorderInterface, FullFrameTranscoderListener {
    private static final boolean DEBUG;
    public static String TAG;
    private long kMw;
    private boolean lcm;
    private DJIMuxerInterface lcn;
    private long lco;
    private ServiceManager lcs;
    private static RecorderFullFrame ldk;
    private long ldl;
    private long ldm;
    private long ldn;
    private DJIVideoHardwareEncoder ldo;

    static {
    }

    @Override  // dji.midware.media.record.RecorderBase
    protected String dCQ() {
        return RecorderFullFrame.TAG;
    }

    private void dDW() {
    }

    private void dDX() {
    }

    @Override  // dji.midware.media.record.RecorderBase
    protected int[] dDY() {
        return FullFrameHardwareTranscoder.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lcs.dpM());
    }

    @Override  // dji.midware.media.record.RecorderBase
    protected void dEa() {
        if(!this.dEj()) {
            this.zt("start not cur recorder: " + this);
            return;
        }
        this.lcs = ServiceManager.getInstance();
        this.dEn();
        this.lcm = false;
        this.kWT = 0;
        this.dEm();
        this.dDW();
        this.dEk();
        FullFrameHardwareTranscoder.getInstance().setBitRate(((int)(RecorderManager.eLA * 10L)));
        FullFrameHardwareTranscoder.getInstance().RD(30);
        FullFrameHardwareTranscoder.getInstance().RE((DJIVideoUtil.dzn() == 60 ? 2 : 1));
        FullFrameHardwareTranscoder.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    @Override  // dji.midware.media.record.RecorderBase
    protected void dEb() {
    }

    public static void destroy() {
    }

    public static RecorderFullFrame getInstance() {
    }

    @Override  // dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder$FullFrameTranscoderListener
    public void onFrameInput(ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
    }

    @Override  // dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder$FullFrameTranscoderListener
    public void onFrameInput(byte[] arr_b, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
    }

    private void zt(String s) {
    }
}

