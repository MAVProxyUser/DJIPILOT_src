package dji.midware.media.record;

import android.location.Location;
import android.media.MediaCodec.BufferInfo;
import android.media.MediaFormat;
import android.util.Log;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.media.DJIAudioEncoder.DJIAudioEncoderListener;
import dji.midware.media.DJIAudioEncoder;
import dji.midware.media.DJIAudioRecordWrapper;
import dji.midware.media.DJIVideoUtil;
import dji.midware.media.muxer.DJIMuxerInterface;
import dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder.FullFrameTranscoderListener;
import dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder;
import dji.midware.util.DJIEventBusUtil;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

public class RecorderAudioFullFrame extends RecorderBase implements DJIAudioEncoderListener, RecorderInterface, FullFrameTranscoderListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RecorderAudioState extends Enum {
        public static final enum RecorderAudioState AllTracksAdded;
        public static final enum RecorderAudioState AudioTrackAdded;
        public static final enum RecorderAudioState NotInitiated;
        public static final enum RecorderAudioState Recording;
        public static final enum RecorderAudioState Standby;
        public static final enum RecorderAudioState VideoTrackAdded;
        private static final RecorderAudioState[] lcF;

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
    private Object lcC;
    private boolean lcD;
    private volatile RecorderAudioState lcE;
    private static RecorderAudioFullFrame lcl;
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
        this.zt("muxer add audio track");
        this.lcu = this.lcn.addTrack(mediaFormat0);
        if(this.lcE == RecorderAudioState.Standby) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecorderAudioState.AudioTrackAdded);
            return;
        }
        if(this.lcE == RecorderAudioState.VideoTrackAdded) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecorderAudioState.AllTracksAdded);
            this.lcn.start();
        }
    }

    @Override  // dji.midware.media.DJIAudioEncoder$DJIAudioEncoderListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, long v) {
    }

    public RecorderAudioFullFrame Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Location location0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecorderAudioState recorderAudioFullFrame$RecorderAudioState0) {
    }

    @Override  // dji.midware.media.record.RecorderBase
    protected String dCQ() {
        return RecorderAudioFullFrame.TAG;
    }

    public boolean dDV() {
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
    protected String dDZ() {
    }

    @Override  // dji.midware.media.record.RecorderBase
    protected void dEa() {
        if(!this.dEj()) {
            this.zt("fullframeaudio start not cur recorder: " + this);
            return;
        }
        this.lcD = true;
        this.lcs = ServiceManager.getInstance();
        this.dEn();
        this.lcm = false;
        this.kWT = 0;
        this.dEm();
        this.dDW();
        this.dEk();
        Object object0 = this.lcC;
        __monitor_enter(object0);
        if(this.lcD) {
            try {
                this.lcp = -1L;
                this.lcr = -1L;
                this.lct = DJIAudioRecordWrapper.getInstance();
                DJIAudioEncoder dJIAudioEncoder0 = DJIAudioEncoder.getInstance();
                dJIAudioEncoder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
                dJIAudioEncoder0.dzM();
                if(this.lct.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIAudioEncoder0)) {
                    this.zt("start audio recorder successfully");
                }
                else {
                    this.zt("init audio failed!");
                }
            }
            catch(IOException iOException0) {
                try {
                    Log.e(RecorderAudioFullFrame.TAG, "onStartRecord: ", iOException0);
                    goto label_31;
                label_29:
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecorderAudioState.AllTracksAdded);
                    this.lcn.start();
                label_31:
                    __monitor_exit(object0);
                }
                catch(Throwable throwable0) {
                    __monitor_exit(object0);
                    throw throwable0;
                }
                FullFrameHardwareTranscoder.getInstance().setBitRate(((int)(RecorderManager.eLA * 10L)));
                FullFrameHardwareTranscoder.getInstance().RD(30);
                FullFrameHardwareTranscoder.getInstance().RE((DJIVideoUtil.dzn() == 60 ? 2 : 1));
                FullFrameHardwareTranscoder.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
                this.byY = true;
                return;
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
        }
        else {
            goto label_29;
        }
        goto label_31;
    }

    @Override  // dji.midware.media.record.RecorderBase
    protected void dEb() {
    }

    private void dEc() {
    }

    public static void destroy() {
    }

    public static RecorderAudioFullFrame getInstance() {
        RecorderAudioFullFrame recorderAudioFullFrame0;
        Class class0 = RecorderAudioFullFrame.class;
        synchronized(class0) {
            if(RecorderAudioFullFrame.lcl == null) {
                RecorderAudioFullFrame.lcl = new RecorderAudioFullFrame();
                DJIEventBusUtil.getDefault().register(RecorderAudioFullFrame.lcl);
            }
            recorderAudioFullFrame0 = RecorderAudioFullFrame.lcl;
        }
        return recorderAudioFullFrame0;
    }

    private void log(String s) {
    }

    @Override  // dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder$FullFrameTranscoderListener
    public void onFrameInput(ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
    }

    @Override  // dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder$FullFrameTranscoderListener
    public void onFrameInput(byte[] arr_b, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
    }

    public void uU(boolean z) {
    }

    private void zt(String s) {
    }

    public void zu(String s) {
    }
}

