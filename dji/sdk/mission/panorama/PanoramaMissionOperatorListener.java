package dji.sdk.mission.panorama;

import dji.common.mission.panorama.PanoramaMissionEvent;

public interface PanoramaMissionOperatorListener {
    void onExecutionUpdate(PanoramaMissionEvent arg1);
}

