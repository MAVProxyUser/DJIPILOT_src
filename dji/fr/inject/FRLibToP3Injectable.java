package dji.fr.inject;

import com.dji.mapkit.core.models.DJILatLng;
import dji.common.mission.waypoint.WaypointMission;
import dji.midware.data.config.P3.ProductType;
import java.util.ArrayList;

public interface FRLibToP3Injectable {
    String getActivePlaneName(ProductType arg1);

    String getAppBetaVersion();

    String getAppVersion();

    String getDJIMemberManager_getUID();

    String getDJIMemberManager_getUserInputEmail();

    boolean getDJIMemberManager_isLogin();

    DJILatLng getLastKnownLocation();

    WaypointMission getLoadedMission();

    ProductType getProductTypeByName(String arg1);

    ArrayList getVersionList(ProductType arg1);

    void handleTokenInvalid();

    void setLastLevel(String arg1, String arg2);
}

