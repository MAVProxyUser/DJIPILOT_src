package dji.common.mission.waypointv2;

public interface WaypointV2UploadProgress {
    int getLastUploadedWaypointIndex();

    int getTotalWaypointCount();

    boolean isSummaryUploaded();
}

