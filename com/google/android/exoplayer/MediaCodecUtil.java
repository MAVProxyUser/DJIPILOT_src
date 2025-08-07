package com.google.android.exoplayer;

import android.media.MediaCodecInfo.CodecCapabilities;
import android.media.MediaCodecInfo.VideoCapabilities;
import android.media.MediaCodecInfo;
import android.util.Pair;
import com.google.android.exoplayer.util.Assertions;
import com.google.android.exoplayer.util.Util;
import java.io.IOException;
import java.util.HashMap;

public final class MediaCodecUtil {
    static final class CodecKey {
        public final String mimeType;
        public final boolean secure;

        public CodecKey(String s, boolean z) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
            int v = this.mimeType == null ? 0 : this.mimeType.hashCode();
            return this.secure ? (v + 0x1F) * 0x1F + 0x4CF : (v + 0x1F) * 0x1F + 0x4D5;
        }
    }

    public static class DecoderQueryException extends IOException {
        private DecoderQueryException(Throwable throwable0) {
        }

        DecoderQueryException(Throwable throwable0, com.google.android.exoplayer.MediaCodecUtil.1 mediaCodecUtil$10) {
        }
    }

    interface MediaCodecListCompat {
        int getCodecCount();

        MediaCodecInfo getCodecInfoAt(int arg1);

        boolean isSecurePlaybackSupported(String arg1, MediaCodecInfo.CodecCapabilities arg2);

        boolean secureDecodersExplicit();
    }

    static final class MediaCodecListCompatV16 implements MediaCodecListCompat {
        private MediaCodecListCompatV16() {
        }

        MediaCodecListCompatV16(com.google.android.exoplayer.MediaCodecUtil.1 mediaCodecUtil$10) {
        }

        @Override  // com.google.android.exoplayer.MediaCodecUtil$MediaCodecListCompat
        public int getCodecCount() {
        }

        @Override  // com.google.android.exoplayer.MediaCodecUtil$MediaCodecListCompat
        public MediaCodecInfo getCodecInfoAt(int v) {
        }

        @Override  // com.google.android.exoplayer.MediaCodecUtil$MediaCodecListCompat
        public boolean isSecurePlaybackSupported(String s, MediaCodecInfo.CodecCapabilities mediaCodecInfo$CodecCapabilities0) {
        }

        @Override  // com.google.android.exoplayer.MediaCodecUtil$MediaCodecListCompat
        public boolean secureDecodersExplicit() {
        }
    }

    static final class MediaCodecListCompatV21 implements MediaCodecListCompat {
        private final int codecKind;
        private MediaCodecInfo[] mediaCodecInfos;

        public MediaCodecListCompatV21(boolean z) {
        }

        private void ensureMediaCodecInfosInitialized() {
        }

        @Override  // com.google.android.exoplayer.MediaCodecUtil$MediaCodecListCompat
        public int getCodecCount() {
        }

        @Override  // com.google.android.exoplayer.MediaCodecUtil$MediaCodecListCompat
        public MediaCodecInfo getCodecInfoAt(int v) {
        }

        @Override  // com.google.android.exoplayer.MediaCodecUtil$MediaCodecListCompat
        public boolean isSecurePlaybackSupported(String s, MediaCodecInfo.CodecCapabilities mediaCodecInfo$CodecCapabilities0) {
        }

        @Override  // com.google.android.exoplayer.MediaCodecUtil$MediaCodecListCompat
        public boolean secureDecodersExplicit() {
        }
    }

    private static final String TAG;
    private static final HashMap codecs;

    static {
    }

    private static int avcLevelToMaxFrameSize(int v) {
    }

    public static DecoderInfo getDecoderInfo(String s, boolean z) throws DecoderQueryException {
    }

    private static Pair getMediaCodecInfo(CodecKey mediaCodecUtil$CodecKey0, MediaCodecListCompat mediaCodecUtil$MediaCodecListCompat0) throws DecoderQueryException {
    }

    public static Pair getMediaCodecInfo(String s, boolean z) throws DecoderQueryException {
    }

    private static Pair getMediaCodecInfoInternal(CodecKey mediaCodecUtil$CodecKey0, MediaCodecListCompat mediaCodecUtil$MediaCodecListCompat0) {
    }

    private static MediaCodecInfo.VideoCapabilities getVideoCapabilitiesV21(String s, boolean z) throws DecoderQueryException {
    }

    private static boolean isAdaptive(MediaCodecInfo.CodecCapabilities mediaCodecInfo$CodecCapabilities0) {
    }

    private static boolean isAdaptiveV19(MediaCodecInfo.CodecCapabilities mediaCodecInfo$CodecCapabilities0) {
        return mediaCodecInfo$CodecCapabilities0.isFeatureSupported("adaptive-playback");
    }

    private static boolean isCodecUsableDecoder(MediaCodecInfo mediaCodecInfo0, String s, boolean z) {
    }

    public static boolean isH264ProfileSupported(int v, int v1) throws DecoderQueryException {
    }

    public static boolean isSizeAndRateSupportedV21(String s, boolean z, int v, int v1, double f) throws DecoderQueryException {
        Assertions.checkState(Util.SDK_INT >= 21);
        MediaCodecInfo.VideoCapabilities mediaCodecInfo$VideoCapabilities0 = MediaCodecUtil.getVideoCapabilitiesV21(s, z);
        return mediaCodecInfo$VideoCapabilities0 != null && (mediaCodecInfo$VideoCapabilities0.areSizeAndRateSupported(v, v1, f));
    }

    public static boolean isSizeSupportedV21(String s, boolean z, int v, int v1) throws DecoderQueryException {
        Assertions.checkState(Util.SDK_INT >= 21);
        MediaCodecInfo.VideoCapabilities mediaCodecInfo$VideoCapabilities0 = MediaCodecUtil.getVideoCapabilitiesV21(s, z);
        return mediaCodecInfo$VideoCapabilities0 != null && (mediaCodecInfo$VideoCapabilities0.isSizeSupported(v, v1));
    }

    public static int maxH264DecodableFrameSize() throws DecoderQueryException {
    }

    public static void warmCodec(String s, boolean z) {
    }

    class com.google.android.exoplayer.MediaCodecUtil.1 {
    }

}

