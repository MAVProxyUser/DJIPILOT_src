package com.dji.industry.pilot.missionflight.waypoint.utils;

import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pandora.utils.CollectionUtil;
import com.dji.industry.pandora.utils.DateUtil;
import com.dji.industry.pilot.data.cache.converter.CameraActionMode;
import com.dji.industry.pilot.data.cache.converter.PilotWaypointActionType;
import com.dji.industry.pilot.data.exception.WaypointException;
import com.dji.industry.pilot.data.model.MissionExecutionRecordModel;
import com.dji.industry.pilot.data.model.MissionInfoModel;
import com.dji.industry.pilot.data.model.WaylineModel;
import com.dji.industry.pilot.data.model.WaypointActionModel;
import com.dji.industry.pilot.data.model.WaypointMissionModel;
import com.dji.industry.pilot.data.model.WaypointModel;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.missionflight.common.operator.IWaypointMission;
import com.dji.industry.pilot.utils.GlobalParamsManager;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.places.DJIPlacesClient;
import com.dji.mapkit.core.places.DJIRegeocodeResult;
import dji.common.error.DJIError;
import dji.common.error.DJIMissionError;
import dji.common.mission.waypoint.Waypoint;
import dji.common.mission.waypoint.WaypointMission;
import dji.common.mission.waypoint.WaypointMissionFinishedAction;
import dji.common.mission.waypoint.WaypointMissionFlightPathMode;
import dji.common.mission.waypoint.WaypointTurnMode;
import dji.common.util.LocationUtils;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import java.util.List;

public class WaypointUtils {
    private static final String fUZ;
    private static final int fVa;
    private static final int fVb;
    private static final double fVc;
    private static final double fVd;
    private static final double fVe;
    private static final double fVf;
    private static final int fVg;
    private static final float fvB;
    private static final int fvC;
    private static final int fvD;

    private static int Lll(String s, String s1) {
    }

    public static Single Www(DJILatLng dJILatLng0) {
    }

    private static double Wwwwwwwww(double f) {
    }

    public static String Wwwwwwwww(DJIError dJIError0) {
    }

    private static String Wwwwwwwwww(DJIError dJIError0) {
        if(dJIError0 == null) {
            return null;
        }
        if(dJIError0.equals(DJIMissionError.MAX_FLIGHT_SPEED_NOT_VALID)) {
            return AndUtil.iY(0x7F1111FD);  // string:max_fly_speed_not_valid "Max Flight speed value provided is invalid"
        }
        if(dJIError0.equals(DJIMissionError.AUTO_FLIGHT_SPEED_NOT_VALID)) {
            return AndUtil.iY(0x7F110108);  // string:auto_fly_speed_not_valid "Auto flight speed value provided is invalid"
        }
        if(dJIError0.equals(DJIMissionError.REPEAT_TIME_NOT_VALID)) {
            return AndUtil.iY(0x7F1117A7);  // string:repeat_time_not_valid "Repeat time value provided is invalid"
        }
        if(dJIError0.equals(DJIMissionError.WAYPOINT_COUNT_NOT_VALID)) {
            return AndUtil.iY(0x7F112106);  // string:waypoint_count_not_valid "Waypoint count is invalid"
        }
        if(dJIError0.equals(DJIMissionError.WAYPOINT_LIST_SIZE_NOT_VALID)) {
            return AndUtil.iY(0x7F11212D);  // string:waypoint_list_size_not_valid "Waypoint list size is invalid"
        }
        if(dJIError0.equals(DJIMissionError.WAYPOINT_COORDINATE_NOT_VALID)) {
            return AndUtil.iY(0x7F112105);  // string:waypoint_coordinate_not_valid "Waypoint coordinate provided is invalid"
        }
        if(dJIError0.equals(DJIMissionError.ALTITUDE_NOT_VALID)) {
            return AndUtil.iY(0x7F1100D1);  // string:altitude_not_valid "Waypoint altitude provided is invalid"
        }
        if(dJIError0.equals(DJIMissionError.HEADING_NOT_VALID)) {
            return AndUtil.iY(0x7F110C5E);  // string:heading_not_valid "Waypoint heading provided is invalid"
        }
        if(dJIError0.equals(DJIMissionError.ACTION_REPEAT_TIME_NOT_VALID)) {
            return AndUtil.iY(0x7F11002C);  // string:action_repeat_time_not_valid "Waypoint repeat time provided is invalid"
        }
        if(dJIError0.equals(DJIMissionError.ACTION_TIMEOUT_NOT_VALID)) {
            return AndUtil.iY(0x7F11002F);  // string:action_timeout_not_valid "Waypoint action timeout provided is invalid"
        }
        if(dJIError0.equals(DJIMissionError.CORNER_RADIUS_NOT_VALID)) {
            return AndUtil.iY(0x7F110313);  // string:corner_radius_not_valid "Waypoint corner radius provided is invalid"
        }
        if(dJIError0.equals(DJIMissionError.GIMBAL_PITCH_NOT_VALID)) {
            return AndUtil.iY(0x7F110C09);  // string:gimbal_pitch_not_valid "Waypoint gimbal pitch provided is invalid"
        }
        if(dJIError0.equals(DJIMissionError.WAYPOINT_SPEED_NOT_VALID)) {
            return AndUtil.iY(0x7F11213C);  // string:waypoint_speed_not_valid "Waypoint speed provided is invalid"
        }
        if(dJIError0.equals(DJIMissionError.SHOOT_PHOTO_NOT_VALID)) {
            return AndUtil.iY(0x7F111C6F);  // string:shoot_photo_not_valid "Waypoint shoot photo distance provided is invalid"
        }
        if(dJIError0.equals(DJIMissionError.STAY_ACTION_NOT_VALID)) {
            return AndUtil.iY(0x7F111DD8);  // string:stay_action_not_valid "Waypoint stay action param provided is invalid"
        }
        return dJIError0.equals(DJIMissionError.ROTATE_AIRCRAFT_ACTION_NOT_VALID) ? AndUtil.iY(0x7F1117BD) : AndUtil.iY(0x7F11135F);  // string:rotate_aircraft_action_not_valid "Waypoint rotate aircraft action param provided 
                                                                                                                                      // is invalid"
    }

    private static boolean Wwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0) {
    }

    public static int Wwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0) {
    }

    public static double Wwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0) {
    }

    public static int Wwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0) {
    }

    public static int Wwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0) {
    }

    public static int Wwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2) {
    }

    private static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionModel waypointActionModel0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaylineModel waylineModel0) {
    }

    private static WaypointException Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, float f) {
    }

    public static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointModel waypointModel0, float f) {
        return waypointModel0.aaD() ? f : waypointModel0.getAltitude();
    }

    private static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, DJILatLng dJILatLng0, int v, double f, float f1) {
        if(list0 != null && dJILatLng0 != null) {
            double f2 = LocationUtils.getDistanceInMeterFromTwoGPSLocations(dJILatLng0.getLatitude(), dJILatLng0.getLongitude(), ((WaypointModel)list0.get(v)).getLatitude(), ((WaypointModel)list0.get(v)).getLongitude());
            double f3 = dJILatLng0.getAltitude() - ((double)WaypointUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((WaypointModel)list0.get(v)), f1));
            double f4 = Math.sqrt(f2 * f2 + f3 * f3);
            if(v > 0) {
                WaypointModel waypointModel0 = (WaypointModel)list0.get(v - 1);
                if((waypointModel0.getSpeed() > 0.0f)) {
                    f = (double)waypointModel0.getSpeed();
                }
            }
            return (float)(0.0 + WaypointUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwww(f4, f, 2.0));
        }
        return 0.0f;
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0, int v) {
        int v1 = 0;
        if((WaypointUtils.Wwwwwwwwwwwwww(waypointMissionModel0)) && v >= 0 && v < waypointMissionModel0.Yg().size()) {
            List list0 = waypointMissionModel0.Yg();
            int v2 = 0;
            while(v1 <= v) {
                WaypointModel waypointModel0 = (WaypointModel)list0.get(v1);
                if(CollectionUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointModel0.getActions())) {
                    for(Object object0: waypointModel0.getActions()) {
                        if(((WaypointActionModel)object0).XE() != PilotWaypointActionType.START_TAKE_PHOTO) {
                            continue;
                        }
                        ++v2;
                    }
                }
                ++v1;
            }
            return v2;
        }
        return 0;
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0, int v, int v1) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0, DJILatLng dJILatLng0, int v, int v1) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0, DJILatLng dJILatLng0, int v, int v1, boolean z) {
        double f3;
        double f2;
        double f = z ? 0.0 : ((double)WaypointUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointMissionModel0, dJILatLng0, v, v1));
        if(waypointMissionModel0 != null && waypointMissionModel0.aaA() != null && waypointMissionModel0.aaA().Xs() == WaypointMissionFinishedAction.GO_FIRST_WAYPOINT) {
            WaypointModel waypointModel0 = (WaypointModel)waypointMissionModel0.Yg().get(v1 - 1);
            WaypointModel waypointModel1 = (WaypointModel)waypointMissionModel0.Yg().get(0);
            float f1 = waypointModel0.getSpeed() > 0.0f ? waypointModel0.getSpeed() : waypointMissionModel0.aaA().getAutoFlightSpeed();
            if(z) {
                f2 = LocationUtils.getDistanceInMeterFromTwoGPSLocations(dJILatLng0.getLatitude(), dJILatLng0.getLongitude(), waypointModel1.getLatitude(), waypointModel1.getLongitude());
                f3 = dJILatLng0.getAltitude() - ((double)WaypointUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointModel1, waypointMissionModel0.aaA().getAltitude()));
            }
            else {
                f2 = LocationUtils.getDistanceInMeterFromTwoGPSLocations(waypointModel0.getLatitude(), waypointModel0.getLongitude(), waypointModel1.getLatitude(), waypointModel1.getLongitude());
                float f4 = waypointMissionModel0.aaA().getAltitude();
                f3 = (double)(WaypointUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointModel0, f4) - WaypointUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointModel1, f4));
            }
            f += WaypointUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Math.sqrt(f2 * f2 + f3 * f3), f1, 2.0);
        }
        return (int)Math.ceil(f);
    }

    public static WaypointException Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0, int v, double f, double f1, double f2, double f3) {
    }

    private static WaypointException Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, double f, double f1, double f2, double f3) {
    }

    public static WaypointMissionModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0, String s) {
    }

    public static WaypointMissionModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMission waypointMission0, String s) {
    }

    private static WaypointModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Waypoint waypoint0) {
    }

    public static IWaypointMission Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0, MissionExecutionRecordModel missionExecutionRecordModel0, boolean z) {
    }

    public static IWaypointMission Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0, MissionExecutionRecordModel missionExecutionRecordModel0, boolean z, float f) {
    }

    private static Waypoint Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointModel waypointModel0, WaylineModel waylineModel0) {
        Waypoint waypoint0 = new Waypoint(waypointModel0.getLatitude(), waypointModel0.getLongitude(), WaypointUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointModel0, waylineModel0.getAltitude()));
        if(CollectionUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointModel0.getActions())) {
            waypoint0.waypointActions = WaypointUtils.aY(waypointModel0.getActions());
        }
        waypoint0.heading = waypointModel0.getHeading();
        if(waylineModel0.getFlightPathMode() == WaypointMissionFlightPathMode.CURVED && ((((double)waypointModel0.getCornerRadius()) >= 0.2))) {
            waypoint0.cornerRadiusInMeters = waypointModel0.getCornerRadius();
        }
        if(waypointModel0.aaE() > 0) {
            waypoint0.actionTimeoutInSeconds = waypointModel0.aaE();
        }
        if(waypointModel0.XY() == CameraActionMode.FixedDistance) {
            waypoint0.shootPhotoDistanceInterval = waypointModel0.aaF();
        }
        else if(waypointModel0.XY() == CameraActionMode.FixedTime) {
            waypoint0.shootPhotoTimeInterval = waypointModel0.aaF();
        }
        if((waypointModel0.getSpeed() > 0.0f)) {
            waypoint0.speed = waypointModel0.getSpeed();
        }
        if(waylineModel0.aar()) {
            waypoint0.gimbalPitch = waypointModel0.getGimbalPitch();
        }
        if(waypointModel0.XW() != null) {
            waypoint0.turnMode = WaypointTurnMode.find(waypointModel0.XW().value());
        }
        return waypoint0;
    }

    private static Waypoint Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointModel waypointModel0, WaylineModel waylineModel0, Waypoint waypoint0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0, String s, String s1) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPlacesClient dJIPlacesClient0, SingleEmitter singleEmitter0) throws Exception {
        dJIPlacesClient0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.WaypointUtils.6_T-fgEXm9A7kK43T53-2c9Wn50(singleEmitter0));
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0, DJIRegeocodeResult dJIRegeocodeResult0) {
        if(!singleEmitter0.isDisposed()) {
            String s = "";
            if(dJIRegeocodeResult0 != null) {
                if(dJIRegeocodeResult0.getRegion() != null) {
                    s = dJIRegeocodeResult0.getRegion();
                }
                if(dJIRegeocodeResult0.getCity() != null) {
                    s = s + dJIRegeocodeResult0.getCity();
                }
                if(dJIRegeocodeResult0.getDistrict() != null) {
                    s = s + dJIRegeocodeResult0.getDistrict();
                }
            }
            singleEmitter0.onSuccess(s);
        }
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionRecordModel missionExecutionRecordModel0, int v) {
        return missionExecutionRecordModel0 != null && missionExecutionRecordModel0.WW() > 0 && missionExecutionRecordModel0.WW() < v && (Location2D.Wwwwwwwwwwwwwwwwww(missionExecutionRecordModel0.WR(), missionExecutionRecordModel0.WS()));
    }

    public static WaypointTurnMode X(int v, int v1) {
    }

    private static List aY(List list0) {
    }

    private static List aZ(List list0) {
    }

    public static double ba(List list0) {
    }

    private static void bb(List list0) {
        if(CollectionUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0)) {
            for(Object object0: list0) {
                ((WaypointModel)object0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
                WaypointUtils.bc(((WaypointModel)object0).getActions());
            }
        }
    }

    private static void bc(List list0) {
    }

    private static int bvH() {
        return WaypointUtils.Lll(GlobalParamsManager.getInstance().bNB(), "03.03.03") < 0 ? 2000 : 5000;
    }

    public static void lambda$6_T-fgEXm9A7kK43T53-2c9Wn50(SingleEmitter singleEmitter0, DJIRegeocodeResult dJIRegeocodeResult0) {
    }

    public static void lambda$MxseXztqyDWx0kIXQJ257UkuGTc(DJIPlacesClient dJIPlacesClient0, SingleEmitter singleEmitter0) {
        WaypointUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIPlacesClient0, singleEmitter0);
    }

    public static String ug(int v) {
    }

    public static String uh(int v) {
        StringBuilder stringBuilder0 = new StringBuilder();
        int[] arr_v = DateUtil.jl(v);
        if(arr_v[2] > 0) {
            stringBuilder0.append(arr_v[2]);
            stringBuilder0.append(" h ");
        }
        if(arr_v[1] > 0) {
            stringBuilder0.append(arr_v[1]);
            stringBuilder0.append(" min ");
        }
        if(arr_v[0] >= 0) {
            stringBuilder0.append(arr_v[0]);
            stringBuilder0.append(" s");
        }
        return stringBuilder0.toString();
    }

    class com.dji.industry.pilot.missionflight.waypoint.utils.WaypointUtils.1 {
        static final int[] fPO;

        static {
        }
    }

}

