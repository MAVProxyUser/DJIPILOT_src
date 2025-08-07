package dji.midware.data.model.P3;

import dji.midware.data.config.P3.CmdIdFlight.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DataConfig.CMDTYPE;
import dji.midware.data.config.P3.DataConfig.EncryptType;
import dji.midware.data.config.P3.DataConfig.NEEDACK;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.SendPack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.ArrayList;

public class DataFlightSetVFenceData extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AreaShape extends Enum {
        public static final enum AreaShape CIRCLE;
        public static final enum AreaShape POLYGON;
        public static final enum AreaShape UNKNOWN;
        private static final AreaShape[] ksK;
        private final int length;
        private final int value;

        static {
        }

        private AreaShape(String s, int v, int v1, int v2) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AreaShape dataFlightSetVFenceData$AreaShape0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AreaShape dataFlightSetVFenceData$AreaShape0) {
        }

        private boolean _equals(int v) {
        }

        public static AreaShape find(int v) {
        }

        public int value() {
        }

        public static AreaShape valueOf(String s) {
        }

        public static AreaShape[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FlightHeightType extends Enum {
        public static final enum FlightHeightType ABSOLUTE;
        public static final enum FlightHeightType NOT_SET;
        public static final enum FlightHeightType RELATIVE;
        private final int data;
        private static final FlightHeightType[] ksL;

        static {
        }

        private FlightHeightType(String s, int v, int v1) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHeightType dataFlightSetVFenceData$FlightHeightType0) {
        }

        private boolean _equals(int v) {
            return this.data == v;
        }

        public static FlightHeightType find(int v) {
        }

        public int value() {
        }

        public static FlightHeightType valueOf(String s) {
        }

        public static FlightHeightType[] values() {
            return (FlightHeightType[])FlightHeightType.ksL.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SetVFenceError extends Enum {
        public static final enum SetVFenceError DATA_REGULAR_CHECK_FAILED;
        public static final enum SetVFenceError DIFFERENT_FLY_ZONES_INCLUSION;
        public static final enum SetVFenceError DIFFERENT_FLY_ZONE_OVERLAPPING;
        public static final enum SetVFenceError FLY_ZONE_INCLUSION;
        public static final enum SetVFenceError FLY_ZONE_OVERLAPPING;
        public static final enum SetVFenceError NO_ERROR;
        public static final enum SetVFenceError NO_FLY_ZONE_INCLUSION;
        public static final enum SetVFenceError NO_FLY_ZONE_OVERLAPPINT;
        public static final enum SetVFenceError UNKNOWN;
        private static final SetVFenceError[] ksM;
        private final int value;

        static {
            SetVFenceError.NO_ERROR = new SetVFenceError("NO_ERROR", 0, 0);
            SetVFenceError.DATA_REGULAR_CHECK_FAILED = new SetVFenceError("DATA_REGULAR_CHECK_FAILED", 1, 1);
            SetVFenceError.NO_FLY_ZONE_OVERLAPPINT = new SetVFenceError("NO_FLY_ZONE_OVERLAPPINT", 2, 2);
            SetVFenceError.NO_FLY_ZONE_INCLUSION = new SetVFenceError("NO_FLY_ZONE_INCLUSION", 3, 3);
            SetVFenceError.FLY_ZONE_OVERLAPPING = new SetVFenceError("FLY_ZONE_OVERLAPPING", 4, 4);
            SetVFenceError.FLY_ZONE_INCLUSION = new SetVFenceError("FLY_ZONE_INCLUSION", 5, 5);
            SetVFenceError.DIFFERENT_FLY_ZONE_OVERLAPPING = new SetVFenceError("DIFFERENT_FLY_ZONE_OVERLAPPING", 6, 6);
            SetVFenceError.DIFFERENT_FLY_ZONES_INCLUSION = new SetVFenceError("DIFFERENT_FLY_ZONES_INCLUSION", 7, 7);
            SetVFenceError.UNKNOWN = new SetVFenceError("UNKNOWN", 8, 0xFF);
            SetVFenceError.ksM = new SetVFenceError[]{SetVFenceError.NO_ERROR, SetVFenceError.DATA_REGULAR_CHECK_FAILED, SetVFenceError.NO_FLY_ZONE_OVERLAPPINT, SetVFenceError.NO_FLY_ZONE_INCLUSION, SetVFenceError.FLY_ZONE_OVERLAPPING, SetVFenceError.FLY_ZONE_INCLUSION, SetVFenceError.DIFFERENT_FLY_ZONE_OVERLAPPING, SetVFenceError.DIFFERENT_FLY_ZONES_INCLUSION, SetVFenceError.UNKNOWN};
        }

        private SetVFenceError(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
            return this.value == v;
        }

        public static SetVFenceError find(int v) {
        }

        public static SetVFenceError valueOf(String s) {
            return (SetVFenceError)Enum.valueOf(SetVFenceError.class, s);
        }

        public static SetVFenceError[] values() {
            return (SetVFenceError[])SetVFenceError.ksM.clone();
        }
    }

    public static final class VirtualCircleFenceArea {
        private double centerLatitude;
        private double centerLongitude;
        private float radius;

        public VirtualCircleFenceArea(double f, double f1, float f2) {
        }

        static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VirtualCircleFenceArea dataFlightSetVFenceData$VirtualCircleFenceArea0) {
        }

        static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VirtualCircleFenceArea dataFlightSetVFenceData$VirtualCircleFenceArea0) {
        }

        static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VirtualCircleFenceArea dataFlightSetVFenceData$VirtualCircleFenceArea0) {
            return dataFlightSetVFenceData$VirtualCircleFenceArea0.centerLongitude;
        }

        public double getCenterLatitude() {
        }

        public double getCenterLongitude() {
        }

        public float getRadius() {
            return this.radius;
        }
    }

    public static final class VirtualFenceArea {
        public static final class Builder {
            private int areaId;
            private AreaShape areaShape;
            private VirtualCircleFenceArea circleFenceArea;
            private int flightHeight;
            private FlightHeightType flightHeightType;
            private boolean isFlightAllowed;
            private VirtualPolygonFenceArea polygonFenceArea;

            public Builder Mn(int v) {
            }

            public Builder Mo(int v) {
            }

            static AreaShape Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder dataFlightSetVFenceData$VirtualFenceArea$Builder0) {
            }

            static VirtualCircleFenceArea Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder dataFlightSetVFenceData$VirtualFenceArea$Builder0) {
            }

            static VirtualPolygonFenceArea Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder dataFlightSetVFenceData$VirtualFenceArea$Builder0) {
            }

            static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder dataFlightSetVFenceData$VirtualFenceArea$Builder0) {
                return dataFlightSetVFenceData$VirtualFenceArea$Builder0.flightHeight;
            }

            public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VirtualCircleFenceArea dataFlightSetVFenceData$VirtualCircleFenceArea0) {
            }

            static FlightHeightType Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder dataFlightSetVFenceData$VirtualFenceArea$Builder0) {
                return dataFlightSetVFenceData$VirtualFenceArea$Builder0.flightHeightType;
            }

            public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AreaShape dataFlightSetVFenceData$AreaShape0) {
            }

            static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder dataFlightSetVFenceData$VirtualFenceArea$Builder0) {
            }

            public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHeightType dataFlightSetVFenceData$FlightHeightType0) {
            }

            static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder dataFlightSetVFenceData$VirtualFenceArea$Builder0) {
            }

            public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VirtualPolygonFenceArea dataFlightSetVFenceData$VirtualPolygonFenceArea0) {
            }

            public VirtualFenceArea dtG() {
            }

            public Builder si(boolean z) {
            }
        }

        private int areaId;
        private AreaShape areaShape;
        private VirtualCircleFenceArea circleFenceArea;
        private int flightHeight;
        private FlightHeightType flightHeightType;
        private boolean isFlightAllowed;
        private VirtualPolygonFenceArea polygonFenceArea;

        private VirtualFenceArea(Builder dataFlightSetVFenceData$VirtualFenceArea$Builder0) {
        }

        VirtualFenceArea(Builder dataFlightSetVFenceData$VirtualFenceArea$Builder0, dji.midware.data.model.P3.DataFlightSetVFenceData.1 dataFlightSetVFenceData$10) {
        }

        static VirtualCircleFenceArea Wwwwwwwwwwwwwwwwwwwwwwwwwww(VirtualFenceArea dataFlightSetVFenceData$VirtualFenceArea0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(VirtualFenceArea dataFlightSetVFenceData$VirtualFenceArea0) {
            return dataFlightSetVFenceData$VirtualFenceArea0.flightHeight;
        }

        static FlightHeightType Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(VirtualFenceArea dataFlightSetVFenceData$VirtualFenceArea0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VirtualFenceArea dataFlightSetVFenceData$VirtualFenceArea0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VirtualFenceArea dataFlightSetVFenceData$VirtualFenceArea0) {
        }

        static VirtualPolygonFenceArea Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VirtualFenceArea dataFlightSetVFenceData$VirtualFenceArea0) {
        }

        static AreaShape Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VirtualFenceArea dataFlightSetVFenceData$VirtualFenceArea0) {
            return dataFlightSetVFenceData$VirtualFenceArea0.areaShape;
        }

        public int getAreaId() {
        }

        public AreaShape getAreaShape() {
            return this.areaShape;
        }

        public VirtualCircleFenceArea getCircleFenceArea() {
        }

        public int getFlightHeight() {
        }

        public FlightHeightType getFlightHeightType() {
        }

        public VirtualPolygonFenceArea getPolygonFenceArea() {
        }

        public boolean isFlightAllowed() {
        }
    }

    public static final class VirtualPolygonFenceArea {
        private ArrayList coordinatePoints;
        private int totalPointsCount;

        public VirtualPolygonFenceArea(int v, ArrayList arrayList0) {
        }

        static ArrayList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VirtualPolygonFenceArea dataFlightSetVFenceData$VirtualPolygonFenceArea0) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VirtualPolygonFenceArea dataFlightSetVFenceData$VirtualPolygonFenceArea0) {
            return dataFlightSetVFenceData$VirtualPolygonFenceArea0.totalPointsCount;
        }

        public ArrayList getCoordinatePoints() {
        }

        public int getTotalPointsCount() {
            return this.totalPointsCount;
        }
    }

    private static final int FLIGHT_HEIGHT_TYPE;
    private static final int IS_ALLOWABLE;
    private static final int SHAPE;
    private static final int VERSION;
    private static DataFlightSetVFenceData ksF;
    private int ksG;
    private ArrayList ksH;
    private int ksI;
    private static final int ksJ;

    static {
    }

    public DataFlightSetVFenceData Ml(int v) {
    }

    public DataFlightSetVFenceData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VirtualFenceArea dataFlightSetVFenceData$VirtualFenceArea0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataFlightSetVFenceData dtD() {
    }

    public int dtE() {
    }

    public byte[] dtF() {
    }

    public static DataFlightSetVFenceData getInstance() {
    }

    public boolean getRspResult() {
        return ((int)(((Integer)this.get(0, 1, Integer.class)))) == 0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
        SendPack sendPack0 = new SendPack();
        sendPack0.senderType = DeviceType.APP.value();
        sendPack0.receiverType = DeviceType.SINGLE.value();
        sendPack0.receiverId = 5;
        sendPack0.cmdType = CMDTYPE.REQUEST.value();
        sendPack0.isNeedAck = NEEDACK.YES.value();
        sendPack0.encryptType = EncryptType.NO.value();
        sendPack0.cmdSet = CmdSet.Flight.value();
        sendPack0.cmdId = CmdIdType.SetVFenceData.value();
        super.start(sendPack0, dJIDataCallBack0);
    }

    public static int truncate(double f) {
    }

    class dji.midware.data.model.P3.DataFlightSetVFenceData.1 {
    }

}

