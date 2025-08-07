package dji.common.accessory;

public class SettingsDefinitions {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AudioSampleRateInHz extends Enum {
        private static final AudioSampleRateInHz[] $VALUES;
        public static final enum AudioSampleRateInHz HZ_16000;
        public static final enum AudioSampleRateInHz HZ_22050;
        public static final enum AudioSampleRateInHz HZ_32K;
        public static final enum AudioSampleRateInHz HZ_44100;
        public static final enum AudioSampleRateInHz HZ_48000;
        public static final enum AudioSampleRateInHz HZ_8000;
        public static final enum AudioSampleRateInHz UNKNOWN;
        private final int mValue;

        static {
            AudioSampleRateInHz.HZ_8000 = new AudioSampleRateInHz("HZ_8000", 0, 0);
            AudioSampleRateInHz.HZ_16000 = new AudioSampleRateInHz("HZ_16000", 1, 1);
            AudioSampleRateInHz.HZ_22050 = new AudioSampleRateInHz("HZ_22050", 2, 2);
            AudioSampleRateInHz.HZ_32K = new AudioSampleRateInHz("HZ_32K", 3, 3);
            AudioSampleRateInHz.HZ_44100 = new AudioSampleRateInHz("HZ_44100", 4, 4);
            AudioSampleRateInHz.HZ_48000 = new AudioSampleRateInHz("HZ_48000", 5, 5);
            AudioSampleRateInHz.UNKNOWN = new AudioSampleRateInHz("UNKNOWN", 6, 0xFF);
            AudioSampleRateInHz.$VALUES = new AudioSampleRateInHz[]{AudioSampleRateInHz.HZ_8000, AudioSampleRateInHz.HZ_16000, AudioSampleRateInHz.HZ_22050, AudioSampleRateInHz.HZ_32K, AudioSampleRateInHz.HZ_44100, AudioSampleRateInHz.HZ_48000, AudioSampleRateInHz.UNKNOWN};
        }

        private AudioSampleRateInHz(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static AudioSampleRateInHz find(int v) {
        }

        public int value() {
        }

        public static AudioSampleRateInHz valueOf(String s) {
        }

        public static AudioSampleRateInHz[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AudioStorageLocation extends Enum {
        private static final AudioStorageLocation[] $VALUES;
        public static final enum AudioStorageLocation PERSISTENT;
        public static final enum AudioStorageLocation TEMPORARY;
        public static final enum AudioStorageLocation UNKNOWN;
        private final int mValue;

        static {
        }

        private AudioStorageLocation(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static AudioStorageLocation find(int v) {
            AudioStorageLocation settingsDefinitions$AudioStorageLocation0 = AudioStorageLocation.UNKNOWN;
            for(int v1 = 0; v1 < AudioStorageLocation.values().length; ++v1) {
                if(AudioStorageLocation.values()[v1]._equals(v)) {
                    return AudioStorageLocation.values()[v1];
                }
            }
            return settingsDefinitions$AudioStorageLocation0;
        }

        public int value() {
        }

        public static AudioStorageLocation valueOf(String s) {
        }

        public static AudioStorageLocation[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PCMEncodingBitFormat extends Enum {
        private static final PCMEncodingBitFormat[] $VALUES;
        public static final enum PCMEncodingBitFormat BIT_16;
        public static final enum PCMEncodingBitFormat BIT_8;
        public static final enum PCMEncodingBitFormat UNKNOWN;
        private final int mValue;

        static {
        }

        private PCMEncodingBitFormat(String s, int v, int v1) {
            super(s, v);
            this.mValue = v1;
        }

        private boolean _equals(int v) {
        }

        public static PCMEncodingBitFormat find(int v) {
        }

        public int value() {
        }

        public static PCMEncodingBitFormat valueOf(String s) {
        }

        public static PCMEncodingBitFormat[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PlayMode extends Enum {
        private static final PlayMode[] $VALUES;
        public static final enum PlayMode LIST_CYCLE;
        public static final enum PlayMode LIST_ORDER;
        public static final enum PlayMode REPEAT_SINGLE;
        public static final enum PlayMode SINGLE_ONCE;
        public static final enum PlayMode UNKNOWN;
        private final int mValue;

        static {
        }

        private PlayMode(String s, int v, int v1) {
            super(s, v);
            this.mValue = v1;
        }

        private boolean _equals(int v) {
        }

        public static PlayMode find(int v) {
        }

        public int value() {
        }

        public static PlayMode valueOf(String s) {
        }

        public static PlayMode[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SpeakerDataTransmissionState extends Enum {
        private static final SpeakerDataTransmissionState[] $VALUES;
        public static final enum SpeakerDataTransmissionState IDLE;
        public static final enum SpeakerDataTransmissionState READY_TO_TRANSMIT;
        public static final enum SpeakerDataTransmissionState TRANSMITING;
        public static final enum SpeakerDataTransmissionState UNKNOWN;

        static {
        }

        private SpeakerDataTransmissionState(String s, int v) {
        }

        public static SpeakerDataTransmissionState valueOf(String s) {
        }

        public static SpeakerDataTransmissionState[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SpeakerPlayingState extends Enum {
        private static final SpeakerPlayingState[] $VALUES;
        public static final enum SpeakerPlayingState PLAYING;
        public static final enum SpeakerPlayingState STOPPED;
        public static final enum SpeakerPlayingState UNKNOWN;

        static {
        }

        private SpeakerPlayingState(String s, int v) {
            super(s, v);
        }

        public static SpeakerPlayingState valueOf(String s) {
        }

        public static SpeakerPlayingState[] values() {
            return (SpeakerPlayingState[])SpeakerPlayingState.$VALUES.clone();
        }
    }

}

