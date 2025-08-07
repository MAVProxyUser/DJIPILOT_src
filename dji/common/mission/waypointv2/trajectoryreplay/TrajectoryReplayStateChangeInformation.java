package dji.common.mission.waypointv2.trajectoryreplay;

public class TrajectoryReplayStateChangeInformation {
    public static final class Builder {
        private TrajectoryReplayState curState;
        private TrajectoryReplayOperationData data;
        private TrajectoryReplayEvent event;
        private TrajectoryReplayState preState;

        static TrajectoryReplayState access$000(Builder trajectoryReplayStateChangeInformation$Builder0) {
        }

        static TrajectoryReplayState access$100(Builder trajectoryReplayStateChangeInformation$Builder0) {
        }

        static TrajectoryReplayEvent access$200(Builder trajectoryReplayStateChangeInformation$Builder0) {
        }

        static TrajectoryReplayOperationData access$300(Builder trajectoryReplayStateChangeInformation$Builder0) {
        }

        public TrajectoryReplayStateChangeInformation build() {
        }

        public Builder curState(TrajectoryReplayState trajectoryReplayState0) {
        }

        public Builder data(TrajectoryReplayOperationData trajectoryReplayOperationData0) {
        }

        public Builder event(TrajectoryReplayEvent trajectoryReplayEvent0) {
        }

        public Builder preState(TrajectoryReplayState trajectoryReplayState0) {
        }
    }

    private TrajectoryReplayState curState;
    private TrajectoryReplayOperationData data;
    private TrajectoryReplayEvent event;
    private TrajectoryReplayState preState;

    private TrajectoryReplayStateChangeInformation(Builder trajectoryReplayStateChangeInformation$Builder0) {
    }

    TrajectoryReplayStateChangeInformation(Builder trajectoryReplayStateChangeInformation$Builder0, dji.common.mission.waypointv2.trajectoryreplay.TrajectoryReplayStateChangeInformation.1 trajectoryReplayStateChangeInformation$10) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public TrajectoryReplayState getCurState() {
    }

    public TrajectoryReplayOperationData getData() {
        return this.data;
    }

    public TrajectoryReplayEvent getEvent() {
    }

    public TrajectoryReplayState getPreState() {
    }

    @Override
    public int hashCode() {
    }

    class dji.common.mission.waypointv2.trajectoryreplay.TrajectoryReplayStateChangeInformation.1 {
    }

}

