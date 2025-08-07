package dji.common.mission.waypointv2.Action;

public interface ActionDownloadProgress {
    int getLastDownloadedActionIndex();

    int getTotalActionCount();
}

