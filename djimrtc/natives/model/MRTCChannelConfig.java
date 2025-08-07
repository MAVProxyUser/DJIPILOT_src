package djimrtc.natives.model;

public class MRTCChannelConfig {
    public static final class Builder {
        private MRTCAudio audio;
        private String channelID;
        private String channelName;
        private MRTCPtz ptz;
        private String uavName;
        private String uavUUID;
        private String url;
        private MRTCVideo video;

        static String access$000(Builder mRTCChannelConfig$Builder0) {
        }

        static String access$100(Builder mRTCChannelConfig$Builder0) {
        }

        static String access$200(Builder mRTCChannelConfig$Builder0) {
            return mRTCChannelConfig$Builder0.uavUUID;
        }

        static String access$300(Builder mRTCChannelConfig$Builder0) {
            return mRTCChannelConfig$Builder0.channelName;
        }

        static String access$400(Builder mRTCChannelConfig$Builder0) {
        }

        static MRTCVideo access$500(Builder mRTCChannelConfig$Builder0) {
        }

        static MRTCAudio access$600(Builder mRTCChannelConfig$Builder0) {
        }

        static MRTCPtz access$700(Builder mRTCChannelConfig$Builder0) {
        }

        public Builder audio(MRTCAudio mRTCAudio0) {
        }

        public MRTCChannelConfig build() {
            return new MRTCChannelConfig(this);
        }

        public Builder channelID(String s) {
        }

        public Builder channelName(String s) {
            this.channelName = s;
            return this;
        }

        public Builder ptz(MRTCPtz mRTCPtz0) {
        }

        public Builder uavName(String s) {
        }

        public Builder uavUUID(String s) {
        }

        public Builder url(String s) {
        }

        public Builder video(MRTCVideo mRTCVideo0) {
        }
    }

    private final MRTCAudio audio;
    private final String channelID;
    private final String channelName;
    private final MRTCPtz ptz;
    private final String uavName;
    private final String uavUUID;
    private final String url;
    private final MRTCVideo video;

    public MRTCChannelConfig(Builder mRTCChannelConfig$Builder0) {
        this.url = Builder.access$000(mRTCChannelConfig$Builder0);
        this.uavName = Builder.access$100(mRTCChannelConfig$Builder0);
        this.uavUUID = Builder.access$200(mRTCChannelConfig$Builder0);
        this.channelName = Builder.access$300(mRTCChannelConfig$Builder0);
        this.channelID = Builder.access$400(mRTCChannelConfig$Builder0);
        this.video = Builder.access$500(mRTCChannelConfig$Builder0);
        this.audio = Builder.access$600(mRTCChannelConfig$Builder0);
        this.ptz = Builder.access$700(mRTCChannelConfig$Builder0);
    }

    @Override
    public boolean equals(Object object0) {
    }

    public MRTCAudio getAudio() {
        return this.audio;
    }

    public String getChannelID() {
    }

    public String getChannelName() {
    }

    public MRTCPtz getPtz() {
        return this.ptz;
    }

    public String getUavName() {
        return this.uavName;
    }

    public String getUavUUID() {
    }

    public String getUrl() {
    }

    public MRTCVideo getVideo() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

