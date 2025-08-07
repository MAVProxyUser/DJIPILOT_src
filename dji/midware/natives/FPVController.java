package dji.midware.natives;

import java.nio.ByteBuffer;
import java.util.HashMap;

public class FPVController {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ColorPlanar extends Enum {
        private static final ColorPlanar[] $VALUES;
        public static final enum ColorPlanar NV12;
        public static final enum ColorPlanar YUV420P;
        private int value;

        static {
            ColorPlanar.YUV420P = new ColorPlanar("YUV420P", 0, 0);
            ColorPlanar.NV12 = new ColorPlanar("NV12", 1, 1);
            ColorPlanar.$VALUES = new ColorPlanar[]{ColorPlanar.YUV420P, ColorPlanar.NV12};
        }

        private ColorPlanar(String s, int v, int v1) {
        }

        int getValue() {
        }

        public static ColorPlanar valueOf(String s) {
        }

        public static ColorPlanar[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TranscodeResult extends Enum {
        private static final TranscodeResult[] $VALUES;
        public static final enum TranscodeResult ERR_INVALID_PARAM;
        public static final enum TranscodeResult ERR_NODATA;
        public static final enum TranscodeResult OTHER;
        public static final enum TranscodeResult SUCCESS;
        private int value;

        static {
        }

        private TranscodeResult(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static TranscodeResult find(int v) {
            TranscodeResult fPVController$TranscodeResult0 = TranscodeResult.OTHER;
            for(int v1 = 0; v1 < TranscodeResult.values().length; ++v1) {
                if(TranscodeResult.values()[v1]._equals(v)) {
                    return TranscodeResult.values()[v1];
                }
            }
            return fPVController$TranscodeResult0;
        }

        public int getValue() {
        }

        public static TranscodeResult valueOf(String s) {
        }

        public static TranscodeResult[] values() {
        }
    }

    static {
    }

    public static native int jni_audio_filters_frame_in(long arg0, int arg1, ByteBuffer arg2, int arg3, long arg4) {
    }

    public static native int jni_audio_filters_frame_out(long arg0, ByteBuffer arg1, ByteBuffer arg2) {
    }

    public static native long jni_audio_filters_init(String arg0, int arg1, int[] arg2, int[] arg3, int[] arg4, int arg5, int arg6, int arg7) {
    }

    public static native int jni_audio_filters_release(long arg0) {
    }

    public static native HashMap jni_demuxer_getMetadata(String arg0) {
    }

    public static native int jni_demuxer_getTrackCount(long arg0) {
    }

    public static native int jni_demuxer_getTrackFormat(long arg0, int arg1, ByteBuffer arg2) {
    }

    public static native long jni_demuxer_init(String arg0) {
    }

    public static native boolean jni_demuxer_readSample(long arg0, Object arg1, Object arg2, boolean arg3) {
    }

    public static native void jni_demuxer_release(long arg0) {
    }

    public static native boolean jni_demuxer_seekTo(long arg0, int arg1, long arg2, boolean arg3) {
    }

    public static native int jni_image_convert_I420ToRGB565(Object arg0, int arg1, int arg2, int arg3, Object arg4, int arg5, int arg6) {
    }

    public static native int jni_image_convert_NV21ToRGB565(Object arg0, int arg1, int arg2, Object arg3, int arg4, int arg5) {
    }

    public static void loadLibrary() {
    }

    public static native int native_clear() {
    }

    public static native long native_getDJIAVPaserHeaderMagic() {
    }

    public static native boolean native_getIsLiveStreamAudioMute() {
    }

    public static native int native_getLiveStreamAudioBitRate() {
    }

    public static native int native_getLiveStreamVideoBitRate() {
    }

    public static native int native_getLiveStreamVideoBufSize() {
    }

    public static native float native_getLiveStreamVideoFps() {
    }

    public static native int native_getQueueSize() {
    }

    public static native int native_getSecondaryQueueSize() {
    }

    public static native short[] native_getStreamParams() {
    }

    public static native int native_h264ParseSliceHeader(byte[] arg0, int arg1, int[] arg2, int[] arg3, int[] arg4, int arg5) {
    }

    public static native int native_init(Object arg0) {
    }

    public static native int native_initStreaming(String arg0, int arg1, byte[] arg2, int arg3) {
    }

    public static boolean native_isStarted() {
    }

    public static native boolean native_isStarted(int arg0) {
    }

    public static native boolean native_isX264Enabled() {
    }

    public static native int native_mp4MuxerAddAudioTrack(int arg0, int arg1, int arg2, int arg3, long arg4, byte[] arg5, int arg6) {
    }

    public static native int native_mp4MuxerAddVideoTrack(int arg0, int arg1, int arg2, byte[] arg3, int arg4, long arg5) {
    }

    public static native int native_mp4MuxerInit(int arg0) {
    }

    public static native void native_mp4MuxerSetIsRotated(int arg0) {
    }

    public static native int native_mp4MuxerStart(String arg0) {
    }

    public static native int native_mp4MuxerStop() {
    }

    public static native int native_mp4MuxerWrite(int arg0, Object arg1, int arg2, int arg3, long arg4, long arg5) {
    }

    public static native int native_newMuxerAddTrack(long arg0, String[] arg1, Object[] arg2) {
    }

    public static native int native_newMuxerRelease(long arg0) {
    }

    public static native int native_newMuxerSetLocation(long arg0, int arg1, int arg2) {
    }

    public static native int native_newMuxerSetOrientationHint(long arg0, int arg1) {
    }

    public static native long native_newMuxerSetup(String arg0) {
    }

    public static native int native_newMuxerStart(long arg0) {
    }

    public static native int native_newMuxerStop(long arg0) {
    }

    public static native int native_newMuxerWriteSampleData(long arg0, int arg1, ByteBuffer arg2, int arg3, int arg4, long arg5, int arg6) {
    }

    public static native int native_pauseParseThread(boolean arg0) {
    }

    public static native int native_pauseRecvThread(boolean arg0) {
    }

    public static native int native_putAudioData(short[] arg0, int arg1) {
    }

    public static native int native_putAudioDataLiveStream(short[] arg0, int arg1) {
    }

    public static native int native_putVideoStreamData(byte[] arg0, int arg1, int arg2, int arg3, int arg4) {
    }

    public static native int native_reqCtrlInfo(byte[] arg0) {
    }

    public static native int native_sendCtrlInfo(byte[] arg0, int arg1, int arg2) {
    }

    public static native int native_setCallObject(Object arg0) {
    }

    public static native int native_setDataMode(boolean arg0) {
    }

    public static native int native_setDecodeMode(boolean arg0) {
    }

    public static native int native_setDecoderType(int arg0) {
    }

    public static native int native_setFrameRate(int arg0) {
    }

    public static native int native_setIsFixRate(boolean arg0) {
    }

    public static native int native_setIsLiveStreamAudioMute(boolean arg0) {
    }

    public static native int native_setIsNeedPacked(boolean arg0) {
    }

    public static native int native_setIsNeedRawData(boolean arg0) {
    }

    public static native int native_setIsNewRate(boolean arg0) {
    }

    public static native int native_setMSCChannel(int arg0, int arg1, int arg2) {
    }

    public static native int native_setNeedRemoveAud(int arg0) {
    }

    public static native int native_setOnStreamCB(Object arg0, String arg1) {
    }

    public static native int native_setRGBBuffer(byte[] arg0, int arg1) {
    }

    public static native int native_setRealtimeFps(int arg0) {
    }

    public static native int native_setVideoDataRecver(Object arg0) {
    }

    public static native int native_setVideoPackObject(Object arg0) {
    }

    public static native int native_startParseThread() {
    }

    public static native int native_startRecvThread() {
    }

    public static native int native_startRecvThread2(String arg0, boolean arg1) {
    }

    public static native int native_startStream(boolean arg0) {
    }

    public static native int native_stopParseThread() {
    }

    public static native int native_stopRecvThread() {
    }

    public static native int native_stopRecvThread2(boolean arg0) {
    }

    public static native int native_stopStream() {
    }

    public static native int native_transSerialData(byte[] arg0, int arg1, int arg2) {
    }

    public static native int native_transcodeX264Deinit() {
    }

    public static native int native_transcodeX264Encode(Object arg0, int arg1, Object arg2) {
    }

    public static native int native_transcodeX264Init(Object arg0, int arg1, int arg2, int arg3, int arg4) {
    }

    public static native int native_transcodeX264Start() {
    }

    public static native int native_transcodeX264Stop() {
    }

    public static native int native_transcodeYUVConvert(Object arg0, Object arg1, int arg2, int arg3, int arg4) {
    }

    public static native int native_transferAudioData(byte[] arg0, int arg1, int arg2, byte[] arg3, int arg4) {
    }

    public static int native_transferAudioData(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    public static int native_transferHevcVideoData(byte[] arr_b, int v, int v1) {
    }

    public static native int native_transferHevcVideoData(byte[] arg0, int arg1, byte[] arg2, int arg3, int arg4) {
    }

    public static int native_transferVideoData(byte[] arr_b, int v) {
        int v1;
        Class class0 = FPVController.class;
        synchronized(class0) {
            v1 = FPVController.native_transferVideoData(arr_b, v, null, 0, 0);
        }
        return v1;
    }

    public static int native_transferVideoData(byte[] arr_b, int v, int v1) {
        int v2;
        Class class0 = FPVController.class;
        synchronized(class0) {
            v2 = FPVController.native_transferVideoData(arr_b, v, null, 0, v1);
        }
        return v2;
    }

    public static int native_transferVideoData(byte[] arr_b, int v, int v1, int v2) {
    }

    public static native int native_transferVideoData(byte[] arg0, int arg1, byte[] arg2, int arg3, int arg4) {
    }

    public static native int native_transferVideoDataDirect(byte[] arg0, int arg1, int arg2, byte[] arg3, int arg4) {
    }

    public static int native_transferVideoDataDirect(byte[] arr_b, int v, byte[] arr_b1, int v1) {
        return FPVController.native_transferVideoDataDirect(arr_b, 0, v, arr_b1, v1);
    }

    public static native int native_unInit() {
    }

    public static native int native_unInitStreaming() {
    }
}

