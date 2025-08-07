package dji.midware.media.transcode.fullframe;

import android.media.MediaCodec.BufferInfo;
import dji.midware.data.manager.P3.DJIVideoEvent;
import dji.midware.media.DJIVideoDecoder;
import dji.midware.media.DJIVideoHardwareEncoder.VideoHardwareEncoderListener;
import dji.midware.media.DJIVideoHardwareEncoder;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class FullFrameHardwareTranscoder implements VideoHardwareEncoderListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FullFrameTransCodeCameraIndex extends Enum {
        public static final enum FullFrameTransCodeCameraIndex FPV;
        public static final enum FullFrameTransCodeCameraIndex Primary;
        public static final enum FullFrameTransCodeCameraIndex Secondary;
        public static final enum FullFrameTransCodeCameraIndex UNKNOWN;
        private static final FullFrameTransCodeCameraIndex[] leF;
        private final int value;

        static {
        }

        private FullFrameTransCodeCameraIndex(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        private boolean _equals(int v) {
            return this.value == v;
        }

        public static FullFrameTransCodeCameraIndex find(int v) {
        }

        public int getValue() {
        }

        public static FullFrameTransCodeCameraIndex valueOf(String s) {
        }

        public static FullFrameTransCodeCameraIndex[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FullFrameTranscodeState extends Enum {
        public static final enum FullFrameTranscodeState Encoding;
        public static final enum FullFrameTranscodeState Standby;
        public static final enum FullFrameTranscodeState WaitForInput;
        private static final FullFrameTranscodeState[] leG;

        static {
        }

        private FullFrameTranscodeState(String s, int v) {
        }

        public static FullFrameTranscodeState valueOf(String s) {
        }

        public static FullFrameTranscodeState[] values() {
        }
    }

    public interface FullFrameTranscoderListener {
        void onFrameInput(ByteBuffer arg1, MediaCodec.BufferInfo arg2, int arg3, int arg4, boolean arg5);

        void onFrameInput(byte[] arg1, MediaCodec.BufferInfo arg2, int arg3, int arg4, boolean arg5);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ResolutionMode extends Enum {
        public static final enum ResolutionMode Custom;
        public static final enum ResolutionMode Fix720p;
        public static final enum ResolutionMode SameWithDecoder;
        private static final ResolutionMode[] leH;
        private int value;

        static {
        }

        private ResolutionMode(String s, int v, int v1) {
        }

        public static ResolutionMode find(int v) {
        }

        public int getValue() {
        }

        public static ResolutionMode valueOf(String s) {
        }

        public static ResolutionMode[] values() {
            return (ResolutionMode[])ResolutionMode.leH.clone();
        }
    }

    private static final String TAG;
    private int bitRate;
    private List jOt;
    private int kPm;
    private Object kPn;
    private FullFrameTransCodeCameraIndex leA;
    private VideoResolution leB;
    private static ArrayList leC;
    private FullFrameTranscodeState leD;
    private static final String les;
    private static volatile FullFrameHardwareTranscoder leu;
    public static final String lev;
    public int lew;
    private int lex;
    private DJIVideoDecoder ley;
    private DJIVideoHardwareEncoder lez;

    static {
    }

    private FullFrameHardwareTranscoder() {
        this.lew = 30;
        this.lex = 1;
        this.bitRate = 0x200000;
        this.kPm = -1;
        this.leA = FullFrameTransCodeCameraIndex.Primary;
        this.leB = new VideoResolution(1080, 720);
        this.kPn = new Object();
        this.leD = FullFrameTranscodeState.Standby;
        this.jOt = new LinkedList();
    }

    public void RD(int v) {
    }

    public void RE(int v) {
    }

    public void RF(int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
    }

    public int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVideoDecoder dJIVideoDecoder0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FullFrameTranscoderListener fullFrameHardwareTranscoder$FullFrameTranscoderListener0) {
        List list0 = this.jOt;
        synchronized(list0) {
            this.jOt.remove(fullFrameHardwareTranscoder$FullFrameTranscoderListener0);
        }
        Object object0 = this.kPn;
        synchronized(object0) {
            if(this.jOt.isEmpty()) {
                if(this.leD == FullFrameTranscodeState.Encoding) {
                    this.dES();
                }
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FullFrameTranscodeState.Standby);
            }
            return;
        }
    }

    @Override  // dji.midware.media.DJIVideoHardwareEncoder$VideoHardwareEncoderListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
    }

    @Override  // dji.midware.media.DJIVideoHardwareEncoder$VideoHardwareEncoderListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FullFrameTranscodeState fullFrameHardwareTranscoder$FullFrameTranscodeState0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FullFrameTranscoderListener fullFrameHardwareTranscoder$FullFrameTranscoderListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResolutionMode fullFrameHardwareTranscoder$ResolutionMode0) {
    }

    public void changeResolutionMode(ResolutionMode fullFrameHardwareTranscoder$ResolutionMode0) {
    }

    public FullFrameTranscodeState dEK() {
    }

    public ResolutionMode dEL() {
    }

    public int dEM() {
    }

    public int dEN() {
    }

    public FullFrameTransCodeCameraIndex dEO() {
    }

    public byte[] dEP() {
    }

    public byte[] dEQ() {
    }

    private boolean dER() {
    }

    private void dES() {
    }

    private void dET() {
    }

    private DJIVideoDecoder dpM() {
    }

    public int getBitRate() {
        return this.bitRate;
    }

    public static FullFrameHardwareTranscoder getInstance() {
    }

    public ResolutionMode getResolutionMode() {
    }

    public int getVideoProfile() {
    }

    private boolean isDecoderOK() {
    }

    public void onEvent3BackgroundThread(DJIVideoEvent dJIVideoEvent0) {
    }

    public void setBitRate(int v) {
    }

    public void setVideoProfile(int v) {
    }

    public void setVideoResolution(int v, int v1) {
    }

    class dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder.1 {
        static final int[] leE;

        static {
        }
    }

}

