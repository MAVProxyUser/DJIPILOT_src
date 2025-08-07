package com.dji.industry.pilot.flightbase.liveshare.stream;

import android.media.MediaCodec.BufferInfo;
import com.dji.industry.pandora.logger.LogUtil;
import dji.midware.media.transcode.online.OnlineTranscoder.OnlineTranscoderListener;
import dji.midware.media.transcode.online.OnlineTranscoder;
import java.nio.ByteBuffer;

public class VideoForStreamingRaw extends VideoForStreaming implements OnlineTranscoderListener {
    private static final String TAG;
    private static VideoForStreamingRaw dCv;

    @Override  // dji.midware.media.transcode.online.OnlineTranscoder$OnlineTranscoderListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ByteBuffer byteBuffer0, MediaCodec.BufferInfo mediaCodec$BufferInfo0, int v, int v1, int v2) {
    }

    @Override  // com.dji.industry.pilot.flightbase.liveshare.stream.VideoForStreaming
    protected void avm() {
    }

    @Override  // com.dji.industry.pilot.flightbase.liveshare.stream.VideoForStreaming
    protected void avn() {
        OnlineTranscoder.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        LogUtil.d("VideoForStreamingRaw", "onEndStream() completion");
    }

    protected static VideoForStreamingRaw avo() {
    }
}

