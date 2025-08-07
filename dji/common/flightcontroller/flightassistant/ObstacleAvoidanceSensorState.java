package dji.common.flightcontroller.flightassistant;

public class ObstacleAvoidanceSensorState {
    public static final class Builder {
        private boolean backObstacleAvoidanceEnable;
        private boolean backObstacleAvoidanceWorking;
        private boolean downObstacleAvoidanceEnable;
        private boolean downObstacleAvoidanceWorking;
        private boolean frontObstacleAvoidanceEnable;
        private boolean frontObstacleAvoidanceWorking;
        private boolean horizontalObstacleAvoidanceEnable;
        private boolean horizontalObstacleAvoidanceWorking;
        private boolean leftObstacleAvoidanceEnable;
        private boolean leftObstacleAvoidanceWorking;
        private boolean rightObstacleAvoidanceEnable;
        private boolean rightObstacleAvoidanceWorking;
        private boolean upObstacleAvoidanceEnable;
        private boolean upObstacleAvoidanceWorking;
        private boolean verticalObstacleAvoidanceEnable;
        private boolean verticalObstacleAvoidanceWorking;

        static boolean access$000(Builder obstacleAvoidanceSensorState$Builder0) {
            return obstacleAvoidanceSensorState$Builder0.upObstacleAvoidanceWorking;
        }

        static boolean access$100(Builder obstacleAvoidanceSensorState$Builder0) {
        }

        static boolean access$1000(Builder obstacleAvoidanceSensorState$Builder0) {
        }

        static boolean access$1100(Builder obstacleAvoidanceSensorState$Builder0) {
        }

        static boolean access$1200(Builder obstacleAvoidanceSensorState$Builder0) {
            return obstacleAvoidanceSensorState$Builder0.frontObstacleAvoidanceEnable;
        }

        static boolean access$1300(Builder obstacleAvoidanceSensorState$Builder0) {
        }

        static boolean access$1400(Builder obstacleAvoidanceSensorState$Builder0) {
        }

        static boolean access$1500(Builder obstacleAvoidanceSensorState$Builder0) {
        }

        static boolean access$200(Builder obstacleAvoidanceSensorState$Builder0) {
        }

        static boolean access$300(Builder obstacleAvoidanceSensorState$Builder0) {
            return obstacleAvoidanceSensorState$Builder0.backObstacleAvoidanceWorking;
        }

        static boolean access$400(Builder obstacleAvoidanceSensorState$Builder0) {
        }

        static boolean access$500(Builder obstacleAvoidanceSensorState$Builder0) {
        }

        static boolean access$600(Builder obstacleAvoidanceSensorState$Builder0) {
        }

        static boolean access$700(Builder obstacleAvoidanceSensorState$Builder0) {
        }

        static boolean access$800(Builder obstacleAvoidanceSensorState$Builder0) {
        }

        static boolean access$900(Builder obstacleAvoidanceSensorState$Builder0) {
        }

        public Builder backObstacleAvoidanceEnable(boolean z) {
        }

        public Builder backObstacleAvoidanceWorking(boolean z) {
        }

        public ObstacleAvoidanceSensorState build() {
        }

        public Builder downObstacleAvoidanceEnable(boolean z) {
        }

        public Builder downObstacleAvoidanceWorking(boolean z) {
        }

        public Builder frontObstacleAvoidanceEnable(boolean z) {
        }

        public Builder frontObstacleAvoidanceWorking(boolean z) {
        }

        public Builder horizontalObstacleAvoidanceEnable(boolean z) {
        }

        public Builder horizontalObstacleAvoidanceWorking(boolean z) {
            this.horizontalObstacleAvoidanceWorking = z;
            return this;
        }

        public Builder leftObstacleAvoidanceEnable(boolean z) {
        }

        public Builder leftObstacleAvoidanceWorking(boolean z) {
            this.leftObstacleAvoidanceWorking = z;
            return this;
        }

        public Builder rightObstacleAvoidanceEnable(boolean z) {
        }

        public Builder rightObstacleAvoidanceWorking(boolean z) {
        }

        public Builder upObstacleAvoidanceEnable(boolean z) {
        }

        public Builder upObstacleAvoidanceWorking(boolean z) {
            this.upObstacleAvoidanceWorking = z;
            return this;
        }

        public Builder verticalObstacleAvoidanceEnable(boolean z) {
        }

        public Builder verticalObstacleAvoidanceWorking(boolean z) {
        }
    }

    private boolean backObstacleAvoidanceEnable;
    private boolean backObstacleAvoidanceWorking;
    private boolean downObstacleAvoidanceEnable;
    private boolean downObstacleAvoidanceWorking;
    private boolean frontObstacleAvoidanceEnable;
    private boolean frontObstacleAvoidanceWorking;
    private boolean horizontalObstacleAvoidanceEnable;
    private boolean horizontalObstacleAvoidanceWorking;
    private boolean leftObstacleAvoidanceEnable;
    private boolean leftObstacleAvoidanceWorking;
    private boolean rightObstacleAvoidanceEnable;
    private boolean rightObstacleAvoidanceWorking;
    private boolean upObstacleAvoidanceEnable;
    private boolean upObstacleAvoidanceWorking;
    private boolean verticalObstacleAvoidanceEnable;
    private boolean verticalObstacleAvoidanceWorking;

    private ObstacleAvoidanceSensorState(Builder obstacleAvoidanceSensorState$Builder0) {
    }

    ObstacleAvoidanceSensorState(Builder obstacleAvoidanceSensorState$Builder0, dji.common.flightcontroller.flightassistant.ObstacleAvoidanceSensorState.1 obstacleAvoidanceSensorState$10) {
    }

    public boolean areObstacleAvoidanceSensorsInHorizontalDirectionEnabled() {
    }

    public boolean areObstacleAvoidanceSensorsInHorizontalDirectionWorking() {
    }

    public boolean areObstacleAvoidanceSensorsInVerticalDirectionEnabled() {
    }

    public boolean areObstacleAvoidanceSensorsInVerticalDirectionWorking() {
    }

    public boolean isBackwardObstacleAvoidanceSensorEnabled() {
    }

    public boolean isBackwardObstacleAvoidanceSensorWorking() {
        return this.backObstacleAvoidanceWorking;
    }

    public boolean isDownwardObstacleAvoidanceSensorEnabled() {
    }

    public boolean isDownwardObstacleAvoidanceSensorWorking() {
    }

    public boolean isForwardObstacleAvoidanceSensorEnabled() {
        return this.frontObstacleAvoidanceEnable;
    }

    public boolean isForwardObstacleAvoidanceSensorWorking() {
    }

    public boolean isLeftSideObstacleAvoidanceSensorEnabled() {
    }

    public boolean isLeftSideObstacleAvoidanceSensorWorking() {
        return this.leftObstacleAvoidanceWorking;
    }

    public boolean isRightSideObstacleAvoidanceSensorEnabled() {
    }

    public boolean isRightSideObstacleAvoidanceSensorWorking() {
    }

    public boolean isUpwardObstacleAvoidanceSensorEnabled() {
        return this.upObstacleAvoidanceEnable;
    }

    public boolean isUpwardObstacleAvoidanceSensorWorking() {
        return this.upObstacleAvoidanceWorking;
    }

    @Override
    public String toString() {
    }

    class dji.common.flightcontroller.flightassistant.ObstacleAvoidanceSensorState.1 {
    }

}

