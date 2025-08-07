package dji.sdk.videostream;

import android.media.MediaCodec.BufferInfo;
import android.util.Log;
import dji.midware.media.DJIVideoUtil;
import dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder.FullFrameTranscoderListener;
import dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder;
import dji.midware.natives.FPVController;
import java.nio.ByteBuffer;

public class VideoForStreamingWithTranscode extends VideoForStreaming implements FullFrameTranscoderListener {
    private static final String TAG;
    private static VideoForStreamingWithTranscode lLL;

    @Override  // dji.sdk.videostream.VideoForStreaming
    public void avm() {
        FullFrameHardwareTranscoder.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    @Override  // dji.sdk.videostream.VideoForStreaming
    public void avn() {
    }

    protected static VideoForStreamingWithTranscode dQW() {
        if(VideoForStreamingWithTranscode.lLL == null) {
            VideoForStreamingWithTranscode.lLL = new VideoForStreamingWithTranscode();
        }
        return VideoForStreamingWithTranscode.lLL;
    }

    @Override  // dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder$FullFrameTranscoderListener
    public void onFrameInput(ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
    }

    @Override  // dji.midware.media.transcode.fullframe.FullFrameHardwareTranscoder$FullFrameTranscoderListener
    public void onFrameInput(byte[] arr_b, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, boolean z) {
        this.dCu = z;
        FPVController.native_setRealtimeFps(DJIVideoUtil.dzn());
        FPVController.native_putVideoStreamData(arr_b, arr_b.length, v, v1, this.dCu);
        Log.d("VideoForStreamingWithTr", "write a frame. pts=" + mediaCodec$BufferInfo0.presentationTimeUs);
    }
}

