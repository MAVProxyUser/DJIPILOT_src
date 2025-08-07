package dji.midware.media;

import java.nio.ByteBuffer;

public class DJIAudioUtil {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AVSampleFormat extends Enum {
        public static final enum AVSampleFormat AV_SAMPLE_FMT_DBL;
        public static final enum AVSampleFormat AV_SAMPLE_FMT_DBLP;
        public static final enum AVSampleFormat AV_SAMPLE_FMT_FLT;
        public static final enum AVSampleFormat AV_SAMPLE_FMT_FLTP;
        public static final enum AVSampleFormat AV_SAMPLE_FMT_NB;
        public static final enum AVSampleFormat AV_SAMPLE_FMT_S16;
        public static final enum AVSampleFormat AV_SAMPLE_FMT_S16P;
        public static final enum AVSampleFormat AV_SAMPLE_FMT_S32;
        public static final enum AVSampleFormat AV_SAMPLE_FMT_S32P;
        public static final enum AVSampleFormat AV_SAMPLE_FMT_U8;
        public static final enum AVSampleFormat AV_SAMPLE_FMT_U8P;
        private static final AVSampleFormat[] kNf;

        static {
        }

        private AVSampleFormat(String s, int v) {
            super(s, v);
        }

        public static AVSampleFormat valueOf(String s) {
        }

        public static AVSampleFormat[] values() {
        }
    }

    private static final int[] kMD;
    public static final int kNd;
    public static final int kNe;

    static {
    }

    public static ByteBuffer Illllllllllllllll(int v, int v1, int v2) {
    }
}

