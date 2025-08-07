package com.dji.industry.pilot.utils;

import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.model.MissionInfoModel;
import com.dji.industry.pilot.data.model.WaypointMissionModel;
import com.dji.industry.pilot.data.model.missionflight.MappingMissionModel;
import com.dji.industry.pilot.data.model.missionflight.StripMissionModel;
import com.dji.industry.pilot.missionflight.library.MissionDroneInfo;
import com.dji.industry.pilot.missionflight.library.widget.MissionCreateTypePopup.Source;
import com.dji.industry.reporter.Reporter;
import com.dji.industry.reporter.customized.MissionReporter;
import dji.common.mission.waypoint.WaypointMissionFinishedAction;
import java.util.HashMap;
import java.util.List;

public class MissionReportInnerUtil {
    public static void Wwwwwwwwwwww(WaypointMissionModel waypointMissionModel0) {
    }

    public static void Wwwwwwwwwwwwwwwwwww(MappingMissionModel mappingMissionModel0) {
    }

    public static void Wwwwwwwwwwwwwwwwwww(StripMissionModel stripMissionModel0) {
    }

    private static String Wwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwww(boolean z, int v) {
        HashMap hashMap0 = new HashMap();
        hashMap0.put("mission_start_result", (z ? "0" : "1"));
        hashMap0.put("mission_failed_reason", String.valueOf(v));
        Reporter.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("DPilot_mission_upload", hashMap0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0, Source missionCreateTypePopup$Source0, int v) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0, WaypointMissionFinishedAction waypointMissionFinishedAction0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0, Throwable throwable0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0, Throwable throwable0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMissionModel mappingMissionModel0, Throwable throwable0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMissionModel stripMissionModel0, Throwable throwable0) {
    }

    public static void di(List list0) {
    }

    public static void dj(List list0) {
        if(list0 == null) {
            return;
        }
        int v = list0.size();
        int v1 = 0;
        int v2 = 0;
        int v3 = 0;
        for(Object object0: list0) {
            MissionDroneInfo missionDroneInfo0 = (MissionDroneInfo)object0;
            if(missionDroneInfo0.aaz() == null || missionDroneInfo0.aaz().WM() == null) {
                continue;
            }
            switch(com.dji.industry.pilot.utils.MissionReportInnerUtil.1.fyL[missionDroneInfo0.aaz().WM().ordinal()]) {
                case 2: {
                    ++v2;
                    continue;
                }
                case 3: {
                    goto label_16;
                }
            }
            ++v1;
            continue;
        label_16:
            ++v3;
        }
        MissionReporter.Wwwww(v, v1, v2, v3);
    }

    class com.dji.industry.pilot.utils.MissionReportInnerUtil.1 {
        static final int[] fPM;
        static final int[] fyL;

        static {
            com.dji.industry.pilot.utils.MissionReportInnerUtil.1.fPM = new int[WaypointMissionFinishedAction.values().length];
            try {
                com.dji.industry.pilot.utils.MissionReportInnerUtil.1.fPM[WaypointMissionFinishedAction.NO_ACTION.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.utils.MissionReportInnerUtil.1.fPM[WaypointMissionFinishedAction.GO_HOME.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.utils.MissionReportInnerUtil.1.fPM[WaypointMissionFinishedAction.AUTO_LAND.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.utils.MissionReportInnerUtil.1.fPM[WaypointMissionFinishedAction.GO_FIRST_WAYPOINT.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.utils.MissionReportInnerUtil.1.fPM[WaypointMissionFinishedAction.CONTINUE_UNTIL_END.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            com.dji.industry.pilot.utils.MissionReportInnerUtil.1.fyL = new int[MissionType.values().length];
            try {
                com.dji.industry.pilot.utils.MissionReportInnerUtil.1.fyL[MissionType.Waypoint.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.utils.MissionReportInnerUtil.1.fyL[MissionType.Mapping2D.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.utils.MissionReportInnerUtil.1.fyL[MissionType.Mapping3D.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.utils.MissionReportInnerUtil.1.fyL[MissionType.Strip.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

