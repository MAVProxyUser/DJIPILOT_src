package dji.midware.media.record;

import android.media.MediaCodec.BufferInfo;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.media.DJIVideoDecoder;
import dji.midware.media.DJIVideoHardwareEncoder.VideoHardwareEncoderListener;
import dji.midware.media.DJIVideoHardwareEncoder;
import dji.midware.media.muxer.DJIMuxerInterface;
import dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder.FullFrameTranscoderListener;
import java.nio.ByteBuffer;
import java.util.concurrent.BlockingQueue;

public class RecorderQuickMovie extends RecorderBase implements RecorderInterface {
    public static class QuickMovieFrameInfo {
        public long createTime;
        public byte[] data;
        public int flags;
        public int height;
        public boolean kOs;
        public long lek;
        public long lel;
        public int width;

        public QuickMovieFrameInfo(byte[] arr_b, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z, String s) {
        }

        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMuxerInterface dJIMuxerInterface0, long v) {
            MediaCodec.BufferInfo mediaCodec$BufferInfo0 = new MediaCodec.BufferInfo();
            mediaCodec$BufferInfo0.flags = this.flags;
            mediaCodec$BufferInfo0.presentationTimeUs = v;
            mediaCodec$BufferInfo0.size = this.data.length;
            mediaCodec$BufferInfo0.offset = 0;
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class QuickMovieRecorderState extends Enum {
        public static final enum QuickMovieRecorderState RecordingEnd;
        public static final enum QuickMovieRecorderState RecordingQuickMovie;
        public static final enum QuickMovieRecorderState RecordingStart;
        public static final enum QuickMovieRecorderState RecordingTransition;
        public static final enum QuickMovieRecorderState Standby;
        private static final QuickMovieRecorderState[] lem;

        static {
            QuickMovieRecorderState.Standby = new QuickMovieRecorderState("Standby", 0);
            QuickMovieRecorderState.RecordingStart = new QuickMovieRecorderState("RecordingStart", 1);
            QuickMovieRecorderState.RecordingTransition = new QuickMovieRecorderState("RecordingTransition", 2);
            QuickMovieRecorderState.RecordingQuickMovie = new QuickMovieRecorderState("RecordingQuickMovie", 3);
            QuickMovieRecorderState.RecordingEnd = new QuickMovieRecorderState("RecordingEnd", 4);
            QuickMovieRecorderState.lem = new QuickMovieRecorderState[]{QuickMovieRecorderState.Standby, QuickMovieRecorderState.RecordingStart, QuickMovieRecorderState.RecordingTransition, QuickMovieRecorderState.RecordingQuickMovie, QuickMovieRecorderState.RecordingEnd};
        }

        private QuickMovieRecorderState(String s, int v) {
            super(s, v);
        }

        public static QuickMovieRecorderState valueOf(String s) {
        }

        public static QuickMovieRecorderState[] values() {
            return (QuickMovieRecorderState[])QuickMovieRecorderState.lem.clone();
        }
    }

    private static final boolean DEBUG;
    public static String TAG;
    private boolean lcm;
    private DJIMuxerInterface lcn;
    private long lco;
    private ServiceManager lcs;
    private static final String ldR;
    private static final String ldS;
    private static final int ldT;
    private static final int ldU;
    private static final int ldV;
    private static final int ldW;
    private static final int ldX;
    private static final int ldY;
    private static final int ldZ;
    private long ldl;
    private long ldm;
    private static RecorderQuickMovie lea;
    private DJIVideoHardwareEncoder leb;
    private DJIVideoDecoder lec;
    private long led;
    private BlockingQueue lee;
    private BlockingQueue lef;
    private FullFrameTranscoderListener leg;
    private VideoHardwareEncoderListener leh;
    private QuickMovieRecorderState lei;
    private final Object lock;
    private long startTime;

    static {
    }

    public void Rq(int v) {
    }

    static BlockingQueue Wwwwwwwwwwwwwwwwwwwwwwwww(RecorderQuickMovie recorderQuickMovie0) {
    }

    static VideoHardwareEncoderListener Wwwwwwwwwwwwwwwwwwwwwwwwww(RecorderQuickMovie recorderQuickMovie0) {
    }

    static DJIVideoHardwareEncoder Wwwwwwwwwwwwwwwwwwwwwwwwwww(RecorderQuickMovie recorderQuickMovie0) {
        return recorderQuickMovie0.leb;
    }

    static DJIVideoDecoder Wwwwwwwwwwwwwwwwwwwwwwwwwwww(RecorderQuickMovie recorderQuickMovie0) {
    }

    static ServiceManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecorderQuickMovie recorderQuickMovie0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecorderQuickMovie recorderQuickMovie0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecorderQuickMovie recorderQuickMovie0) {
    }

    static BlockingQueue Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecorderQuickMovie recorderQuickMovie0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BlockingQueue blockingQueue0) {
        for(int v = 1; blockingQueue0 != null && !blockingQueue0.isEmpty() && (!((QuickMovieFrameInfo)blockingQueue0.peek()).kOs || v != 0); v = 0) {
            blockingQueue0.poll();
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
    }

    static QuickMovieRecorderState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecorderQuickMovie recorderQuickMovie0) {
        return recorderQuickMovie0.lei;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BlockingQueue blockingQueue0) {
        while(blockingQueue0 != null && !blockingQueue0.isEmpty()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((QuickMovieFrameInfo)blockingQueue0.poll()));
        }
    }

    static DJIVideoDecoder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecorderQuickMovie recorderQuickMovie0, DJIVideoDecoder dJIVideoDecoder0) {
    }

    static DJIVideoHardwareEncoder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecorderQuickMovie recorderQuickMovie0, DJIVideoHardwareEncoder dJIVideoHardwareEncoder0) {
    }

    static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecorderQuickMovie recorderQuickMovie0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(QuickMovieFrameInfo recorderQuickMovie$QuickMovieFrameInfo0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecorderQuickMovie recorderQuickMovie0, int v, int v1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecorderQuickMovie recorderQuickMovie0, QuickMovieFrameInfo recorderQuickMovie$QuickMovieFrameInfo0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RecorderQuickMovie recorderQuickMovie0, BlockingQueue blockingQueue0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(QuickMovieRecorderState recorderQuickMovie$QuickMovieRecorderState0) {
    }

    private void cZ(int v, int v1) {
    }

    @Override  // dji.midware.media.record.RecorderBase
    protected String dCQ() {
    }

    private void dDW() {
    }

    private void dDX() {
    }

    private void dEI() {
    }

    @Override  // dji.midware.media.record.RecorderBase
    protected void dEa() {
    }

    @Override  // dji.midware.media.record.RecorderBase
    protected void dEb() {
    }

    public static void destroy() {
    }

    public static RecorderQuickMovie getInstance() {
    }

    private void zt(String s) {
    }

    class dji.midware.media.record.RecorderQuickMovie.1 implements FullFrameTranscoderListener {
        final RecorderQuickMovie lej;

        dji.midware.media.record.RecorderQuickMovie.1(RecorderQuickMovie recorderQuickMovie0) {
        }

        @Override  // dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder$FullFrameTranscoderListener
        public void onFrameInput(ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
        }

        @Override  // dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder$FullFrameTranscoderListener
        public void onFrameInput(byte[] arr_b, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
        }
    }


    class dji.midware.media.record.RecorderQuickMovie.2 implements VideoHardwareEncoderListener {
        final RecorderQuickMovie lej;

        dji.midware.media.record.RecorderQuickMovie.2() {
            RecorderQuickMovie.this = recorderQuickMovie0;
            super();
        }

        @Override  // dji.midware.media.DJIVideoHardwareEncoder$VideoHardwareEncoderListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
        }

        @Override  // dji.midware.media.DJIVideoHardwareEncoder$VideoHardwareEncoderListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
        }
    }

}

