package dji.midware.media;

import android.content.Context;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.media.record.H264FrameListener;
import dji.midware.media.record.MainFrameDataListener;
import dji.midware.usb.P3.UsbAccessoryService.VideoStreamSource;

public class DJIVideoDataRecver {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJIDecoderType extends Enum {
        public static final enum DJIDecoderType Hardware;
        public static final enum DJIDecoderType None;
        public static final enum DJIDecoderType Software;
        private int data;
        private static final DJIDecoderType[] kOR;

        static {
            DJIDecoderType.Hardware = new DJIDecoderType("Hardware", 0, 0);
            DJIDecoderType.Software = new DJIDecoderType("Software", 1, 1);
            DJIDecoderType.None = new DJIDecoderType("None", 2, 2);
            DJIDecoderType.kOR = new DJIDecoderType[]{DJIDecoderType.Hardware, DJIDecoderType.Software, DJIDecoderType.None};
        }

        private DJIDecoderType(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static DJIDecoderType find(int v) {
        }

        public int value() {
        }

        public static DJIDecoderType valueOf(String s) {
        }

        public static DJIDecoderType[] values() {
        }
    }

    public interface DJIVideoDataListener {
        void onVideoRecv(byte[] arg1, int arg2);
    }

    public static class FrameRecv {
        public int frameNum;

    }

    private static boolean DEBUG;
    private static String TAG;
    long[] frameIndex;
    int[] frameNum;
    private static DJIVideoDataRecver instance;
    private boolean isFpvNeedRawData;
    private boolean isNeedPacked;
    private boolean isNeedRawData;
    private boolean isPsdkNeedRawData;
    long jpeg_frame_index;
    long lastT1;
    private long last_video_frame_coming_time;
    private H264FrameListener listener;
    private DJIVideoDataListener listenerForFPVTrans;
    private DJIVideoDataListener listenerForPSDKTrans;
    private DJIVideoDataListener listenerForTrans;
    private Object listenerSync;
    private FrameRecv mFrameRecv;
    private MainFrameDataListener mainFrameDataListener;
    long maxTime;
    int maxsize;
    private boolean needFrameData;
    long time;
    private DJIDecoderType type;

    static {
    }

    private void addDelayForLoadingStreamFromFile() {
    }

    public DJIDecoderType getDecoderType() {
    }

    public static DJIVideoDataRecver getInstance() {
        DJIVideoDataRecver dJIVideoDataRecver0;
        Class class0 = DJIVideoDataRecver.class;
        synchronized(class0) {
            if(DJIVideoDataRecver.instance == null) {
                DJIVideoDataRecver.instance = new DJIVideoDataRecver();
            }
            dJIVideoDataRecver0 = DJIVideoDataRecver.instance;
        }
        return dJIVideoDataRecver0;
    }

    public boolean isFpvNeedRawData() {
    }

    public boolean isNeedFrameData() {
    }

    public boolean isNeedRawData() {
    }

    public boolean isPsdkNeedRawData() {
    }

    public static boolean isTablet(Context context0) {
    }

    public void onAudioRecv(byte[] arr_b, int v, int v1, long v2) {
    }

    public void onAudioRecv(byte[] arr_b, int v, long v1) {
    }

    public void onCmdDataRecv(byte[] arr_b, int v, int v1) {
    }

    public void onJpegFrameRecv(byte[] arr_b, int v, int v1) {
    }

    public void onVideoRecv(byte[] arr_b, int v, int v1, int v2, boolean z, int v3, int v4, int v5, int v6, int v7, int v8, boolean z1) {
        this.onVideoRecv(arr_b, v, v1, v2, z, v3, v4, v5, v6, v7, v8, z1, 0);
    }

    public void onVideoRecv(byte[] arr_b, int v, int v1, int v2, boolean z, int v3, int v4, int v5, int v6, int v7, int v8, boolean z1, int v9) {
    }

    public void onVideoRecv(byte[] arr_b, int v, int v1, boolean z) {
        this.onVideoRecv(arr_b, v, v1, 0, true, -1, 0, -1, 0, 0, 0, z, 0);
    }

    public void onVideoRecv(byte[] arr_b, int v, int v1, boolean z, int v2) {
        this.onVideoRecv(arr_b, v, v1, 0, true, -1, 0, -1, 0, 0, 0, z, v2);
    }

    public void onVideoRecv(byte[] arr_b, int v, int v1, boolean z, int v2, int v3, int v4, int v5, int v6, int v7, boolean z1) {
    }

    public void onVideoRecv(byte[] arr_b, int v, int v1, boolean z, int v2, int v3, int v4, int v5, int v6, int v7, boolean z1, int v8) {
    }

    public void onVideoRecv(byte[] arr_b, int v, boolean z) {
        this.onVideoRecv(arr_b, 0, v, 0, true, -1, 0, -1, 0, 0, 0, z, 0);
    }

    public void onVideoRecv(byte[] arr_b, int v, boolean z, int v1) {
        this.onVideoRecv(arr_b, 0, v, 0, true, -1, 0, -1, 0, 0, 0, z, v1);
    }

    public void putAudioBufferToDecoder(byte[] arr_b, int v, int v1, long v2) {
    }

    public void putAudioBufferToDecoder(byte[] arr_b, int v, long v1) {
    }

    public void putBufferToDecoder(byte[] arr_b, int v, long v1, int v2, boolean z, long v3, int v4, int v5, int v6, int v7, int v8, int v9, VideoStreamSource usbAccessoryService$VideoStreamSource0) {
    }

    public DJIVideoDataRecver setDecoderType(DJIDecoderType dJIVideoDataRecver$DJIDecoderType0) {
        this.type = dJIVideoDataRecver$DJIDecoderType0;
        ServiceManager.getInstance().IO(dJIVideoDataRecver$DJIDecoderType0.value());
        return this;
    }

    public DJIVideoDataRecver setFPVVideoDataListener(boolean z, DJIVideoDataListener dJIVideoDataRecver$DJIVideoDataListener0) {
    }

    public DJIVideoDataRecver setH264FrameListener(boolean z, H264FrameListener h264FrameListener0) {
    }

    public DJIVideoDataRecver setMainFrameDataListener(MainFrameDataListener mainFrameDataListener0) {
    }

    public DJIVideoDataRecver setNeedFpvRawVideoData(boolean z) {
    }

    public DJIVideoDataRecver setNeedPsdkRawVideoData(boolean z) {
    }

    public DJIVideoDataRecver setNeedRawVideoData(boolean z) {
        this.isNeedRawData = z;
        ServiceManager.getInstance().qR(z);
        return this;
    }

    public DJIVideoDataRecver setNeedVideoDataPacked(boolean z) {
    }

    public DJIVideoDataRecver setPSDKVideoDataListener(boolean z, DJIVideoDataListener dJIVideoDataRecver$DJIVideoDataListener0) {
    }

    public DJIVideoDataRecver setVideoDataListener(boolean z, DJIVideoDataListener dJIVideoDataRecver$DJIVideoDataListener0) {
    }

    class dji.midware.media.DJIVideoDataRecver.1 {
        static final int[] kOQ;

        static {
        }
    }

}

