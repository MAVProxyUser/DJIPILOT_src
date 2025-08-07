package dji.common.mission.waypoint;

public class WaypointDownloadProgress {
    public @interface InitialValue {
    }

    public static final int UNKNOWN;
    public int downloadedWaypointIndex;
    public boolean isSummaryDownloaded;
    public int totalWaypointCount;

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 == null ? false : ((object0 instanceof WaypointDownloadProgress)) && ((WaypointDownloadProgress)object0).downloadedWaypointIndex == this.downloadedWaypointIndex && ((WaypointDownloadProgress)object0).isSummaryDownloaded == this.isSummaryDownloaded && ((WaypointDownloadProgress)object0).totalWaypointCount == this.totalWaypointCount;
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

