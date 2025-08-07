package com.dji.industry.pilot.flightbase.liveshare.stream;

import android.media.MediaCodec.BufferInfo;
import com.dji.industry.pandora.logger.LogUtil;
import dji.midware.media.DJIVideoUtil;
import dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder.FullFrameTranscoderListener;
import dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder;
import dji.midware.natives.FPVController;
import java.nio.ByteBuffer;

public class VideoForStreamingWithTranscode extends VideoForStreaming implements FullFrameTranscoderListener {
    private static final String TAG;
    private static VideoForStreamingWithTranscode dCw;

    @Override  // com.dji.industry.pilot.flightbase.liveshare.stream.VideoForStreaming
    protected void avm() {
    }

    @Override  // com.dji.industry.pilot.flightbase.liveshare.stream.VideoForStreaming
    protected void avn() {
        FullFrameHardwareTranscoder.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        LogUtil.d("VideoForStreamingWithTr", "onEndStream() completion");
    }

    protected static VideoForStreamingWithTranscode avp() {
    }

    @Override  // dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder$FullFrameTranscoderListener
    public void onFrameInput(ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
    }

    @Override  // dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder$FullFrameTranscoderListener
    public void onFrameInput(byte[] arr_b, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
        this.dCu = z;
        FPVController.native_setRealtimeFps(DJIVideoUtil.dzn());
        FPVController.native_putVideoStreamData(arr_b, arr_b.length, v, v1, this.dCu);
        LogUtil.d("VideoForStreamingWithTr", "write a frame. pts=" + mediaCodec$BufferInfo0.presentationTimeUs);
    }
}

