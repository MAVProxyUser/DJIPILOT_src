package dji.pilot.flyforbid;

import android.content.Context;
import dji.midware.util.DJIEventBusUtil;
import dji.midware.util.DjiSharedPreferencesManager;

public class ChinaAirportWarnManager {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AirportWarningAreaTakeoffState extends Enum {
        public static final enum AirportWarningAreaTakeoffState INSIDE;
        public static final enum AirportWarningAreaTakeoffState OUTSIDE;
        private static final AirportWarningAreaTakeoffState[] luJ;
        private int mValue;

        static {
        }

        private AirportWarningAreaTakeoffState(String s, int v, int v1) {
            super(s, v);
            this.mValue = v1;
        }

        public static AirportWarningAreaTakeoffState find(int v) {
        }

        public int getValue() {
        }

        public static AirportWarningAreaTakeoffState valueOf(String s) {
        }

        public static AirportWarningAreaTakeoffState[] values() {
        }
    }

    static final class LazyHolder {
        private static final ChinaAirportWarnManager luK;

        static {
        }

        static ChinaAirportWarnManager dKu() {
        }
    }

    private static final int EXPIRATE_TIME_LAST_AIRPORT_WARNING_STATE;
    private static final String KEY_AIRPORT_WARNING_STATE;
    private static final String KEY_LAST_TIME_SAVED_AIRPORT_WARNING_STATE;
    private AirportWarningAreaTakeoffState mAirportWarningAreaTakeoffState;
    private Context mContext;

    private ChinaAirportWarnManager() {
    }

    ChinaAirportWarnManager(dji.pilot.flyforbid.ChinaAirportWarnManager.1 chinaAirportWarnManager$10) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AirportWarningAreaTakeoffState chinaAirportWarnManager$AirportWarningAreaTakeoffState0) {
        this.mAirportWarningAreaTakeoffState = chinaAirportWarnManager$AirportWarningAreaTakeoffState0;
        DJIEventBusUtil.getDefault().post(this.mAirportWarningAreaTakeoffState);
        int v = this.mAirportWarningAreaTakeoffState.getValue();
        DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mContext, "key_airport_warning_state", v);
        DjiSharedPreferencesManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mContext, "key_last_time_saved_airport_warning_state", System.currentTimeMillis());
    }

    public AirportWarningAreaTakeoffState getAirportWarningAreaTakeoffState() {
    }

    public static ChinaAirportWarnManager getInstance() {
    }

    private void initAirportWarnState() {
    }

    class dji.pilot.flyforbid.ChinaAirportWarnManager.1 {
    }

}

