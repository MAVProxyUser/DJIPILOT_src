package dji.midware.media.record;

import android.media.MediaCodec.BufferInfo;
import android.media.MediaRecorder.OnErrorListener;
import android.media.MediaRecorder;
import android.util.Log;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.media.MediaLogger;
import dji.midware.media.metadata.VideoMetadataManager;
import dji.midware.media.muxer.DJIMuxerInterface;
import dji.midware.media.transcode.online.OnlineTranscoder.OnlineTranscoderListener;
import java.io.File;
import java.nio.ByteBuffer;

public class RecorderMp4 extends RecorderBase implements RecorderInterface, OnlineTranscoderListener {
    private static final boolean DEBUG;
    public static String TAG;
    private boolean lcm;
    private DJIMuxerInterface lcn;
    private long lco;
    private ServiceManager lcs;
    private long lcy;
    private static RecorderMp4 ldO;
    private static MediaRecorder ldP;

    static {
    }

    static MediaRecorder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaRecorder mediaRecorder0) {
    }

    @Override  // dji.midware.media.transcode.online.OnlineTranscoder$OnlineTranscoderListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, int v2) {
    }

    @Override  // dji.midware.media.record.RecorderBase
    protected String dCQ() {
        return RecorderMp4.TAG;
    }

    private void dDW() {
    }

    private void dDX() {
        if(this.lcT != null) {
            this.lcT.pause();
        }
        try {
            if(this.lcn != null) {
                MediaCodec.BufferInfo mediaCodec$BufferInfo0 = new MediaCodec.BufferInfo();
                mediaCodec$BufferInfo0.set(0, 0, 0L, 4);
                this.lcn.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, ByteBuffer.allocate(10), mediaCodec$BufferInfo0, 1L);
                this.lcn.stop();
                this.lcn.release();
                this.lcn = null;
            }
            MediaLogger.z("RecorderMp4", "muxer has been closed");
        }
        catch(Exception unused_ex) {
            MediaLogger.z("RecorderMp4", "error when closing muxer. possibly because the beginning frames are filtered");
        }
        if(this.lcT != null) {
            try {
                Thread.sleep(5L);
                this.lcT.resume();
                Thread.sleep(50L);
            }
            catch(InterruptedException interruptedException0) {
                Log.e("RecorderMp4", "closeOrDeleteFile: ", interruptedException0);
            }
        }
        if(this.kWT >= 10) {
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
    protected String dDZ() {
        return VideoMetadataManager.dBQ() + this.lcV + ".mp4";
    }

    @Override  // dji.midware.media.record.RecorderBase
    protected void dEa() {
    }

    @Override  // dji.midware.media.record.RecorderBase
    protected void dEb() {
    }

    private void dEd() {

        class dji.midware.media.record.RecorderMp4.1 implements MediaRecorder.OnErrorListener {
            final RecorderMp4 ldQ;

            dji.midware.media.record.RecorderMp4.1(RecorderMp4 recorderMp40) {
            }

            @Override  // android.media.MediaRecorder$OnErrorListener
            public void onError(MediaRecorder mediaRecorder0, int v, int v1) {
            }
        }

    }

    private void dEe() {
    }

    public static void destroy() {
    }

    public static RecorderMp4 getInstance() {
    }

    private void zt(String s) {
    }
}

