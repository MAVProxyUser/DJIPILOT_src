package djimrtc.natives.model;

import java.util.List;

public class MRTCRealTimeTargetPointInfos {
    public static final class Builder {
        private String source;
        private List targetPoints;
        private UtcTime utcTime;

        static UtcTime access$000(Builder mRTCRealTimeTargetPointInfos$Builder0) {
        }

        static String access$100(Builder mRTCRealTimeTargetPointInfos$Builder0) {
        }

        static List access$200(Builder mRTCRealTimeTargetPointInfos$Builder0) {
        }

        public MRTCRealTimeTargetPointInfos build() {
        }

        public Builder setSource(String s) {
        }

        public Builder setTargetPoints(List list0) {
        }

        public Builder setUtcTime(UtcTime utcTime0) {
            this.utcTime = utcTime0;
            return this;
        }
    }

    private final String source;
    private final List targetPoints;
    private final UtcTime utcTime;

    private MRTCRealTimeTargetPointInfos(Builder mRTCRealTimeTargetPointInfos$Builder0) {
    }

    MRTCRealTimeTargetPointInfos(Builder mRTCRealTimeTargetPointInfos$Builder0, djimrtc.natives.model.MRTCRealTimeTargetPointInfos.1 mRTCRealTimeTargetPointInfos$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public String getSource() {
        return this.source;
    }

    public List getTargetPoints() {
    }

    public UtcTime getUtcTime() {
        return this.utcTime;
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }

    class djimrtc.natives.model.MRTCRealTimeTargetPointInfos.1 {
    }

}

