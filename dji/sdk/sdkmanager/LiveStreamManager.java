package dji.sdk.sdkmanager;

import android.media.MediaCodec.BufferInfo;
import android.os.Handler;
import android.os.Message;
import dji.log.DJILog;
import dji.midware.media.DJIAudioRecordWrapper.DJIAudioRecordListenter;
import dji.midware.media.DJIAudioRecordWrapper;
import dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder.FullFrameTranscoderListener;
import dji.midware.natives.FPVController;
import dji.sdk.videostream.VideoForStreaming;
import dji.thirdparty.io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

public class LiveStreamManager {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LiveStreamVideoSource extends Enum {
        private static final LiveStreamVideoSource[] $VALUES;
        public static final enum LiveStreamVideoSource Primary;
        public static final enum LiveStreamVideoSource Secoundary;

        static {
            LiveStreamVideoSource.Primary = new LiveStreamVideoSource("Primary", 0);
            LiveStreamVideoSource.Secoundary = new LiveStreamVideoSource("Secoundary", 1);
            LiveStreamVideoSource.$VALUES = new LiveStreamVideoSource[]{LiveStreamVideoSource.Primary, LiveStreamVideoSource.Secoundary};
        }

        private LiveStreamVideoSource(String s, int v) {
        }

        public static LiveStreamVideoSource valueOf(String s) {
        }

        public static LiveStreamVideoSource[] values() {
        }
    }

    public interface OnLiveChangeListener {
        void onStatusChanged(int arg1);
    }

    static final class SingletonHolder {
        private static final LiveStreamManager mInstance;

        static {
            SingletonHolder.mInstance = new LiveStreamManager(null);
        }

        static LiveStreamManager access$200() {
        }
    }

    static final class UIHandler extends Handler {
        private final WeakReference mOutCls;

        private UIHandler(LiveStreamManager liveStreamManager0) {
        }

        UIHandler(LiveStreamManager liveStreamManager0, dji.sdk.sdkmanager.LiveStreamManager.1 liveStreamManager$10) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
            LiveStreamManager liveStreamManager0 = (LiveStreamManager)this.mOutCls.get();
            if(liveStreamManager0 == null) {
                return;
            }
            switch(message0.what) {
                case 0x1000: {
                    LiveStreamManager.access$400(liveStreamManager0, 0);
                    return;
                }
                case 0x2000: {
                    LiveStreamManager.access$400(liveStreamManager0, -1);
                    return;
                }
                default: {
                    return;
                }
            }
        }
    }

    private static final int MSG_ID_STATUS_START_FAILED_WITH_ERROR;
    private static final int MSG_ID_STATUS_START_SUCCESS;
    public static final int STATUS_ERROR;
    public static final int STATUS_STOP;
    public static final int STATUS_STREAMING;
    private static final String TAG;
    private static int bitRate;
    private boolean forceEncode;
    private int isEnableAudio;
    private boolean isLaunch;
    private boolean isMute;
    private volatile boolean isRunning;
    private boolean isStart;
    private String liveUrl;
    private DJIAudioRecordListenter mAudioRecordListenter;
    private DJIAudioRecordWrapper mAudioRecorder;
    private FullFrameTranscoderListener mSpsppsFetchListener;
    private CountDownLatch mStartStreamCdl;
    private final ArrayList mStatusListeners;
    private long mStreamBeginTime;
    private long mStreamTime;
    private UIHandler mUIHandler;
    private VideoForStreaming mVideoStreamer;
    private LiveStreamVideoSource videoSource;

    static {
    }

    private LiveStreamManager() {
    }

    LiveStreamManager(dji.sdk.sdkmanager.LiveStreamManager.1 liveStreamManager$10) {
    }

    static CountDownLatch access$300(LiveStreamManager liveStreamManager0) {
    }

    static void access$400(LiveStreamManager liveStreamManager0, int v) {
    }

    public static void configVideoStreamSpeed(int v) {
    }

    private byte[] fetchSpsPps(boolean z, boolean z1) {
    }

    public static int getConfiguredVideoStreamSpeed() {
        return LiveStreamManager.bitRate / 0x400;
    }

    static LiveStreamManager getInstance() {
    }

    public int getLiveAudioBitRate() {
    }

    public String getLiveUrl() {
    }

    public int getLiveVideoBitRate() {
    }

    public int getLiveVideoCacheSize() {
    }

    public float getLiveVideoFps() {
    }

    public long getStartTime() {
        return this.mStreamBeginTime;
    }

    public long getStreamTime() {
    }

    private void initListener() {

        class dji.sdk.sdkmanager.LiveStreamManager.1 implements FullFrameTranscoderListener {
            dji.sdk.sdkmanager.LiveStreamManager.1(LiveStreamManager liveStreamManager0) {
            }

            @Override  // dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder$FullFrameTranscoderListener
            public void onFrameInput(ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
            }

            @Override  // dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder$FullFrameTranscoderListener
            public void onFrameInput(byte[] arr_b, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
            }
        }


        class dji.sdk.sdkmanager.LiveStreamManager.2 implements DJIAudioRecordListenter {
            dji.sdk.sdkmanager.LiveStreamManager.2(LiveStreamManager liveStreamManager0) {
            }

            @Override  // dji.midware.media.DJIAudioRecordWrapper$DJIAudioRecordListenter
            public void onAudioDataRead(ByteBuffer byteBuffer0, int v) {
            }

            @Override  // dji.midware.media.DJIAudioRecordWrapper$DJIAudioRecordListenter
            public void onVolumeRefresh(double f) {
            }
        }

    }

    public boolean isAudioMuted() {
    }

    public boolean isLaunch() {
    }

    public boolean isLiveAudioEnabled() {
    }

    public boolean isStreaming() {
    }

    public boolean isVideoEncodingEnabled() {
    }

    public boolean isVideoStreamSpeedConfigurable() {
    }

    public void lambda$stopStream$0$LiveStreamManager() {
    }

    private void notifyStatusChange(int v) {
    }

    public void registerListener(OnLiveChangeListener liveStreamManager$OnLiveChangeListener0) {
    }

    public void setAudioMuted(boolean z) {
        this.isMute = z;
        FPVController.native_setIsLiveStreamAudioMute(this.isMute);
    }

    public void setAudioStreamingEnabled(boolean z) {
        if(z) {
            this.isEnableAudio = 1;
            return;
        }
        this.isEnableAudio = 0;
    }

    public void setLaunch(boolean z) {
    }

    public void setLiveUrl(String s) {
        this.liveUrl = s;
    }

    public void setStartTime() {
    }

    public void setVideoEncodingEnabled(boolean z) {
        this.forceEncode = z;
    }

    public void setVideoSource(LiveStreamVideoSource liveStreamManager$LiveStreamVideoSource0) {
    }

    public int startStream() {
    }

    public void stopStream() {
        DJILog.d("LiveVideo", "Start stop stream", new Object[0]);
        this.isLaunch = false;
        Schedulers.newThread().scheduleDirect(new -..Lambda.LiveStreamManager.dsVr66MAV5VSFGHg-fcwUqNXCMA(this));
    }

    public void unregisterListener(OnLiveChangeListener liveStreamManager$OnLiveChangeListener0) {
    }
}

