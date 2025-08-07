package dji.common.mission.waypointv2.Action;

public interface ActionUploadProgress {
    int getLastUploadedWaypointIndex();

    int getTotalActionCount();
}

