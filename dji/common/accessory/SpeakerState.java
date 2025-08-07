package dji.common.accessory;

public final class SpeakerState {
    public static final class Builder {
        private int index;
        private PlayMode playingMode;
        private SpeakerPlayingState playingState;
        private AudioStorageLocation storageLocation;
        private int volume;

        static SpeakerPlayingState access$000(Builder speakerState$Builder0) {
            return speakerState$Builder0.playingState;
        }

        static int access$100(Builder speakerState$Builder0) {
        }

        static PlayMode access$200(Builder speakerState$Builder0) {
        }

        static AudioStorageLocation access$300(Builder speakerState$Builder0) {
        }

        static int access$400(Builder speakerState$Builder0) {
        }

        public SpeakerState build() {
        }

        public Builder index(int v) {
            this.index = v;
            return this;
        }

        public Builder playingMode(PlayMode settingsDefinitions$PlayMode0) {
        }

        public Builder playingState(SpeakerPlayingState settingsDefinitions$SpeakerPlayingState0) {
            this.playingState = settingsDefinitions$SpeakerPlayingState0;
            return this;
        }

        public Builder storageLocation(AudioStorageLocation settingsDefinitions$AudioStorageLocation0) {
        }

        public Builder volume(int v) {
        }
    }

    public interface Callback {
        void onUpdate(SpeakerState arg1);
    }

    private final int index;
    private final PlayMode playingMode;
    private final SpeakerPlayingState playingState;
    private final AudioStorageLocation storageLocation;
    private final int volume;

    public SpeakerState(Builder speakerState$Builder0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getPlayingIndex() {
    }

    public PlayMode getPlayingMode() {
        return this.playingMode;
    }

    public SpeakerPlayingState getPlayingState() {
    }

    public AudioStorageLocation getStorageLocation() {
    }

    public int getVolume() {
    }

    @Override
    public int hashCode() {
    }
}

