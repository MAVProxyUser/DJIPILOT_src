package com.dji.industry.pilot.missionflight.utils.kml;

import android.content.Context;
import android.text.TextUtils;
import com.codekidlabs.storagechooser.Content;
import com.dji.industry.pandora.Pandora;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.utils.CollectionUtil;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.cache.converter.WaypointDroneType;
import com.dji.industry.pilot.data.model.DroneHeightModel;
import com.dji.industry.pilot.data.model.DroneInfoModel;
import com.dji.industry.pilot.data.model.MissionInfoModel;
import com.dji.industry.pilot.data.model.PayloadInfoModel;
import com.dji.industry.pilot.data.model.WaylineModel;
import com.dji.industry.pilot.data.model.WaypointMissionModel;
import com.dji.industry.pilot.data.model.WaypointModel;
import com.dji.industry.pilot.data.model.missionflight.Mapping2DWaylineModel;
import com.dji.industry.pilot.data.model.missionflight.Mapping3DWaylineModel;
import com.dji.industry.pilot.data.model.missionflight.MappingMissionModel;
import com.dji.industry.pilot.data.model.missionflight.StripEdgePointModel;
import com.dji.industry.pilot.data.model.missionflight.StripMissionModel;
import com.dji.industry.pilot.data.model.missionflight.StripWaylineModel;
import com.dji.industry.pilot.missionflight.waypoint.setting.SettingUtils;
import com.dji.mapkit.core.utils.DJIGpsUtils;
import dji.common.mission.waypoint.WaypointMissionGotoWaypointMode;
import dji.common.mission.waypoint.WaypointMissionHeadingMode;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;

public class KMLUtil {
    private static final String TAG;

    private static void Kkkk(File file0) {
    }

    public static boolean Llll(String s, String s1) {
    }

    private static Document Wwwwwwwwwwwwwwwwwwww(MappingMissionModel mappingMissionModel0) throws KMLException {
        if(mappingMissionModel0 != null && mappingMissionModel0.aaz() != null && mappingMissionModel0.abg() != null) {
            MissionType missionType0 = mappingMissionModel0.aaz().WM();
            Document document0 = DocumentHelper.createDocument();
            Element element0 = document0.addElement("kml");
            element0.addNamespace("", "http://www.opengis.net/kml/2.2");
            Element element1 = element0.addElement("Document");
            element1.addElement("name").addText(mappingMissionModel0.aaz().getName());
            element1.addElement("open").addText("1");
            Element element2 = element1.addElement("ExtendedData").addNamespace("mis", "www.dji.com");
            if(missionType0 == MissionType.Mapping2D) {
                element2.addElement("mis:type").addText("Mapping2D");
            }
            else if(missionType0 == MissionType.Mapping3D) {
                element2.addElement("mis:type").addText("Mapping3D");
            }
            Element element3 = element1.addElement("Style").addAttribute("id", "fieldStyle");
            Element element4 = element3.addElement("LineStyle");
            element4.addElement("width").addText("6");
            element4.addElement("color").addText("FF1FA3F6");
            element3.addElement("PolyStyle").addElement("color").addText("4D1088F2");
            KMLUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(element1, mappingMissionModel0.abg(), mappingMissionModel0.Yv());
            return document0;
        }
        throw new KMLException("mission_kml_invalid_mission");
    }

    private static Document Wwwwwwwwwwwwwwwwwwww(StripMissionModel stripMissionModel0) throws KMLException {
    }

    private static Document Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0) {
    }

    private static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0, List list0) {
    }

    private static DroneHeightModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0) {
        DroneHeightModel droneHeightModel0 = new DroneHeightModel();
        for(Object object0: element0.elements()) {
            Element element1 = (Element)object0;
            int v = -1;
            switch(element1.getName()) {
                case "hasTakeoffHeight": {
                    v = 1;
                    break;
                }
                case "takeoffHeight": {
                    v = 2;
                    break;
                }
                case "useAbsolute": {
                    v = 0;
                }
            }
            switch(v) {
                case 0: {
                    droneHeightModel0.setUseAbsolute(Boolean.parseBoolean(element1.getTextTrim()));
                    continue;
                }
                case 1: {
                    droneHeightModel0.setHasTakeoffHeight(Boolean.parseBoolean(element1.getTextTrim()));
                    continue;
                }
                case 2: {
                    goto label_20;
                }
            }
            continue;
        label_20:
            droneHeightModel0.setTakeoffHeight(KMLValueConverter.kn(element1.getTextTrim()));
        }
        return droneHeightModel0;
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0, List list0) {
    }

    private static StripMissionModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Document document0, String s) throws KMLException {
    }

    private static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0, DroneInfoModel droneInfoModel0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0, WaylineModel waylineModel0, List list0) {
        Element element1 = element0.addElement("Placemark");
        element1.addElement("name").addText("Wayline");
        element1.addElement("description").addText("Wayline");
        element1.addElement("visibility").addText("1");
        Element element2 = element1.addElement("ExtendedData");
        element2.addNamespace("mis", "www.dji.com");
        element2.addElement("mis:altitude").addText(String.valueOf(waylineModel0.getAltitude()));
        element2.addElement("mis:autoFlightSpeed").addText(String.valueOf(waylineModel0.getAutoFlightSpeed()));
        element2.addElement("mis:actionOnFinish").addText(KMLValueConverter.Wwwwwwwwwwwwwwwwwwwwwwwwwww(waylineModel0.Xs()));
        element2.addElement("mis:headingMode").addText(KMLValueConverter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waylineModel0.getHeadingMode()));
        element2.addElement("mis:gimbalPitchMode").addText((waylineModel0.aar() ? "UsePointSetting" : "ControlledByRC"));
        element2.addElement("mis:powerSaveMode").addText(String.valueOf(waylineModel0.Xr() == WaypointMissionGotoWaypointMode.POINT_TO_POINT).toLowerCase());
        element2.addElement("mis:waypointType").addText(KMLValueConverter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waylineModel0.Xz()));
        DroneInfoModel droneInfoModel0 = waylineModel0.aan();
        if(droneInfoModel0 == null) {
            droneInfoModel0 = new DroneInfoModel();
            droneInfoModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointDroneType.COMMON);
        }
        KMLUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(element2, droneInfoModel0);
        element1.addElement("styleUrl").addText("#waylineGreenPoly");
        Element element3 = element1.addElement("LineString");
        element3.addElement("tessellate").addText("1");
        element3.addElement("altitudeMode").addText("relativeToGround");
        StringBuilder stringBuilder0 = new StringBuilder("\n");
        for(Object object0: list0) {
            WaypointModel waypointModel0 = (WaypointModel)object0;
            stringBuilder0.append(waypointModel0.getLongitude());
            stringBuilder0.append(',');
            stringBuilder0.append(waypointModel0.getLatitude());
            stringBuilder0.append(',');
            if(waypointModel0.aaD()) {
                stringBuilder0.append(waylineModel0.getAltitude());
                stringBuilder0.append("\n");
                continue;
            }
            stringBuilder0.append(waypointModel0.getAltitude());
            stringBuilder0.append("\n");
        }
        element3.addElement("coordinates").addText(stringBuilder0.toString());
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0, Mapping2DWaylineModel mapping2DWaylineModel0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0, MappingMissionModel mappingMissionModel0) throws KMLException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0, StripMissionModel stripMissionModel0) throws KMLException {
        Element element1 = element0.element("LineString");
        if(element1 != null) {
            Element element2 = element1.element("coordinates");
            if(element2 != null) {
                ArrayList arrayList0 = new ArrayList();
                String[] arr_s = element2.getTextTrim().split(" ");
                try {
                    for(int v = 0; v < arr_s.length; ++v) {
                        StripEdgePointModel stripEdgePointModel0 = new StripEdgePointModel();
                        String[] arr_s1 = arr_s[v].split(",");
                        double f = KMLValueConverter.km(arr_s1[0].trim());
                        double f1 = KMLValueConverter.km(arr_s1[1].trim());
                        if(DJIGpsUtils.Wwwwwwwwwwwwwwwwww(f1, f)) {
                            stripEdgePointModel0.setLatitude(f1);
                            stripEdgePointModel0.setLongitude(f);
                            arrayList0.add(stripEdgePointModel0);
                        }
                    }
                    stripMissionModel0.Illlllll(arrayList0);
                }
                catch(NumberFormatException unused_ex) {
                    LogUtil.saveLog("KMLUtil", "mission_list_points_loc_error");
                }
                MissionInfoModel missionInfoModel0 = stripMissionModel0.aaz();
                if((CollectionUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arrayList0)) && missionInfoModel0 != null) {
                    missionInfoModel0.setLatitude(((StripEdgePointModel)arrayList0.get(0)).getLatitude());
                    missionInfoModel0.setLongitude(((StripEdgePointModel)arrayList0.get(0)).getLongitude());
                }
                return;
            }
            throw new KMLException("mission_list_points_loc_error");
        }
        throw new KMLException("mission_list_points_loc_error");
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0, StripWaylineModel stripWaylineModel0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0, List list0) {
    }

    private static WaypointMissionModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Document document0, String s) throws KMLException {
        Element element0 = document0.getRootElement().element("Document");
        if(element0 != null && KMLUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(element0) != null) {
            if(s.length() > 60) {
                s = s.substring(0, 60);
            }
            WaypointMissionModel waypointMissionModel0 = SettingUtils.kr(s);
            MissionInfoModel missionInfoModel0 = waypointMissionModel0.aaz();
            missionInfoModel0.et("kml_thumbnail");
            List list0 = waypointMissionModel0.Yg();
            WaylineModel waylineModel0 = waypointMissionModel0.aaA();
            for(Object object0: element0.elements()) {
                Element element1 = (Element)object0;
                int v = -1;
                switch(element1.getName()) {
                    case "ExtendedData": {
                        v = 0;
                        break;
                    }
                    case "Folder": {
                        v = 2;
                        break;
                    }
                    case "Placemark": {
                        v = 1;
                    }
                }
                switch(v) {
                    case 0: {
                        goto label_24;
                    }
                    case 1: {
                        goto label_29;
                    }
                    case 2: {
                        goto label_33;
                    }
                }
                continue;
            label_24:
                Element element2 = element1.element("type");
                if(element2 != null && KMLValueConverter.ke(element2.getTextTrim()) != MissionType.Waypoint) {
                    throw new KMLException("mission_list_type_wrong");
                }
                KMLUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(element1, missionInfoModel0);
                continue;
            label_29:
                Element element3 = element1.element("description");
                if(element3 == null || (TextUtils.isEmpty(element3.getTextTrim())) || !element3.getTextTrim().equals("Poi")) {
                    continue;
                }
                KMLUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(element1, waylineModel0);
                continue;
            label_33:
                KMLUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(element1, list0);
            }
            KMLUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KMLUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(element0), waypointMissionModel0);
            if(!DJIGpsUtils.Wwwwwwwwwwwwwwwwww(waylineModel0.aao(), waylineModel0.aap()) && waylineModel0.getHeadingMode() == WaypointMissionHeadingMode.TOWARD_POINT_OF_INTEREST) {
                waylineModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionHeadingMode.AUTO);
            }
            return waypointMissionModel0;
        }
        throw new KMLException("mission_list_type_wrong");
    }

    private static MappingMissionModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Document document0, String s, MissionType missionType0) throws KMLException {
    }

    public static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, MissionType missionType0, String s) throws KMLException, DocumentException {
    }

    private static Element Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0, double f, double f1) {
        KMLUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(element0, f, f1, 50.0f);
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0, double f, double f1, float f2) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0, DroneHeightModel droneHeightModel0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0, DroneInfoModel droneInfoModel0) {
        for(Object object0: element0.elements()) {
            Element element1 = (Element)object0;
            int v = -1;
            switch(element1.getName()) {
                case "advanceSettings": {
                    v = 1;
                    break;
                }
                case "droneCameras": {
                    v = 2;
                    break;
                }
                case "droneHeight": {
                    v = 3;
                    break;
                }
                case "droneType": {
                    v = 0;
                }
            }
            switch(v) {
                case 0: {
                    droneInfoModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KMLValueConverter.kj(element1.getTextTrim()));
                    continue;
                }
                case 1: {
                    droneInfoModel0.aJ(Boolean.parseBoolean(element1.getTextTrim()));
                    continue;
                }
                case 2: {
                    droneInfoModel0.Illlllllllllll(KMLUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(element1));
                    continue;
                }
                case 3: {
                    goto label_23;
                }
            }
            continue;
        label_23:
            droneInfoModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KMLUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(element1));
        }
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0, MissionInfoModel missionInfoModel0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0, PayloadInfoModel payloadInfoModel0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0, WaylineModel waylineModel0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0, WaylineModel waylineModel0, List list0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0, WaypointMissionModel waypointMissionModel0) throws KMLException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0, Mapping2DWaylineModel mapping2DWaylineModel0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0, Mapping2DWaylineModel mapping2DWaylineModel0, List list0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0, Mapping3DWaylineModel mapping3DWaylineModel0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0, MappingMissionModel mappingMissionModel0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0, StripMissionModel stripMissionModel0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0, StripWaylineModel stripWaylineModel0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0, StripWaylineModel stripWaylineModel0, List list0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Element element0, List list0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Object object0, String s, boolean z) throws KMLException {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, String s, boolean z) throws KMLException {
    }

    public static Content bsk() {
    }

    private static String bsl() {
    }

    private static File getCacheDir() {
        File file0 = new File(Pandora.getContext().getCacheDir() + File.separator + "KMLTempFiles");
        if(!file0.exists()) {
            file0.mkdirs();
        }
        return file0;
    }
}

