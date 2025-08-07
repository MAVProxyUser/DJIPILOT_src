package dji.internal.analytics.helper;

import dji.common.flightcontroller.FlightControllerState;
import dji.common.flightcontroller.FlightMode;
import dji.common.remotecontroller.ChargeRemaining;
import dji.common.remotecontroller.GPSData;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.KeyListener;
import dji.sdk.base.BaseProduct;
import dji.sdk.products.Aircraft;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class DJIAnalyticsFlightStatusManager {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class FLIGHT_STATE extends Enum {
        private static final FLIGHT_STATE[] $VALUES;
        public static final enum FLIGHT_STATE FLYING;
        public static final enum FLIGHT_STATE LANDED;

        static {
        }

        private FLIGHT_STATE(String s, int v) {
        }

        public static FLIGHT_STATE valueOf(String s) {
        }

        public static FLIGHT_STATE[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class FLIGHT_TYPE extends Enum {
        private static final FLIGHT_TYPE[] $VALUES;
        public static final enum FLIGHT_TYPE AUTO;
        public static final enum FLIGHT_TYPE CRASH;
        public static final enum FLIGHT_TYPE MANUAL;
        public static final enum FLIGHT_TYPE MISSION;
        public static final enum FLIGHT_TYPE UNKNOWN;

        static {
            FLIGHT_TYPE.UNKNOWN = new FLIGHT_TYPE("UNKNOWN", 0);
            FLIGHT_TYPE.MANUAL = new FLIGHT_TYPE("MANUAL", 1);
            FLIGHT_TYPE.AUTO = new FLIGHT_TYPE("AUTO", 2);
            FLIGHT_TYPE.MISSION = new FLIGHT_TYPE("MISSION", 3);
            FLIGHT_TYPE.CRASH = new FLIGHT_TYPE("CRASH", 4);
            FLIGHT_TYPE.$VALUES = new FLIGHT_TYPE[]{FLIGHT_TYPE.UNKNOWN, FLIGHT_TYPE.MANUAL, FLIGHT_TYPE.AUTO, FLIGHT_TYPE.MISSION, FLIGHT_TYPE.CRASH};
        }

        private FLIGHT_TYPE(String s, int v) {
            super(s, v);
        }

        public static FLIGHT_TYPE valueOf(String s) {
        }

        public static FLIGHT_TYPE[] values() {
        }
    }

    private static final String DEFAULT_STRING_VALUE;
    private static final String TAG;
    private static double averageAltitude;
    private static double averageHorizontalVelocity;
    private static FLIGHT_STATE currentFlightState;
    private static double currentLattitudeFromAircraft;
    private static double currentLongitudeFromAircraft;
    private static boolean didLowBatteryTrigger;
    private static boolean didVeryLowBatteryTrigger;
    private static int disconnectsCount;
    private AtomicBoolean firstTime;
    private List flightDisconnectsLog;
    private boolean flightEndInstantDataReady;
    private final Map flightEndPayLoad;
    private static long flightEndTime;
    private List flightModesLog;
    private boolean flightStartInstantDataReady;
    private final Map flightStartPayLoad;
    private static long flightStartTime;
    private static FLIGHT_TYPE flightType;
    private static boolean isGoHomeSuccessful;
    private boolean isGoHomeSuccessfulReady;
    private static boolean isShouldGoHomeTriggered;
    private static long lastDisconnectStartingTime;
    private FlightMode lastFlightMode;
    private static double lastHorizontalVelocity;
    private static double lastHorizontalVelocityChangeTime;
    private static double maxAltitude;
    private static double maxHorizontalVelocity;
    private static double maxVerticalVelocity;
    private static double minAltitude;
    private static double minVerticalVelocity;
    private static int numberOfSatellitesFromAircraft;
    private static int numberOfSatellitesFromRC;
    private static BaseProduct product;
    private static int productBatteryLevel;
    private static int rcBatteryLevel;
    private boolean rcBatteryLevelReady;
    private DJIKey rcGpsInfoKey;
    private DJIKey rcInfoKey;
    private static DJIAnalyticsFlightStatusManager sInstance;
    private static double startingLattitudeFromAircraft;
    private static double startingLongitudeFromAircraft;
    private static boolean startingPositionSet;
    private static double stateCount;
    private static double totalFlightDistance;

    static int access$002(int v) {
        DJIAnalyticsFlightStatusManager.numberOfSatellitesFromRC = v;
        return v;
    }

    static int access$100() {
    }

    static int access$102(int v) {
    }

    static Map access$200(DJIAnalyticsFlightStatusManager dJIAnalyticsFlightStatusManager0) {
    }

    static boolean access$302(DJIAnalyticsFlightStatusManager dJIAnalyticsFlightStatusManager0, boolean z) {
    }

    static void access$400(DJIAnalyticsFlightStatusManager dJIAnalyticsFlightStatusManager0, boolean z) {
    }

    private void checkAndSendFlightEndEvent(boolean z) {
    }

    private void checkAndSendFlightStartEvent(boolean z) {
    }

    public void destroy() {
    }

    private void endFlight() {
    }

    private void getFlightEndInstantData() {
        this.flightEndPayLoad.put("totalFlightTime", Long.valueOf((DJIAnalyticsFlightStatusManager.flightEndTime - DJIAnalyticsFlightStatusManager.flightStartTime) / 1000L));
        List list0 = this.flightModesLog;
        if(list0 != null) {
            this.flightEndPayLoad.put("flightModes", list0);
        }
        this.flightEndPayLoad.put("maximumAltitude", Double.valueOf(DJIAnalyticsFlightStatusManager.maxAltitude));
        this.flightEndPayLoad.put("minimumAltitude", Double.valueOf(DJIAnalyticsFlightStatusManager.minAltitude));
        this.flightEndPayLoad.put("averageAltitude", Double.valueOf(DJIAnalyticsFlightStatusManager.averageAltitude));
        this.flightEndPayLoad.put("maximumHorizontalPlanarVelocity", Double.valueOf(DJIAnalyticsFlightStatusManager.maxHorizontalVelocity));
        this.flightEndPayLoad.put("averageHorizontalPlanarVelocity", Double.valueOf(DJIAnalyticsFlightStatusManager.averageHorizontalVelocity));
        this.flightEndPayLoad.put("maximumVerticalVelocity", Double.valueOf(DJIAnalyticsFlightStatusManager.maxVerticalVelocity));
        this.flightEndPayLoad.put("disconnectsCount", Integer.valueOf(DJIAnalyticsFlightStatusManager.disconnectsCount));
        List list1 = this.flightDisconnectsLog;
        if(list1 != null) {
            this.flightEndPayLoad.put("disconnectDurations", list1);
        }
        this.flightEndPayLoad.put("totalFlightDistance", Double.valueOf(DJIAnalyticsFlightStatusManager.totalFlightDistance));
        this.flightEndPayLoad.put("didLowBatteryWarningLevelsTrigger", Boolean.valueOf(DJIAnalyticsFlightStatusManager.didLowBatteryTrigger));
        this.flightEndPayLoad.put("didVeryLowBatteryWarningTrigger", Boolean.valueOf(DJIAnalyticsFlightStatusManager.didVeryLowBatteryTrigger));
        this.flightEndPayLoad.put("flightEndingType", Integer.valueOf(DJIAnalyticsFlightStatusManager.flightType.ordinal()));
        this.flightEndPayLoad.put("aircraftBatteryLevel", Integer.valueOf(DJIAnalyticsFlightStatusManager.productBatteryLevel));
        this.flightEndPayLoad.put("remoteControllerBatteryLevel", Integer.valueOf(DJIAnalyticsFlightStatusManager.rcBatteryLevel));
        this.flightEndPayLoad.put("aircraftDisplacement", Double.valueOf(0.0));
        this.flightEndInstantDataReady = true;
    }

    private void getFlightStartInstantData() {
    }

    public static DJIAnalyticsFlightStatusManager getInstance() {
    }

    public void init() {
    }

    private void logFlightModeUsage(FlightMode flightMode0) {
    }

    private FLIGHT_TYPE mapFlightControllerFlightModeToFlightStats(FlightMode flightMode0) {
    }

    public void markProductConnect() {
    }

    public void markProductDisconnect() {
    }

    public void notifyCurrentFlightControllerStateChange(FlightControllerState flightControllerState0) {
    }

    private void notifyFlightModeChange(FlightMode flightMode0) {
    }

    private void printFlightEndStats() {
    }

    private void printFlightStartStats() {
    }

    public void refreshProductInformation() {
    }

    private void resetFlightEndStats() {
    }

    private void resetFlightStartStats() {
    }

    private void startFlight() {
    }

    private void updateFlightControllerInfo(FlightControllerState flightControllerState0) {
    }

    private void updateProductInfo() {
    }

    private void updateRemoteControllerInfo() {
        if(((DJIAnalyticsFlightStatusManager.product instanceof Aircraft)) && ((Aircraft)DJIAnalyticsFlightStatusManager.product).getRemoteController() != null && (((Aircraft)DJIAnalyticsFlightStatusManager.product).getRemoteController().isConnected())) {
            Object object0 = KeyManager.getInstance().getValue(this.rcGpsInfoKey);
            if((object0 instanceof GPSData)) {
                DJIAnalyticsFlightStatusManager.numberOfSatellitesFromRC = ((GPSData)object0).getSatelliteCount();
            }
            Object object1 = KeyManager.getInstance().getValue(this.rcInfoKey);
            if((object1 instanceof ChargeRemaining)) {
                DJIAnalyticsFlightStatusManager.rcBatteryLevel = ((ChargeRemaining)object1).getRemainingChargeInPercent();
                this.flightStartPayLoad.put("remoteControllerBatteryLevel", Integer.valueOf(DJIAnalyticsFlightStatusManager.rcBatteryLevel));
                this.rcBatteryLevelReady = true;
                this.checkAndSendFlightStartEvent(true);
            }
            if(this.firstTime.compareAndSet(false, true)) {
                KeyManager.getInstance().addListener(this.rcGpsInfoKey, new KeyListener() {
                    @Override  // dji.keysdk.callback.KeyListener
                    public void onValueChange(Object object0, Object object1) {
                    }
                });
                KeyManager.getInstance().addListener(this.rcInfoKey, new KeyListener() {
                    @Override  // dji.keysdk.callback.KeyListener
                    public void onValueChange(Object object0, Object object1) {
                    }
                });
            }
        }
    }

    class dji.internal.analytics.helper.DJIAnalyticsFlightStatusManager.3 {
        static final int[] $SwitchMap$dji$common$flightcontroller$FlightMode;

        static {
        }
    }

}

