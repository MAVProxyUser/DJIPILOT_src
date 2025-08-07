package dji.midware.media;

import android.media.MediaCodec;
import android.os.Build;
import dji.midware.liveview.CodecFormat;
import java.io.IOException;

class MediaCodecFactory {
    static MediaCodec Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CodecFormat codecFormat0, String s) throws IOException {
    }

    static boolean dAU() {
    }

    static boolean dAV() {
    }

    static boolean dAW() {
        return Build.MODEL.toUpperCase().contains("PIXEL 6");
    }

    static boolean dAX() {
        return (Build.MODEL.toUpperCase().contains("SM-G991")) || (Build.MODEL.toUpperCase().contains("SM-G998")) || (Build.MODEL.toUpperCase().contains("SM-G996"));
    }

    static boolean dAY() {
    }

    static boolean dAZ() {
    }

    static boolean dBa() {
    }

    private static MediaCodec yO(String s) throws IOException {
    }

    private static MediaCodec yP(String s) throws IOException {
        if(MediaCodecFactory.dBa()) {
            return MediaCodec.createByCodecName("c2.android.avc.decoder");
        }
        if(MediaCodecFactory.dAZ()) {
            return MediaCodec.createByCodecName("OMX.Exynos.avc.dec");
        }
        return MediaCodecFactory.dAU() ? MediaCodec.createByCodecName("c2.android.avc.decoder") : MediaCodec.createDecoderByType(s);
    }
}

