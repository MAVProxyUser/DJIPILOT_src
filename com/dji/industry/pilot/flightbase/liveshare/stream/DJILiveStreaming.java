package com.dji.industry.pilot.flightbase.liveshare.stream;

import android.media.MediaCodec.BufferInfo;
import android.os.Handler;
import android.os.Message;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.domain.event.LiveVideoEvent;
import com.hwangjr.rxbus.RxBus;
import dji.midware.media.DJIAudioRecordWrapper.DJIAudioRecordListenter;
import dji.midware.media.DJIAudioRecordWrapper;
import dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder.FullFrameTranscoderListener;
import dji.midware.natives.FPVController;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

public class DJILiveStreaming {
    public interface OnLiveChangeListener {
        void onStatusChanged(int arg1);
    }

    static final class SingletonHolder {
        private static final DJILiveStreaming dCe;

        static {
            SingletonHolder.dCe = new DJILiveStreaming(null);
        }

        static DJILiveStreaming auW() {
        }
    }

    static final class UIHandler extends Handler {
        private final WeakReference mOutCls;

        private UIHandler(DJILiveStreaming dJILiveStreaming0) {
        }

        UIHandler(DJILiveStreaming dJILiveStreaming0, com.dji.industry.pilot.flightbase.liveshare.stream.DJILiveStreaming.1 dJILiveStreaming$10) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private static final String TAG;
    public static final int dBX;
    private static final int dBY;
    private static final int dBZ;
    private String dCa;
    private VideoForStreaming dCb;
    private UIHandler dCc;
    private int isEnableAudio;
    private boolean isLaunch;
    private volatile boolean isRunning;
    private boolean isStart;
    private DJIAudioRecordListenter mAudioRecordListenter;
    private DJIAudioRecordWrapper mAudioRecorder;
    private FullFrameTranscoderListener mSpsppsFetchListener;
    private CountDownLatch mStartStreamCdl;
    private final ArrayList mStatusListeners;
    private long mStreamBeginTime;
    private long mStreamTime;

    private DJILiveStreaming() {
    }

    DJILiveStreaming(com.dji.industry.pilot.flightbase.liveshare.stream.DJILiveStreaming.1 dJILiveStreaming$10) {
    }

    private static void O00000(ObservableEmitter observableEmitter0) throws Exception {
    }

    private static void O000000(ObservableEmitter observableEmitter0) throws Exception {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnLiveChangeListener dJILiveStreaming$OnLiveChangeListener0) {
    }

    static CountDownLatch Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILiveStreaming dJILiveStreaming0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILiveStreaming dJILiveStreaming0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnLiveChangeListener dJILiveStreaming$OnLiveChangeListener0) {
    }

    public void auT() {
    }

    public Observable auU() {
    }

    public Observable auV() {
    }

    private byte[] fetchSpsPps(boolean z, boolean z1) {
    }

    public static DJILiveStreaming getInstance() {
        return SingletonHolder.auW();
    }

    public long getStreamTime() {
    }

    private void initListener() {

        class com.dji.industry.pilot.flightbase.liveshare.stream.DJILiveStreaming.1 implements FullFrameTranscoderListener {
            final DJILiveStreaming dCd;

            com.dji.industry.pilot.flightbase.liveshare.stream.DJILiveStreaming.1() {
                DJILiveStreaming.this = dJILiveStreaming0;
                super();
            }

            @Override  // dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder$FullFrameTranscoderListener
            public void onFrameInput(ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
            }

            @Override  // dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder$FullFrameTranscoderListener
            public void onFrameInput(byte[] arr_b, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
            }
        }


        class com.dji.industry.pilot.flightbase.liveshare.stream.DJILiveStreaming.2 implements DJIAudioRecordListenter {
            final DJILiveStreaming dCd;

            com.dji.industry.pilot.flightbase.liveshare.stream.DJILiveStreaming.2(DJILiveStreaming dJILiveStreaming0) {
            }

            @Override  // dji.midware.media.DJIAudioRecordWrapper$DJIAudioRecordListenter
            public void onAudioDataRead(ByteBuffer byteBuffer0, int v) {
            }

            @Override  // dji.midware.media.DJIAudioRecordWrapper$DJIAudioRecordListenter
            public void onVolumeRefresh(double f) {
            }
        }

    }

    public boolean isLaunch() {
        return this.isLaunch;
    }

    public boolean isRunning() {
    }

    public static void lambda$HVjU_kA3e_bmWYpcnE7-aBVbjdQ(ObservableEmitter observableEmitter0) {
    }

    public static void lambda$M8OM46hCCgLKmKOum29ATv2MZoE(ObservableEmitter observableEmitter0) {
    }

    public void lambda$stopStream$0$DJILiveStreaming() {
        if(this.isRunning) {
            this.mAudioRecorder = DJIAudioRecordWrapper.getInstance();
            DJIAudioRecordWrapper dJIAudioRecordWrapper0 = this.mAudioRecorder;
            if(dJIAudioRecordWrapper0 != null) {
                dJIAudioRecordWrapper0.stop();
                this.mAudioRecorder.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mAudioRecordListenter);
            }
            VideoForStreaming videoForStreaming0 = this.dCb;
            if(videoForStreaming0 != null) {
                videoForStreaming0.avn();
            }
            LogUtil.d("LiveVideo", "Start stop start stopStream");
            FPVController.native_stopStream();
            LogUtil.d("LiveVideo", "Start stop finish cost time:" + 0L);
            this.isRunning = false;
            this.mStreamBeginTime = -1L;
            RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_live_share_event", LiveVideoEvent.CommandStop);
        }
    }

    private void notifyStatusChange(int v) {
    }

    public void setLaunch(boolean z) {
    }

    public void setLiveUrl(String s) {
    }

    public int startStream() {
    }

    public void stopStream() {
    }
}

