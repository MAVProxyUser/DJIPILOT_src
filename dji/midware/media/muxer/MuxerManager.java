package dji.midware.media.muxer;

public class MuxerManager {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MuxerType extends Enum {
        public static final enum MuxerType FFMPEG;
        public static final enum MuxerType FFMPEG_NEW;
        public static final enum MuxerType NATIVE;
        private static final MuxerType[] kXv;

        static {
        }

        private MuxerType(String s, int v) {
        }

        public static MuxerType valueOf(String s) {
            return (MuxerType)Enum.valueOf(MuxerType.class, s);
        }

        public static MuxerType[] values() {
        }
    }

    public static DJIMuxerInterface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MuxerType muxerManager$MuxerType0) {
    }

    class dji.midware.media.muxer.MuxerManager.1 {
        static final int[] kXu;

        static {
        }
    }

}

