package com.dji.industry.pilot.missionflight.mapping.util;

import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.model.MissionInfoModel;
import com.dji.industry.pilot.data.model.missionflight.EdgePointModel;
import com.dji.industry.pilot.data.model.missionflight.Mapping2DWaylineModel;
import com.dji.industry.pilot.data.model.missionflight.Mapping3DWaylineModel;
import com.dji.industry.pilot.data.model.missionflight.MappingCameraModel;
import com.dji.industry.pilot.data.model.missionflight.MappingMissionModel;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingAdvanced2DModel;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingBasic2DModel;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingBasic3DModel;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingCameraType;
import com.dji.industry.pilot.missionflight.waypoint.utils.WaypointUtils;
import com.dji.industry.pilot.ppe.model.PPEPoint;
import com.dji.industry.pilot.ppe.model.PPEResult;
import com.dji.mapkit.core.models.DJILatLng;
import dji.common.util.LocationUtils;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import java.util.ArrayList;
import java.util.List;

public class MappingUtils {
    public static final float fHA;
    public static final float fHB;
    private static final float fHC;
    private static final float fHD;
    private static final int fHE;
    public static final float fHF;
    public static final float fHG;
    public static final float fHH;
    public static final float fHI;
    private static final int fHJ;
    private static final int fHK;
    private static final int fHL;
    private static final int fHM;
    private static final int fHN;
    public static final int fHi;
    public static final int fHj;
    public static final int fHk;
    public static final int fHl;
    public static final float fHm;
    public static final int fHn;
    public static final int fHo;
    public static final int fHp;
    public static final int fHq;
    public static final int fHr;
    public static final int fHs;
    public static final float fHt;
    public static final float fHu;
    public static final float fHv;
    public static final float fHw;
    public static final int fHx;
    public static final int fHy;
    public static final float fHz;

    public static float Wwwwwwwwww(double f, double f1) {
    }

    public static List Wwwwwwwwwwwwwwww(ArrayList arrayList0) {
        List list0 = new ArrayList();
        for(Object object0: arrayList0) {
            list0.add(new DJILatLng(((PPEPoint)object0).getLatitude(), ((PPEPoint)object0).getLongitude()));
        }
        return list0;
    }

    public static Mapping3DWaylineModel Wwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    public static void Wwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
        SharedPreferencesUtil.putString("mapping_camera_selected", mappingCameraModel0.getName(), false);
    }

    private static Mapping2DWaylineModel Wwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    public static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraType mappingCameraType0) {
    }

    private static MissionInfoModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, MissionType missionType0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Mapping2DWaylineModel mapping2DWaylineModel0) {
    }

    public static MappingCameraModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraType mappingCameraType0) {
    }

    private static PPEPoint Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgePointModel edgePointModel0) {
    }

    public static MappingMissionModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, MissionType missionType0, MappingCameraModel mappingCameraModel0) {
    }

    public static MappingAdvanced2DModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0, Mapping2DWaylineModel mapping2DWaylineModel0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Mapping2DWaylineModel mapping2DWaylineModel0, MappingBasic2DModel mappingBasic2DModel0) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, float f) {
        float f1 = 0.0f;
        int v = 0;
        while(v < list0.size() - 1) {
            PPEPoint pPEPoint0 = (PPEPoint)list0.get(v);
            ++v;
            PPEPoint pPEPoint1 = (PPEPoint)list0.get(v);
            f1 = (float)(((double)f1) + WaypointUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwww(LocationUtils.getDistanceInMeterFromTwoGPSLocations(pPEPoint0.getLatitude(), pPEPoint0.getLongitude(), pPEPoint1.getLatitude(), pPEPoint1.getLongitude()), f, 2.0));
        }
        return (int)Math.ceil(f1);
    }

    public static MappingMissionModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMissionModel mappingMissionModel0, String s) {
    }

    public static MappingBasic2DModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0, Mapping2DWaylineModel mapping2DWaylineModel0) {
        MappingBasic2DModel mappingBasic2DModel0;
        switch(com.dji.industry.pilot.missionflight.mapping.util.MappingUtils.1.fyL[missionType0.ordinal()]) {
            case 1: {
                mappingBasic2DModel0 = new MappingBasic2DModel();
                break;
            }
            case 2: {
                MappingBasic3DModel mappingBasic3DModel0 = new MappingBasic3DModel();
                mappingBasic3DModel0.Ooooooooo(((Mapping3DWaylineModel)mapping2DWaylineModel0).aaW());
                mappingBasic3DModel0.kf(((Mapping3DWaylineModel)mapping2DWaylineModel0).aaX());
                mappingBasic2DModel0 = mappingBasic3DModel0;
                break;
            }
            default: {
                mappingBasic2DModel0 = null;
            }
        }
        if(mappingBasic2DModel0 != null) {
            mappingBasic2DModel0.setAltitude(mapping2DWaylineModel0.getAltitude());
            mappingBasic2DModel0.Ooooooooooo(mapping2DWaylineModel0.aaN());
            MappingUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mapping2DWaylineModel0, mappingBasic2DModel0);
            mappingBasic2DModel0.setSpeed(mapping2DWaylineModel0.getSpeed());
            mappingBasic2DModel0.bqz().setValue(mapping2DWaylineModel0.Xs());
            mappingBasic2DModel0.aW(mapping2DWaylineModel0.aaS());
            mappingBasic2DModel0.kd(mapping2DWaylineModel0.aaT());
        }
        return mappingBasic2DModel0;
    }

    public static PPEResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Mapping2DWaylineModel mapping2DWaylineModel0, List list0, Location2D location2D0) {
    }

    public static PPEResult Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Mapping2DWaylineModel mapping2DWaylineModel0, List list0, Location2D location2D0, double f) {
    }

    public static Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMissionModel mappingMissionModel0, PPEResult pPEResult0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Mapping2DWaylineModel mapping2DWaylineModel0, MappingAdvanced2DModel mappingAdvanced2DModel0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Mapping2DWaylineModel mapping2DWaylineModel0, MappingBasic2DModel mappingBasic2DModel0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMissionModel mappingMissionModel0, PPEResult pPEResult0, SingleEmitter singleEmitter0) throws Exception {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, MappingCameraType mappingCameraType0) {
    }

    private static void am(List list0) {
    }

    public static DJILatLng an(List list0) {
    }

    public static String bqG() {
    }

    public static MappingCameraType jV(String s) {
    }

    public static void lambda$WFZizeRss08ffMsFxMhpQbJjFqM(MappingMissionModel mappingMissionModel0, PPEResult pPEResult0, SingleEmitter singleEmitter0) {
    }

    public static PPEPoint lambda$mfONfYD6I6dnymTJyG05OfJ1pSA(EdgePointModel edgePointModel0) {
    }

    class com.dji.industry.pilot.missionflight.mapping.util.MappingUtils.1 {
        static final int[] fyL;

        static {
        }
    }

}

