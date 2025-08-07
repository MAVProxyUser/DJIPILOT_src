package dji.midware.media.record;

import android.location.Location;
import android.media.MediaCodec.BufferInfo;
import android.media.MediaFormat;
import android.util.Log;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.media.DJIAudioEncoder.DJIAudioEncoderListener;
import dji.midware.media.DJIAudioRecordWrapper;
import dji.midware.media.DJIVideoUtil;
import dji.midware.media.MediaLogger;
import dji.midware.media.metadata.VideoMetadataManager;
import dji.midware.media.muxer.DJIMuxerInterface;
import dji.midware.media.transcode.online.OnlineTranscoder.OnlineTranscoderListener;
import dji.midware.media.transcode.online.OnlineTranscoder;
import dji.midware.util.save.StreamDataObserver.ObservingContext;
import dji.midware.util.save.StreamDataObserver.ObservingPoint;
import dji.midware.util.save.StreamDataObserver;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.Locale;

public class RecorderAudioMp4 extends RecorderBase implements DJIAudioEncoderListener, RecorderInterface, OnlineTranscoderListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RecorderAudioState extends Enum {
        public static final enum RecorderAudioState AllTracksAdded;
        public static final enum RecorderAudioState AudioTrackAdded;
        public static final enum RecorderAudioState NotInitiated;
        public static final enum RecorderAudioState Recording;
        public static final enum RecorderAudioState Standby;
        public static final enum RecorderAudioState VideoTrackAdded;
        private static final RecorderAudioState[] lcK;

        static {
        }

        private RecorderAudioState(String s, int v) {
        }

        public static RecorderAudioState valueOf(String s) {
        }

        public static RecorderAudioState[] values() {
        }
    }

    private static final boolean DEBUG;
    public static String TAG;
    private boolean byY;
    public String fileName;
    public byte[] kPh;
    public byte[] kPi;
    public Location lcA;
    private File lcB;
    private final Object lcC;
    private boolean lcD;
    private static RecorderAudioMp4 lcG;
    private static final int lcH;
    private static final int lcI;
    private volatile RecorderAudioState lcJ;
    private boolean lcm;
    private DJIMuxerInterface lcn;
    private long lco;
    private long lcp;
    private long lcq;
    private long lcr;
    private ServiceManager lcs;
    private DJIAudioRecordWrapper lct;
    private int lcu;
    private int lcv;
    private boolean lcw;
    private long lcx;
    private long lcy;
    private String lcz;
    public int orientation;

    static {
    }

    @Override  // dji.midware.media.DJIAudioEncoder$DJIAudioEncoderListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFormat mediaFormat0) {
    }

    @Override  // dji.midware.media.DJIAudioEncoder$DJIAudioEncoderListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaFormat mediaFormat0) {
    }

    public RecorderAudioMp4 Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Location location0, int v) {
    }

    @Override  // dji.midware.media.DJIAudioEncoder$DJIAudioEncoderListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecorderAudioState recorderAudioMp4$RecorderAudioState0) {
    }

    @Override  // dji.midware.media.transcode.online.OnlineTranscoder$OnlineTranscoderListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, int v2) {
        Object object0;
        long v4;
        synchronized(this) {
            boolean z = this.dEj();
        }
        if(!z) {
            __monitor_exit(this);
            return;
        }
        try {
            long v3 = 1L;
            StreamDataObserver streamDataObserver0 = StreamDataObserver.getInstance(ObservingPoint.RecorderAudioMp4Input).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservingContext.FrameRate, 1L).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservingContext.ByteRate, ((long)mediaCodec$BufferInfo0.size));
            ObservingContext streamDataObserver$ObservingContext0 = ObservingContext.KeyframeNum;
            v4 = 0L;
            if((mediaCodec$BufferInfo0.flags & 1) <= 0) {
                v3 = 0L;
            }
            streamDataObserver0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(streamDataObserver$ObservingContext0, v3).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservingContext.Width, ((long)v1)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ObservingContext.Height, ((long)v2));
            object0 = this.lcC;
            __monitor_enter(object0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        try {
            StringBuilder stringBuilder0 = new StringBuilder();
            stringBuilder0.append("onFrameInput: state: ");
            stringBuilder0.append(this.lcJ);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("audioMp4 frame input count=" + this.kWT, 2000, LogDataMode.Video);
            if(!this.lcm) {
                this.dEc();
                this.lco = mediaCodec$BufferInfo0.presentationTimeUs;
                this.lcy = -1L;
            }
            if(this.lcJ == RecorderAudioState.NotInitiated) {
                __monitor_exit(object0);
                goto label_27;
            }
            goto label_29;
        }
        catch(Throwable throwable1) {
            goto label_66;
        }
    label_27:
        __monitor_exit(this);
        return;
        try {
        label_29:
            boolean z1 = (mediaCodec$BufferInfo0.flags & 1) == 1;
            if((z1) && this.lcJ == RecorderAudioState.AllTracksAdded) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecorderAudioState.Recording);
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("onFrameInput: flags: ");
            stringBuilder2.append(mediaCodec$BufferInfo0.flags);
            stringBuilder2.append(", is key frame: ");
            stringBuilder2.append(z1);
            stringBuilder2.append(", recording state: ");
            stringBuilder2.append(this.lcJ);
            stringBuilder2.append(", last audio pts: ");
            stringBuilder2.append(this.lcx);
            stringBuilder2.append(", last video pts: ");
            stringBuilder2.append(this.lcy);
            if(!this.lcD) {
                this.lcn.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, byteBuffer0, mediaCodec$BufferInfo0, 1L);
                ++this.kWT;
            }
            else if(this.lcJ == RecorderAudioState.Recording && this.lcx >= 0L) {
                if(this.lcq < 0L) {
                    this.lcq = 0L;
                }
                if(this.lcy >= 0L) {
                    v4 = this.lcy + DJIVideoUtil.dAx();
                }
                mediaCodec$BufferInfo0.presentationTimeUs = v4;
                if(mediaCodec$BufferInfo0.presentationTimeUs < this.lcx - 1000L) {
                    mediaCodec$BufferInfo0.presentationTimeUs = Math.min(this.lcx - 1000L, this.lcy + 0xBA03L);
                }
                this.dEo();
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("onFrameInput: write video data, pts: ");
                stringBuilder3.append(mediaCodec$BufferInfo0.presentationTimeUs);
                this.lcy = mediaCodec$BufferInfo0.presentationTimeUs;
                this.lcn.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lcv, byteBuffer0, mediaCodec$BufferInfo0, 1L);
                ++this.kWT;
            }
            MediaLogger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false, "RecorderAudioMp4", String.format(Locale.US, "muxer write a frame. num=%d, size=%d, pts=%d, flags=%s (KEY=1 END=4)", ((int)this.kWT), ((int)mediaCodec$BufferInfo0.size), ((long)mediaCodec$BufferInfo0.presentationTimeUs), ((int)mediaCodec$BufferInfo0.flags)));
            __monitor_exit(object0);
            goto label_71;
        label_66:
            __monitor_exit(object0);
        }
        catch(Throwable throwable1) {
            goto label_66;
        }
        try {
            throw throwable1;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_71:
        __monitor_exit(this);
    }

    @Override  // dji.midware.media.record.RecorderBase
    protected String dCQ() {
    }

    public boolean dDV() {
    }

    private void dDW() {
    }

    private void dDX() {
        Object object0;
        if(this.lcT != null) {
            this.lcT.pause();
        }
        try {
            if(this.lcn != null) {
                object0 = this.lcC;
                __monitor_enter(object0);
                goto label_5;
            }
            goto label_13;
        }
        catch(Exception unused_ex) {
            goto label_15;
        }
        try {
        label_5:
            this.lcn.stop();
            this.lcn.release();
            this.lcn = null;
            __monitor_exit(object0);
            goto label_13;
        label_11:
            __monitor_exit(object0);
        }
        catch(Throwable throwable0) {
            goto label_11;
        }
        try {
            throw throwable0;
        label_13:
            MediaLogger.z(RecorderAudioMp4.TAG, "muxer has been closed");
            goto label_18;
        }
        catch(Exception unused_ex) {
        }
    label_15:
        MediaLogger.z(RecorderAudioMp4.TAG, "error when closing muxer. possibly because the beginning frames are filtered");
    label_18:
        if(this.lcT != null) {
            try {
                Thread.sleep(5L);
                this.lcT.resume();
                Thread.sleep(50L);
                goto label_27;
            }
            catch(InterruptedException interruptedException0) {
            }
            Log.e(RecorderAudioMp4.TAG, "closeOrDeleteFile: ", interruptedException0);
        }
    label_27:
        if(this.kWT >= 10) {
            String s = VideoMetadataManager.dBQ() + this.lcV + ".mp4";
            File file0 = new File(s);
            if(file0.exists()) {
                this.zt("end record " + this.dDZ() + ", frameNum=" + this.kWT + " mp4Size=" + ((float)file0.length()) / 1024.0f / 1024.0f + "MB");
                StringBuilder stringBuilder0 = new StringBuilder();
                stringBuilder0.append("closeOrDeleteFile: num frame written: ");
                stringBuilder0.append(this.kWT);
                stringBuilder0.append(", mp4 file: ");
                stringBuilder0.append(s);
                stringBuilder0.append(", size: ");
                stringBuilder0.append(((float)file0.length()) / 1024.0f / 1024.0f);
                stringBuilder0.append("MB");
                this.zv(s);
            }
            else {
                this.zt("end record frameNum=" + this.kWT + ", mp4 not exist");
            }
        }
        else {
            StringBuilder stringBuilder1 = new StringBuilder();
            stringBuilder1.append("closeOrDeleteFile: frame written too few: ");
            stringBuilder1.append(this.kWT);
            Log.i(OnlineTranscoder.lfN, "need to delete the related file because it has fewer frames than the threshold");
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(VideoMetadataManager.dBQ());
            stringBuilder2.append(this.lcV);
            stringBuilder2.append(".mp4");
            File file1 = new File(stringBuilder2.toString());
            if(!file1.exists()) {
                this.zt("end record frameNum=" + this.kWT + ", no short file.");
            }
            else if(file1.delete()) {
                this.zt("end record frameNum=" + this.kWT + ", deleted short file successful");
                Log.i(OnlineTranscoder.lfN, "has deleted mp4 file");
            }
            else {
                this.zt("end record frameNum=" + this.kWT + ", deleted short file failed");
                Log.e(OnlineTranscoder.lfN, "failed to delete the short mp4 file");
            }
            File file2 = new File(VideoMetadataManager.dBQ() + this.lcV + ".h264");
            if(file2.exists()) {
                if(file2.delete()) {
                    Log.i(OnlineTranscoder.lfN, "has deleted h264 file");
                }
                else {
                    Log.e(OnlineTranscoder.lfN, "failed to delete the short h264 file");
                }
            }
            File file3 = new File(VideoMetadataManager.dBQ() + this.lcV + ".info");
            if(file3.exists()) {
                if(file3.delete()) {
                    Log.i(OnlineTranscoder.lfN, "has deleted the .info file");
                }
                else {
                    Log.e(OnlineTranscoder.lfN, "failed to delete the .info file");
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

    private void dEc() {
    }

    private void dEd() {
    }

    private void dEe() {
    }

    public static void destroy() {
    }

    public static RecorderAudioMp4 getInstance() {
    }

    private void log(String s) {
    }

    public void uU(boolean z) {
    }

    private void zt(String s) {
    }

    public void zu(String s) {
    }
}

