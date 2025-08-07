package dji.common.mission.waypoint;

public class WaypointUploadProgress {
    public @interface InitialValue {
    }

    public static final int UNKNOWN;
    public boolean isSummaryUploaded;
    public int totalWaypointCount;
    public int uploadedWaypointIndex;

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
        return (this.uploadedWaypointIndex * 0x1F + this.totalWaypointCount) * 0x1F + this.isSummaryUploaded;
    }

    @Override
    public String toString() {
    }
}

