package dji.common.flightcontroller.flightassistant;

public class SmartTrackTrackInfo {
    public static final class Builder {
        private SmartTrackBoundInfo boundInfo;
        private int id;
        private SmartTrackTargetMode mode;
        private SmartTrackPositionInfo positionInfo;
        private SmartTrackTrackingObjType type;
        private SmartTrackVelocityInfo velocityInfo;

        public static Builder aSmartTrackTargetInfo() {
            return new Builder();
        }

        public Builder boundInfo(SmartTrackBoundInfo smartTrackBoundInfo0) {
        }

        public SmartTrackTrackInfo build() {
        }

        public void clear() {
        }

        public Builder id(int v) {
        }

        public Builder mode(SmartTrackTargetMode smartTrackTargetMode0) {
        }

        public Builder positionInfo(SmartTrackPositionInfo smartTrackPositionInfo0) {
        }

        public Builder type(SmartTrackTrackingObjType smartTrackTrackingObjType0) {
        }

        public Builder velocityInfo(SmartTrackVelocityInfo smartTrackVelocityInfo0) {
        }
    }

    private SmartTrackBoundInfo boundInfo;
    private int id;
    private SmartTrackTargetMode mode;
    private SmartTrackPositionInfo positionInfo;
    private SmartTrackTrackingObjType type;
    private SmartTrackVelocityInfo velocityInfo;

    static SmartTrackTrackingObjType access$002(SmartTrackTrackInfo smartTrackTrackInfo0, SmartTrackTrackingObjType smartTrackTrackingObjType0) {
    }

    static SmartTrackVelocityInfo access$102(SmartTrackTrackInfo smartTrackTrackInfo0, SmartTrackVelocityInfo smartTrackVelocityInfo0) {
    }

    static int access$202(SmartTrackTrackInfo smartTrackTrackInfo0, int v) {
    }

    static SmartTrackPositionInfo access$302(SmartTrackTrackInfo smartTrackTrackInfo0, SmartTrackPositionInfo smartTrackPositionInfo0) {
    }

    static SmartTrackTargetMode access$402(SmartTrackTrackInfo smartTrackTrackInfo0, SmartTrackTargetMode smartTrackTargetMode0) {
    }

    static SmartTrackBoundInfo access$502(SmartTrackTrackInfo smartTrackTrackInfo0, SmartTrackBoundInfo smartTrackBoundInfo0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public SmartTrackBoundInfo getBoundInfo() {
    }

    public int getId() {
    }

    public SmartTrackTargetMode getMode() {
    }

    public SmartTrackPositionInfo getPositionInfo() {
    }

    public SmartTrackTrackingObjType getType() {
    }

    public SmartTrackVelocityInfo getVelocityInfo() {
        return this.velocityInfo;
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

