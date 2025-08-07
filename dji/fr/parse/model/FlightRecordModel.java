package dji.fr.parse.model;

import dji.midware.data.model.P3.DataCenterGetPushBatteryCommon;
import dji.midware.data.model.P3.DataFlycGetPushDeformStatus;
import dji.midware.data.model.P3.DataFlycGetPushSmartBattery;
import dji.midware.data.model.P3.DataFlycSetJoyStickParams;
import dji.midware.data.model.P3.DataGimbalGetPushParams;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.data.model.P3.DataOsdGetPushHome;
import dji.midware.data.model.P3.DataRcGetPushGpsInfo;
import dji.midware.data.model.P3.DataRcGetPushParams;

public class FlightRecordModel {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DataType extends Enum {
        public static final enum DataType ADSB_FLIGHT;
        public static final enum DataType ADSB_ORIGINAL;
        public static final enum DataType APP_GPS;
        public static final enum DataType APP_JOYSTICK;
        public static final enum DataType APP_LOW_FREQ_CUSTOM;
        public static final enum DataType APP_OPERATION;
        public static final enum DataType APP_SERIOUS;
        public static final enum DataType APP_TIP;
        public static final enum DataType APP_WARN;
        public static final enum DataType CAMERA_INFO;
        public static final enum DataType CENTER_BATTERY;
        public static final enum DataType CUSTOM;
        public static final enum DataType DEFORM;
        public static final enum DataType END;
        public static final enum DataType FIRMWARE;
        public static final enum DataType FLYFORBID_DB_UUID;
        public static final enum DataType FLY_SAFE_LIMIT_INFO;
        public static final enum DataType GIMBAL;
        public static final enum DataType GS_MISSION_EVENT;
        public static final enum DataType GS_MISSION_STATUS;
        public static final enum DataType HOME;
        public static final enum DataType MC_PARAM;
        public static final enum DataType NAVIGATION_GROUP_DATA;
        public static final enum DataType OFDM_DEBUG;
        public static final enum DataType OSD;
        public static final enum DataType OSD_AG;
        public static final enum DataType OSD_RTK;
        public static final enum DataType OTHER;
        public static final enum DataType RC;
        public static final enum DataType RC_DEBUG;
        public static final enum DataType RC_GPS;
        public static final enum DataType RECOVER;
        public static final enum DataType SMART_BATTERY;
        public static final enum DataType SMART_BATTERY_GROUP;
        public static final enum DataType VIRTUAL_STICK;
        public static final enum DataType VISION_GROUP;
        public static final enum DataType VISION_WARN;
        public static final enum DataType WAYPOINT_DOWNLOAD_INDEX;
        public static final enum DataType WAYPOINT_MISSION_DOWNLOAD_SUMMARY;
        public static final enum DataType WAYPOINT_MISSION_UPLOAD_SUMMARY;
        public static final enum DataType WAYPOINT_UPLOAD_INDEX;
        private int data;
        private static final DataType[] jhk;

        static {
            DataType.OSD = new DataType("OSD", 0, 1);
            DataType.HOME = new DataType("HOME", 1, 2);
            DataType.GIMBAL = new DataType("GIMBAL", 2, 3);
            DataType.RC = new DataType("RC", 3, 4);
            DataType.CUSTOM = new DataType("CUSTOM", 4, 5);
            DataType.DEFORM = new DataType("DEFORM", 5, 6);
            DataType.CENTER_BATTERY = new DataType("CENTER_BATTERY", 6, 7);
            DataType.SMART_BATTERY = new DataType("SMART_BATTERY", 7, 8);
            DataType.APP_TIP = new DataType("APP_TIP", 8, 9);
            DataType.APP_WARN = new DataType("APP_WARN", 9, 10);
            DataType.RC_GPS = new DataType("RC_GPS", 10, 11);
            DataType.RC_DEBUG = new DataType("RC_DEBUG", 11, 12);
            DataType.RECOVER = new DataType("RECOVER", 12, 13);
            DataType.APP_GPS = new DataType("APP_GPS", 13, 14);
            DataType.FIRMWARE = new DataType("FIRMWARE", 14, 15);
            DataType.OFDM_DEBUG = new DataType("OFDM_DEBUG", 15, 16);
            DataType.VISION_GROUP = new DataType("VISION_GROUP", 16, 17);
            DataType.VISION_WARN = new DataType("VISION_WARN", 17, 18);
            DataType.MC_PARAM = new DataType("MC_PARAM", 18, 19);
            DataType.APP_OPERATION = new DataType("APP_OPERATION", 19, 20);
            DataType.OSD_AG = new DataType("OSD_AG", 20, 21);
            DataType.SMART_BATTERY_GROUP = new DataType("SMART_BATTERY_GROUP", 21, 22);
            DataType.OSD_RTK = new DataType("OSD_RTK", 22, 23);
            DataType.APP_SERIOUS = new DataType("APP_SERIOUS", 23, 24);
            DataType.CAMERA_INFO = new DataType("CAMERA_INFO", 24, 25);
            DataType.ADSB_FLIGHT = new DataType("ADSB_FLIGHT", 25, 26);
            DataType.ADSB_ORIGINAL = new DataType("ADSB_ORIGINAL", 26, 27);
            DataType.FLYFORBID_DB_UUID = new DataType("FLYFORBID_DB_UUID", 27, 28);
            DataType.APP_JOYSTICK = new DataType("APP_JOYSTICK", 28, 29);
            DataType.APP_LOW_FREQ_CUSTOM = new DataType("APP_LOW_FREQ_CUSTOM", 29, 30);
            DataType.NAVIGATION_GROUP_DATA = new DataType("NAVIGATION_GROUP_DATA", 30, 0x1F);
            DataType.GS_MISSION_STATUS = new DataType("GS_MISSION_STATUS", 0x1F, 0x20);
            DataType.VIRTUAL_STICK = new DataType("VIRTUAL_STICK", 0x20, 33);
            DataType.GS_MISSION_EVENT = new DataType("GS_MISSION_EVENT", 33, 34);
            DataType.WAYPOINT_MISSION_UPLOAD_SUMMARY = new DataType("WAYPOINT_MISSION_UPLOAD_SUMMARY", 34, 35);
            DataType.WAYPOINT_UPLOAD_INDEX = new DataType("WAYPOINT_UPLOAD_INDEX", 35, 36);
            DataType.WAYPOINT_MISSION_DOWNLOAD_SUMMARY = new DataType("WAYPOINT_MISSION_DOWNLOAD_SUMMARY", 36, 38);
            DataType.WAYPOINT_DOWNLOAD_INDEX = new DataType("WAYPOINT_DOWNLOAD_INDEX", 37, 39);
            DataType.FLY_SAFE_LIMIT_INFO = new DataType("FLY_SAFE_LIMIT_INFO", 38, 51);
            DataType.END = new DataType("END", 39, 0xFF);
            DataType.OTHER = new DataType("OTHER", 40, 0xFE);
            DataType.jhk = new DataType[]{DataType.OSD, DataType.HOME, DataType.GIMBAL, DataType.RC, DataType.CUSTOM, DataType.DEFORM, DataType.CENTER_BATTERY, DataType.SMART_BATTERY, DataType.APP_TIP, DataType.APP_WARN, DataType.RC_GPS, DataType.RC_DEBUG, DataType.RECOVER, DataType.APP_GPS, DataType.FIRMWARE, DataType.OFDM_DEBUG, DataType.VISION_GROUP, DataType.VISION_WARN, DataType.MC_PARAM, DataType.APP_OPERATION, DataType.OSD_AG, DataType.SMART_BATTERY_GROUP, DataType.OSD_RTK, DataType.APP_SERIOUS, DataType.CAMERA_INFO, DataType.ADSB_FLIGHT, DataType.ADSB_ORIGINAL, DataType.FLYFORBID_DB_UUID, DataType.APP_JOYSTICK, DataType.APP_LOW_FREQ_CUSTOM, DataType.NAVIGATION_GROUP_DATA, DataType.GS_MISSION_STATUS, DataType.VIRTUAL_STICK, DataType.GS_MISSION_EVENT, DataType.WAYPOINT_MISSION_UPLOAD_SUMMARY, DataType.WAYPOINT_UPLOAD_INDEX, DataType.WAYPOINT_MISSION_DOWNLOAD_SUMMARY, DataType.WAYPOINT_DOWNLOAD_INDEX, DataType.FLY_SAFE_LIMIT_INFO, DataType.END, DataType.OTHER};
        }

        private DataType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static DataType find(int v) {
        }

        public byte value() {
        }

        public static DataType valueOf(String s) {
        }

        public static DataType[] values() {
        }
    }

    public FlightRecordAppGpsModel jfX;
    public DataOsdGetPushCommon jgE;
    public DataOsdGetPushHome jgF;
    public DataGimbalGetPushParams jgG;
    public DataRcGetPushParams jgH;
    public DataFlycGetPushDeformStatus jgI;
    public DataCenterGetPushBatteryCommon jgJ;
    public DataFlycGetPushSmartBattery jgK;
    public DataRcGetPushGpsInfo jgL;
    public FlightRecordRecoverModel jgM;
    public FlightRecordFirmwareVersionModel jgN;
    public FlightRecordVisionGroupModel jgO;
    public FlightRecordMcParamModel jgP;
    public DataFlycSetJoyStickParams jgQ;
    public FlightRecordVirtualStickModel jgR;
    public FlightRecordGSMissionEventModel jgS;
    public FlightRecordGSMissionStatusModel jgT;
    public FlightRecordWPDownloadSummaryModel jgU;
    public FlightRecordWPDownloadIndexModel jgV;
    public FlightRecordWPUploadSummaryModel jgW;
    public FlightRecordWaypointIndexModel jgX;
    public FlightRecordFlySafeLimitInfoModel jgY;
    public FlightRecordLowFreqencyCustomModel jgZ;
    public FlightRecordCustomModel jga;
    public String jgk;
    public String jgl;
    public String jgm;
    public FlightRecordCameraInfoModel jha;
    public FlightRecordNavigationModel jhb;
    public static final int jhc;
    public static final int jhd;
    public static final int jhe;
    public static final int jhf;
    public static final int jhg;
    public static final int jhh;
    public static final int jhi;
    protected static final int jhj;

    private void cUe() {
    }

    public void clear() {
    }
}

