package dji.common.mission.waypointv2;

public interface WaypointV2DownloadProgress {
    int getLastDownloadedWaypointIndex();

    int getTotalWaypointCount();

    boolean isSummaryDownloaded();
}

