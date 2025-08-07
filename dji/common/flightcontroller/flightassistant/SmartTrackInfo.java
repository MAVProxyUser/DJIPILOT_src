package dji.common.flightcontroller.flightassistant;

public class SmartTrackInfo {
    public static final class Builder {
        private int desiredCircleRadius;
        private int desiredCircleVelocity;
        private boolean isControllingDrone;
        private boolean isControllingPayload0;
        private boolean isControllingPayload1;
        private boolean isControllingPayload2;
        private boolean isHandlingCommand;
        private int maxCircleRadius;
        private int maxCircleVelocity;
        private int maxEquivalentFocalLength;
        private int minCircleRadius;
        private int minEquivalentFocalLength;
        private SmartTrackSubMode mode;
        private SmartTrackState state;

        public static Builder aSmartTrackInfo() {
        }

        public SmartTrackInfo build() {
            SmartTrackInfo smartTrackInfo0 = new SmartTrackInfo();
            smartTrackInfo0.state = this.state;
            smartTrackInfo0.isControllingDrone = this.isControllingDrone;
            smartTrackInfo0.isHandlingCommand = this.isHandlingCommand;
            smartTrackInfo0.maxCircleVelocity = this.maxCircleVelocity;
            smartTrackInfo0.isControllingPayload1 = this.isControllingPayload1;
            smartTrackInfo0.maxCircleRadius = this.maxCircleRadius;
            smartTrackInfo0.minCircleRadius = this.minCircleRadius;
            smartTrackInfo0.minEquivalentFocalLength = this.minEquivalentFocalLength;
            smartTrackInfo0.desiredCircleVelocity = this.desiredCircleVelocity;
            smartTrackInfo0.desiredCircleRadius = this.desiredCircleRadius;
            smartTrackInfo0.mode = this.mode;
            smartTrackInfo0.isControllingPayload0 = this.isControllingPayload0;
            smartTrackInfo0.maxEquivalentFocalLength = this.maxEquivalentFocalLength;
            smartTrackInfo0.isControllingPayload2 = this.isControllingPayload2;
            return smartTrackInfo0;
        }

        public Builder desiredCircleRadius(int v) {
        }

        public Builder desiredCircleVelocity(int v) {
        }

        public Builder isControllingDrone(boolean z) {
        }

        public Builder isControllingPayload0(boolean z) {
        }

        public Builder isControllingPayload1(boolean z) {
        }

        public Builder isControllingPayload2(boolean z) {
        }

        public Builder isHandlingCommand(boolean z) {
        }

        public Builder maxCircleRadius(int v) {
        }

        public Builder maxCircleVelocity(int v) {
        }

        public Builder maxEquivalentFocalLength(int v) {
        }

        public Builder minCircleRadius(int v) {
        }

        public Builder minEquivalentFocalLength(int v) {
        }

        public Builder mode(SmartTrackSubMode smartTrackSubMode0) {
        }

        public Builder state(SmartTrackState smartTrackState0) {
        }
    }

    private int desiredCircleRadius;
    private int desiredCircleVelocity;
    private boolean isControllingDrone;
    private boolean isControllingPayload0;
    private boolean isControllingPayload1;
    private boolean isControllingPayload2;
    private boolean isHandlingCommand;
    private int maxCircleRadius;
    private int maxCircleVelocity;
    private int maxEquivalentFocalLength;
    private int minCircleRadius;
    private int minEquivalentFocalLength;
    private SmartTrackSubMode mode;
    private SmartTrackState state;

    @Override
    public boolean equals(Object object0) {
    }

    public int getDesiredCircleRadius() {
        return this.desiredCircleRadius;
    }

    public int getDesiredCircleVelocity() {
    }

    public int getMaxCircleRadius() {
    }

    public int getMaxCircleVelocity() {
    }

    public int getMaxEquivalentFocalLength() {
    }

    public int getMinCircleRadius() {
    }

    public int getMinEquivalentFocalLength() {
    }

    public SmartTrackSubMode getMode() {
    }

    public SmartTrackState getState() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isControllingDrone() {
        return this.isControllingDrone;
    }

    public boolean isControllingPayload0() {
        return this.isControllingPayload0;
    }

    public boolean isControllingPayload1() {
    }

    public boolean isControllingPayload2() {
    }

    public boolean isHandlingCommand() {
        return this.isHandlingCommand;
    }

    // String Decryptor: 1 succeeded, 0 failed
    @Override
    public String toString() {
    }
}

