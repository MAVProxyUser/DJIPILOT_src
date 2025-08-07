package dji.common.flightcontroller;

public class RedundancySensorUsedState {
    public static final class Builder {
        private int accIndex;
        private int baroIndex;
        private int gpsIndex;
        private int gyroIndex;
        private boolean isRTKUsed;
        private boolean isRadarUsed;
        private boolean isUSUsed;
        private boolean isVOUsed;
        private int magIndex;
        private int nsIndex;

        static int access$000(Builder redundancySensorUsedState$Builder0) {
        }

        static int access$100(Builder redundancySensorUsedState$Builder0) {
            return redundancySensorUsedState$Builder0.accIndex;
        }

        static int access$200(Builder redundancySensorUsedState$Builder0) {
            return redundancySensorUsedState$Builder0.gyroIndex;
        }

        static int access$300(Builder redundancySensorUsedState$Builder0) {
        }

        static int access$400(Builder redundancySensorUsedState$Builder0) {
            return redundancySensorUsedState$Builder0.gpsIndex;
        }

        static int access$500(Builder redundancySensorUsedState$Builder0) {
        }

        static boolean access$600(Builder redundancySensorUsedState$Builder0) {
        }

        static boolean access$700(Builder redundancySensorUsedState$Builder0) {
            return redundancySensorUsedState$Builder0.isVOUsed;
        }

        static boolean access$800(Builder redundancySensorUsedState$Builder0) {
        }

        static boolean access$900(Builder redundancySensorUsedState$Builder0) {
        }

        public RedundancySensorUsedState build() {
        }

        public Builder setAccIndex(int v) {
            this.accIndex = v;
            return this;
        }

        public Builder setBaroIndex(int v) {
            this.baroIndex = v;
            return this;
        }

        public Builder setGpsIndex(int v) {
        }

        public Builder setGyroIndex(int v) {
            this.gyroIndex = v;
            return this;
        }

        public Builder setMagIndex(int v) {
            this.magIndex = v;
            return this;
        }

        public Builder setNsIndex(int v) {
            this.nsIndex = v;
            return this;
        }

        public Builder setRTKUsed(boolean z) {
            this.isRTKUsed = z;
            return this;
        }

        public Builder setRadarUsed(boolean z) {
        }

        public Builder setUSUsed(boolean z) {
            this.isUSUsed = z;
            return this;
        }

        public Builder setVOUsed(boolean z) {
            this.isVOUsed = z;
            return this;
        }
    }

    private int accIndex;
    private int baroIndex;
    private int gpsIndex;
    private int gyroIndex;
    private boolean isRTKUsed;
    private boolean isRadarUsed;
    private boolean isUSUsed;
    private boolean isVOUsed;
    private int magIndex;
    private int nsIndex;

    public RedundancySensorUsedState(Builder redundancySensorUsedState$Builder0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getAccIndex() {
    }

    public int getBaroIndex() {
    }

    public int getGpsIndex() {
    }

    public int getGyroIndex() {
        return this.gyroIndex;
    }

    public int getMagIndex() {
    }

    public int getNsIndex() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isRTKUsed() {
    }

    public boolean isRadarUsed() {
    }

    public boolean isUSUsed() {
        return this.isUSUsed;
    }

    public boolean isVOUsed() {
    }

    @Override
    public String toString() {
    }
}

