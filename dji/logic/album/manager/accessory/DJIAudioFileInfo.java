package dji.logic.album.manager.accessory;

public class DJIAudioFileInfo {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AudioType extends Enum {
        public static final enum AudioType ACC;
        public static final enum AudioType MAV;
        public static final enum AudioType MP3;
        public static final enum AudioType UNKNOWN;
        private static final AudioType[] jPx;
        private final int mValue;

        static {
        }

        private AudioType(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static AudioType find(int v) {
            AudioType dJIAudioFileInfo$AudioType0 = AudioType.UNKNOWN;
            for(int v1 = 0; v1 < AudioType.values().length; ++v1) {
                if(AudioType.values()[v1]._equals(v)) {
                    return AudioType.values()[v1];
                }
            }
            return dJIAudioFileInfo$AudioType0;
        }

        public int value() {
        }

        public static AudioType valueOf(String s) {
        }

        public static AudioType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SamplingBit extends Enum {
        public static final enum SamplingBit BIT_16;
        public static final enum SamplingBit BIT_8;
        public static final enum SamplingBit UNKNOWN;
        private static final SamplingBit[] jPy;
        private final int mValue;

        static {
        }

        private SamplingBit(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
            return this.mValue == v;
        }

        public static SamplingBit find(int v) {
        }

        public int value() {
        }

        public static SamplingBit valueOf(String s) {
            return (SamplingBit)Enum.valueOf(SamplingBit.class, s);
        }

        public static SamplingBit[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SamplingFrequency extends Enum {
        public static final enum SamplingFrequency FREQUENCY_16K;
        public static final enum SamplingFrequency FREQUENCY_24K;
        public static final enum SamplingFrequency FREQUENCY_32K;
        public static final enum SamplingFrequency FREQUENCY_44_DOT_1K;
        public static final enum SamplingFrequency FREQUENCY_64K;
        public static final enum SamplingFrequency FREQUENCY_8K;
        public static final enum SamplingFrequency UNKNOWN;
        private static final SamplingFrequency[] jPz;
        private final int mValue;

        static {
            SamplingFrequency.FREQUENCY_8K = new SamplingFrequency("FREQUENCY_8K", 0, 0);
            SamplingFrequency.FREQUENCY_16K = new SamplingFrequency("FREQUENCY_16K", 1, 1);
            SamplingFrequency.FREQUENCY_24K = new SamplingFrequency("FREQUENCY_24K", 2, 2);
            SamplingFrequency.FREQUENCY_32K = new SamplingFrequency("FREQUENCY_32K", 3, 3);
            SamplingFrequency.FREQUENCY_44_DOT_1K = new SamplingFrequency("FREQUENCY_44_DOT_1K", 4, 4);
            SamplingFrequency.FREQUENCY_64K = new SamplingFrequency("FREQUENCY_64K", 5, 5);
            SamplingFrequency.UNKNOWN = new SamplingFrequency("UNKNOWN", 6, 0xFF);
            SamplingFrequency.jPz = new SamplingFrequency[]{SamplingFrequency.FREQUENCY_8K, SamplingFrequency.FREQUENCY_16K, SamplingFrequency.FREQUENCY_24K, SamplingFrequency.FREQUENCY_32K, SamplingFrequency.FREQUENCY_44_DOT_1K, SamplingFrequency.FREQUENCY_64K, SamplingFrequency.UNKNOWN};
        }

        private SamplingFrequency(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static SamplingFrequency find(int v) {
            SamplingFrequency dJIAudioFileInfo$SamplingFrequency0 = SamplingFrequency.UNKNOWN;
            for(int v1 = 0; v1 < SamplingFrequency.values().length; ++v1) {
                if(SamplingFrequency.values()[v1]._equals(v)) {
                    return SamplingFrequency.values()[v1];
                }
            }
            return dJIAudioFileInfo$SamplingFrequency0;
        }

        public int value() {
        }

        public static SamplingFrequency valueOf(String s) {
        }

        public static SamplingFrequency[] values() {
        }
    }

}

