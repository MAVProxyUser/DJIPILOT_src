package com.dji.industry.pilot.missionflight.strip.util;

import android.location.Location;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.model.MissionInfoModel;
import com.dji.industry.pilot.data.model.missionflight.MappingCameraModel;
import com.dji.industry.pilot.data.model.missionflight.StripMissionModel;
import com.dji.industry.pilot.data.model.missionflight.StripWaylineModel;
import com.dji.industry.pilot.missionflight.strip.setting.model.StripAdvancedModel;
import com.dji.industry.pilot.missionflight.strip.setting.model.StripBasicModel;
import com.dji.industry.pilot.missionflight.strip.setting.model.StripCameraType;
import com.dji.industry.pilot.ppe.PPE;
import com.dji.industry.pilot.ppe.model.DjiLatLng;
import com.dji.industry.pilot.ppe.model.PPEPoint;
import com.dji.industry.pilot.ppe.model.StripMapModel.Area;
import com.dji.industry.pilot.ppe.model.StripPPEArea;
import com.dji.industry.pilot.ppe.model.StripPPEEdge;
import com.dji.industry.pilot.ppe.model.StripPPEResult;
import java.util.ArrayList;
import java.util.List;

public class StripUtils {
    private static final String TAG;
    public static final float fHA;
    public static final float fHB;
    public static final float fHt;
    public static final float fHu;
    public static final float fHv;
    public static final float fHw;
    public static final int fHx;
    public static final int fHy;
    public static final float fHz;
    private static final float fKB;
    private static final float fKC;
    private static final int fKD;
    private static final int fKE;
    private static final int fKF;
    private static final int fKG;
    private static final int fKH;
    private static final int fKI;
    private static final int fKJ;

    static {
    }

    public static StripPPEArea Q(int v, int v1) {
        return PPE.nativePlanStripSetStartPoint(v, v1);
    }

    private static StripWaylineModel Wwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    public static float Wwwwwwwwww(double f, double f1) {
    }

    public static void Wwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    public static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraType stripCameraType0) {
        return stripCameraType0 == StripCameraType.GD610 ? 3.0f : 2.5f;
    }

    private static MissionInfoModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, MissionType missionType0) {
        MissionInfoModel missionInfoModel0 = new MissionInfoModel();
        missionInfoModel0.setName(s);
        missionInfoModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionType0);
        missionInfoModel0.setCreateTime(System.currentTimeMillis());
        missionInfoModel0.O00000000(System.currentTimeMillis());
        missionInfoModel0.aP(false);
        return missionInfoModel0;
    }

    public static StripMissionModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, MissionType missionType0, MappingCameraModel mappingCameraModel0) {
        StripMissionModel stripMissionModel0 = new StripMissionModel();
        stripMissionModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, missionType0));
        stripMissionModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripUtils.Wwwwwwww(mappingCameraModel0));
        return stripMissionModel0;
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripWaylineModel stripWaylineModel0) {
        if(stripWaylineModel0 != null) {
            stripWaylineModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
        }
    }

    public static MappingCameraModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraType stripCameraType0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, float f) {
    }

    public static StripAdvancedModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0, StripWaylineModel stripWaylineModel0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripWaylineModel stripWaylineModel0, StripBasicModel stripBasicModel0) {
        if(stripWaylineModel0 != null && stripWaylineModel0.aaR() != null) {
            String s = stripWaylineModel0.aaR().getName();
            stripBasicModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
            StripCameraType[] arr_stripCameraType = StripCameraType.values();
            for(int v = 0; v < arr_stripCameraType.length; ++v) {
                StripCameraType stripCameraType0 = arr_stripCameraType[v];
                if((stripCameraType0.getNameStr().equals(s)) && stripCameraType0 != StripCameraType.OTHER) {
                    stripBasicModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripCameraType0);
                    break;
                }
            }
            if(stripBasicModel0.bsb() == null) {
                stripBasicModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraType.OTHER);
                stripBasicModel0.Wwwwwwwww(stripWaylineModel0.aaR());
            }
        }
    }

    public static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DjiLatLng djiLatLng0, DjiLatLng djiLatLng1) {
        float[] arr_f = new float[1];
        Location.distanceBetween(djiLatLng0.latitude, djiLatLng0.longitude, djiLatLng1.latitude, djiLatLng1.longitude, arr_f);
        return arr_f[0];
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Area stripMapModel$Area0, float f) {
    }

    public static StripMissionModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMissionModel stripMissionModel0, String s) {
    }

    public static StripBasicModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0, StripWaylineModel stripWaylineModel0) {
    }

    public static DjiLatLng Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PPEPoint pPEPoint0) {
        return new DjiLatLng(pPEPoint0.getLatitude(), pPEPoint0.getLongitude(), pPEPoint0.getFlag());
    }

    private static StripPPEResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripPPEEdge stripPPEEdge0, StripPPEArea stripPPEArea0) {
    }

    public static StripPPEResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, StripMissionModel stripMissionModel0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripWaylineModel stripWaylineModel0, StripAdvancedModel stripAdvancedModel0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripWaylineModel stripWaylineModel0, StripBasicModel stripBasicModel0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, StripCameraType stripCameraType0) {
        return ("Phantom 4 Camera".equals(s)) && stripCameraType0 == StripCameraType.P4 || ("Phantom 4 Professional Camera".equals(s)) && stripCameraType0 == StripCameraType.P4P || ("Phantom 4 Advanced Camera".equals(s)) && stripCameraType0 == StripCameraType.P4A || ("Phantom 4 Pro V2.0 Camera".equals(s)) && stripCameraType0 == StripCameraType.P4PV2 || ("Phantom 4 RTK Camera".equals(s)) && stripCameraType0 == StripCameraType.P4R;
    }

    public static List aL(List list0) {
    }

    public static List aM(List list0) {
    }

    public static ArrayList aN(List list0) {
    }

    public static List aO(List list0) {
    }

    private static void am(List list0) {
    }

    public static String bqG() {
    }

    public static StripCameraType kc(String s) {
        switch(s) {
            case "Phantom 4 Advanced Camera": {
                return StripCameraType.P4A;
            }
            case "Phantom 4 Camera": {
                return StripCameraType.P4;
            }
            case "Phantom 4 Pro V2.0 Camera": {
                return StripCameraType.P4PV2;
            }
            case "Phantom 4 Professional Camera": {
                return StripCameraType.P4P;
            }
            case "Phantom 4 RTK Camera": {
                return StripCameraType.P4R;
            }
            default: {
                return StripCameraType.P4;
            }
        }
    }
}

