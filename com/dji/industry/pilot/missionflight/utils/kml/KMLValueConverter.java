package com.dji.industry.pilot.missionflight.utils.kml;

import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.cache.converter.PilotWaypointActionType;
import com.dji.industry.pilot.data.cache.converter.PointTurnMode;
import com.dji.industry.pilot.data.cache.converter.WaypointDroneType;
import dji.common.mission.waypoint.WaypointMissionFinishedAction;
import dji.common.mission.waypoint.WaypointMissionHeadingMode;
import dji.common.mission.waypointv2.WaypointV2MissionTypes.WaypointV2FlightPathMode;

public class KMLValueConverter {
    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionFinishedAction waypointMissionFinishedAction0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotWaypointActionType pilotWaypointActionType0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointTurnMode pointTurnMode0) {
        switch(com.dji.industry.pilot.missionflight.utils.kml.KMLValueConverter.1.fPL[pointTurnMode0.ordinal()]) {
            case 1: {
                return "Clockwise";
            }
            case 2: {
                return "Counterclockwise";
            }
            case 3: {
                return "Auto";
            }
            default: {
                return "Clockwise";
            }
        }
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointDroneType waypointDroneType0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionHeadingMode waypointMissionHeadingMode0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointV2FlightPathMode waypointV2MissionTypes$WaypointV2FlightPathMode0) {
    }

    public static boolean equals(String s, String s1) {
    }

    public static PilotWaypointActionType kd(String s) {
    }

    public static MissionType ke(String s) {
    }

    public static PointTurnMode kf(String s) {
    }

    public static WaypointMissionFinishedAction kg(String s) {
    }

    public static WaypointMissionHeadingMode kh(String s) {
    }

    public static WaypointV2FlightPathMode ki(String s) {
    }

    public static WaypointDroneType kj(String s) {
    }

    public static boolean kk(String s) {
    }

    public static int kl(String s) throws NumberFormatException {
    }

    public static double km(String s) throws NumberFormatException {
    }

    public static float kn(String s) throws NumberFormatException {
    }

    public static boolean ko(String s) {
    }

    class com.dji.industry.pilot.missionflight.utils.kml.KMLValueConverter.1 {
        static final int[] fPL;
        static final int[] fPM;
        static final int[] fPN;
        static final int[] fPO;

        static {
        }
    }

}

