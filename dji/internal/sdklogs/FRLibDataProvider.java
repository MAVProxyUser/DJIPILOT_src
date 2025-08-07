package dji.internal.sdklogs;

import com.dji.mapkit.core.models.DJILatLng;
import dji.common.mission.waypoint.WaypointMission;
import dji.fr.inject.FRLibToP3Injectable;
import dji.fr.model.DJIProductVerModel.DJIVerModel;
import dji.internal.geofeature.flyforbid.Utils;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.config.P3.ProductType;
import dji.sdk.base.BaseComponent;
import java.util.ArrayList;

public class FRLibDataProvider implements FRLibToP3Injectable {
    private void addVerModelToList(ArrayList arrayList0, DJIVerModel dJIProductVerModel$DJIVerModel0) {
        if(dJIProductVerModel$DJIVerModel0 != null) {
            arrayList0.add(dJIProductVerModel$DJIVerModel0);
        }
    }

    private ArrayList collectAircraftFirmwareVersion() {
    }

    private DJIVerModel createDJIVerModel(BaseComponent baseComponent0, DeviceType deviceType0) {
    }

    @Override  // dji.fr.inject.FRLibToP3Injectable
    public String getActivePlaneName(ProductType productType0) {
    }

    @Override  // dji.fr.inject.FRLibToP3Injectable
    public String getAppBetaVersion() {
    }

    @Override  // dji.fr.inject.FRLibToP3Injectable
    public String getAppVersion() {
    }

    @Override  // dji.fr.inject.FRLibToP3Injectable
    public String getDJIMemberManager_getUID() {
        return Utils.getUserId();
    }

    @Override  // dji.fr.inject.FRLibToP3Injectable
    public String getDJIMemberManager_getUserInputEmail() {
    }

    @Override  // dji.fr.inject.FRLibToP3Injectable
    public boolean getDJIMemberManager_isLogin() {
    }

    @Override  // dji.fr.inject.FRLibToP3Injectable
    public DJILatLng getLastKnownLocation() {
    }

    @Override  // dji.fr.inject.FRLibToP3Injectable
    public WaypointMission getLoadedMission() {
    }

    @Override  // dji.fr.inject.FRLibToP3Injectable
    public ProductType getProductTypeByName(String s) {
    }

    private static String getSenderTypeString(int v) {
    }

    @Override  // dji.fr.inject.FRLibToP3Injectable
    public ArrayList getVersionList(ProductType productType0) {
    }

    @Override  // dji.fr.inject.FRLibToP3Injectable
    public void handleTokenInvalid() {
    }

    @Override  // dji.fr.inject.FRLibToP3Injectable
    public void setLastLevel(String s, String s1) {
    }

    class dji.internal.sdklogs.FRLibDataProvider.1 {
        static final int[] $SwitchMap$dji$midware$data$config$P3$DeviceType;

        static {
        }
    }

}

