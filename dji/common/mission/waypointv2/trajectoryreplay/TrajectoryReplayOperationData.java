package dji.common.mission.waypointv2.trajectoryreplay;

import androidx.core.util.ObjectsCompat;
import dji.common.mission.waypointv2.WaypointV2;
import java.util.Arrays;
import java.util.List;

public class TrajectoryReplayOperationData {
    public static final class Builder {
        private List actions;
        private int errorCode;
        private WaypointV2 newWaypoint;
        private int newestActionCount;
        private int newestWaypointCount;

        static int access$000(Builder trajectoryReplayOperationData$Builder0) {
            return trajectoryReplayOperationData$Builder0.newestWaypointCount;
        }

        static int access$100(Builder trajectoryReplayOperationData$Builder0) {
            return trajectoryReplayOperationData$Builder0.newestActionCount;
        }

        static int access$200(Builder trajectoryReplayOperationData$Builder0) {
        }

        static WaypointV2 access$300(Builder trajectoryReplayOperationData$Builder0) {
        }

        static List access$400(Builder trajectoryReplayOperationData$Builder0) {
        }

        public Builder actions(List list0) {
            this.actions = list0;
            return this;
        }

        public TrajectoryReplayOperationData build() {
        }

        public Builder errorCode(int v) {
        }

        public Builder newWaypoint(WaypointV2 waypointV20) {
        }

        public Builder newestActionCount(int v) {
            this.newestActionCount = v;
            return this;
        }

        public Builder newestWaypointCount(int v) {
        }
    }

    private List actions;
    private int errorCode;
    private WaypointV2 newWaypoint;
    private int newestActionCount;
    private int newestWaypointCount;

    private TrajectoryReplayOperationData(Builder trajectoryReplayOperationData$Builder0) {
    }

    TrajectoryReplayOperationData(Builder trajectoryReplayOperationData$Builder0, dji.common.mission.waypointv2.trajectoryreplay.TrajectoryReplayOperationData.1 trajectoryReplayOperationData$10) {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 != null && this.getClass() == object0.getClass() ? this.newestWaypointCount == ((TrajectoryReplayOperationData)object0).newestWaypointCount && this.newestActionCount == ((TrajectoryReplayOperationData)object0).newestActionCount && this.errorCode == ((TrajectoryReplayOperationData)object0).errorCode && (ObjectsCompat.equals(this.newWaypoint, ((TrajectoryReplayOperationData)object0).newWaypoint)) && (ObjectsCompat.equals(this.actions, ((TrajectoryReplayOperationData)object0).actions)) : false;
    }

    public List getActions() {
        return this.actions;
    }

    public int getErrorCode() {
    }

    public WaypointV2 getNewWaypoint() {
    }

    public int getNewestActionCount() {
    }

    public int getNewestWaypointCount() {
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(new Object[]{((int)this.newestWaypointCount), ((int)this.newestActionCount), ((int)this.errorCode), this.newWaypoint, this.actions});
    }

    @Override
    public String toString() {
        return "TrajectoryReplayOperationData{newestWaypointCount=" + this.newestWaypointCount + ", newestActionCount=" + this.newestActionCount + ", errorCode=" + this.errorCode + ", newWaypoint=" + this.newWaypoint + ", actions=" + this.actions + '}';
    }

    class dji.common.mission.waypointv2.trajectoryreplay.TrajectoryReplayOperationData.1 {
    }

}

