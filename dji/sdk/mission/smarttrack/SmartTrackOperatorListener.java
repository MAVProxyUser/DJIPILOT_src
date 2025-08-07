package dji.sdk.mission.smarttrack;

import dji.common.flightcontroller.flightassistant.SmartTrackInfo;
import java.util.List;

public interface SmartTrackOperatorListener {
    void onInfoUpdate(SmartTrackInfo arg1);

    void onTargetInfoUpdate(List arg1);
}

