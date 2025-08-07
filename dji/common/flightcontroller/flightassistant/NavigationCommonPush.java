package dji.common.flightcontroller.flightassistant;

public class NavigationCommonPush {
    public static class Builder {
        private int activeTrackSubMode;
        private int apasMode;
        private int goHomeState;
        private int hyperLapseMode;
        private boolean isActiveTrackExecuting;
        private boolean isGoHomeExecuting;
        private boolean isInAPAS;
        private boolean isInHyperLapse;
        private boolean isInNavigationMode;
        private boolean isInPOI;
        private boolean isInPano;
        private boolean isInPreciseLanding;
        private boolean isInQuickShot;
        private boolean isTapFlyExecuting;
        private boolean isWaiting;
        private int panoramaMode;
        private int poiMode;
        private int preciseLandingState;
        private int quickShotMode;
        private int tapFlyMode;
        private long version;

        static long access$000(Builder navigationCommonPush$Builder0) {
        }

        static boolean access$100(Builder navigationCommonPush$Builder0) {
            return navigationCommonPush$Builder0.isWaiting;
        }

        static boolean access$1000(Builder navigationCommonPush$Builder0) {
        }

        static boolean access$1100(Builder navigationCommonPush$Builder0) {
            return navigationCommonPush$Builder0.isInAPAS;
        }

        static int access$1200(Builder navigationCommonPush$Builder0) {
        }

        static int access$1300(Builder navigationCommonPush$Builder0) {
        }

        static int access$1400(Builder navigationCommonPush$Builder0) {
        }

        static int access$1500(Builder navigationCommonPush$Builder0) {
            return navigationCommonPush$Builder0.preciseLandingState;
        }

        static int access$1600(Builder navigationCommonPush$Builder0) {
            return navigationCommonPush$Builder0.poiMode;
        }

        static int access$1700(Builder navigationCommonPush$Builder0) {
        }

        static int access$1800(Builder navigationCommonPush$Builder0) {
        }

        static int access$1900(Builder navigationCommonPush$Builder0) {
            return navigationCommonPush$Builder0.quickShotMode;
        }

        static boolean access$200(Builder navigationCommonPush$Builder0) {
        }

        static int access$2000(Builder navigationCommonPush$Builder0) {
        }

        static boolean access$300(Builder navigationCommonPush$Builder0) {
        }

        static boolean access$400(Builder navigationCommonPush$Builder0) {
        }

        static boolean access$500(Builder navigationCommonPush$Builder0) {
        }

        static boolean access$600(Builder navigationCommonPush$Builder0) {
        }

        static boolean access$700(Builder navigationCommonPush$Builder0) {
            return navigationCommonPush$Builder0.isInPOI;
        }

        static boolean access$800(Builder navigationCommonPush$Builder0) {
        }

        static boolean access$900(Builder navigationCommonPush$Builder0) {
        }

        public NavigationCommonPush build() {
        }

        public Builder setAPASMode(int v) {
            this.apasMode = v;
            return this;
        }

        public Builder setActiveTrackExecuting(boolean z) {
        }

        public Builder setActiveTrackSubMode(int v) {
        }

        public Builder setGoHomeExecuting(boolean z) {
        }

        public Builder setGoHomeState(int v) {
        }

        public Builder setHyperLapseMode(int v) {
        }

        public Builder setInAPAS(boolean z) {
        }

        public Builder setInHyperLapse(boolean z) {
        }

        public Builder setInNavigationMode(boolean z) {
            this.isInNavigationMode = z;
            return this;
        }

        public Builder setInPOI(boolean z) {
            this.isInPOI = z;
            return this;
        }

        public Builder setInPano(boolean z) {
            this.isInPano = z;
            return this;
        }

        public Builder setInPreciseLanding(boolean z) {
        }

        public Builder setInQuickShot(boolean z) {
            this.isInQuickShot = z;
            return this;
        }

        public Builder setPanoramaMode(int v) {
        }

        public Builder setPoiMode(int v) {
        }

        public Builder setPreciseLandingState(int v) {
            this.preciseLandingState = v;
            return this;
        }

        public Builder setQuickShotMode(int v) {
        }

        public Builder setTapFlyExecuting(boolean z) {
        }

        public Builder setTapFlyMode(int v) {
        }

        public Builder setVersion(long v) {
        }

        public Builder setWaiting(boolean z) {
        }
    }

    private final int activeTrackSubMode;
    private final int apasMode;
    private final int goHomeState;
    private final int hyperLapseMode;
    private final boolean isActiveTrackExecuting;
    private final boolean isGoHomeExecuting;
    private final boolean isInAPAS;
    private final boolean isInHyperLapse;
    private final boolean isInNavigationMode;
    private final boolean isInPOI;
    private final boolean isInPano;
    private final boolean isInPreciseLanding;
    private final boolean isInQuickShot;
    private final boolean isTapFlyExecuting;
    private final boolean isWaiting;
    private final int panoramaMode;
    private final int poiMode;
    private final int preciseLandingState;
    private final int quickShotMode;
    private final int tapFlyMode;
    private final long version;

    public NavigationCommonPush(Builder navigationCommonPush$Builder0) {
    }

    public int getActiveTrackSubMode() {
    }

    public int getApasMode() {
    }

    public int getGoHomeState() {
    }

    public int getHyperLapseMode() {
    }

    public int getPanoramaMode() {
    }

    public int getPoiMode() {
    }

    public int getPreciseLandingState() {
    }

    public int getQuickShotMode() {
    }

    public int getTapFlyMode() {
    }

    public long getVersion() {
    }

    public boolean isActiveTrackExecuting() {
    }

    public boolean isGoHomeExecuting() {
    }

    public boolean isInAPAS() {
    }

    public boolean isInHyperLapse() {
        return this.isInHyperLapse;
    }

    public boolean isInNavigationMode() {
    }

    public boolean isInPOI() {
    }

    public boolean isInPano() {
    }

    public boolean isInPreciseLanding() {
        return this.isInPreciseLanding;
    }

    public boolean isInQuickShot() {
        return this.isInQuickShot;
    }

    public boolean isTapFlyExecuting() {
    }

    public boolean isWaiting() {
        return this.isWaiting;
    }
}

