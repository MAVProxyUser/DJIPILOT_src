package dji.midware.media.record;

import android.media.MediaCodec.BufferInfo;
import android.util.Log;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.media.DJIVideoDecoder;
import dji.midware.media.DJIVideoHardwareEncoder.VideoHardwareEncoderListener;
import dji.midware.media.DJIVideoHardwareEncoder;
import dji.midware.media.MediaLogger;
import dji.midware.media.metadata.VideoMetadataManager;
import dji.midware.media.muxer.DJIMuxerInterface;
import java.io.File;
import java.nio.ByteBuffer;

public class RecorderSpeedAdjust extends RecorderBase implements VideoHardwareEncoderListener, RecorderInterface {
    private static final boolean DEBUG;
    public static String TAG;
    private DJIVideoDecoder decoder;
    private long kMw;
    private boolean lcm;
    private DJIMuxerInterface lcn;
    private long lco;
    private ServiceManager lcs;
    private long ldl;
    private long ldm;
    private long ldn;
    private DJIVideoHardwareEncoder ldo;
    private static RecorderSpeedAdjust leo;
    private static final int lep;
    private static final int leq;
    private static final int ler;
    private static final String les;
    private int let;

    static {
    }

    public void RC(int v) {
        this.let = v;
    }

    public void Rq(int v) {
    }

    @Override  // dji.midware.media.DJIVideoHardwareEncoder$VideoHardwareEncoderListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
    }

    @Override  // dji.midware.media.DJIVideoHardwareEncoder$VideoHardwareEncoderListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
    }

    @Override  // dji.midware.media.record.RecorderBase
    protected String dCQ() {
    }

    private void dDW() {
    }

    private void dDX() {
        try {
            if(this.lcn != null) {
                MediaCodec.BufferInfo mediaCodec$BufferInfo0 = new MediaCodec.BufferInfo();
                mediaCodec$BufferInfo0.set(0, 0, 0L, 4);
                this.lcn.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, ByteBuffer.allocate(10), mediaCodec$BufferInfo0, 1L);
                this.lcn.stop();
                this.lcn.release();
                this.lcn = null;
            }
            MediaLogger.z("RecorderSpeedAdjust", "muxer has been closed");
        }
        catch(Exception unused_ex) {
            MediaLogger.z("RecorderSpeedAdjust", "error when closing muxer. possibly because the beginning frames are filtered");
        }
        if(this.kWT >= 30) {
            String s = VideoMetadataManager.dBQ() + this.lcV + ".mp4";
            File file0 = new File(s);
            if(file0.exists()) {
                this.zt("end record " + this.dDZ() + ", frameNum=" + this.kWT + " mp4Size=" + ((float)file0.length()) / 1024.0f / 1024.0f + "MB");
                this.zv(s);
            }
            else {
                this.zt("end record frameNum=" + this.kWT + ", mp4 not exist");
            }
        }
        else {
            Log.i("Transcoder_Internal", "need to delete the related file because it has fewer frames than the threshold");
            File file1 = new File(VideoMetadataManager.dBQ() + this.lcV + ".mp4");
            if(!file1.exists()) {
                this.zt("end record frameNum=" + this.kWT + ", no short file.");
            }
            else if(file1.delete()) {
                this.zt("end record frameNum=" + this.kWT + ", deleted short file successful");
                Log.i("Transcoder_Internal", "has deleted mp4 file");
            }
            else {
                this.zt("end record frameNum=" + this.kWT + ", deleted short file failed");
                Log.e("Transcoder_Internal", "failed to delete the short mp4 file");
            }
            File file2 = new File(VideoMetadataManager.dBQ() + this.lcV + ".h264");
            if(file2.exists()) {
                if(file2.delete()) {
                    Log.i("Transcoder_Internal", "has deleted h264 file");
                }
                else {
                    Log.e("Transcoder_Internal", "failed to delete the short h264 file");
                }
            }
            File file3 = new File(VideoMetadataManager.dBQ() + this.lcV + ".info");
            if(file3.exists()) {
                if(file3.delete()) {
                    Log.i("Transcoder_Internal", "has deleted the .info file");
                }
                else {
                    Log.e("Transcoder_Internal", "failed to delete the .info file");
                }
            }
        }
        this.dEi();
    }

    @Override  // dji.midware.media.record.RecorderBase
    protected int[] dDY() {
    }

    public int dEJ() {
        return this.let;
    }

    @Override  // dji.midware.media.record.RecorderBase
    protected void dEa() {
    }

    @Override  // dji.midware.media.record.RecorderBase
    protected void dEb() {
    }

    public static void destroy() {
        Class class0 = RecorderSpeedAdjust.class;
        synchronized(class0) {
            MediaLogger.yQ("RecorderSpeedAdjust will be destroyed asynchronously");
            if(RecorderSpeedAdjust.leo != null) {
                RecorderSpeedAdjust.leo.onDestroy();
                RecorderSpeedAdjust.leo = null;
            }
        }
    }

    public static RecorderSpeedAdjust getInstance() {
    }

    private void zt(String s) {
    }
}

