package dji.pilot.flyunlimit.util;

import android.content.Context;
import android.util.SparseArray;
import dji.internal.logics.whitelist.licenses.LicenseType;
import dji.midware.data.model.P3.DataFlycGetPushForbidStatus;
import dji.pilot.flyforbid.FlyfrbUavInfoManager;
import java.util.Locale;

public class FUUtils {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class KeyVersionCmpState extends Enum {
        public static final enum KeyVersionCmpState APP_LOCAL_TOO_OLD;
        public static final enum KeyVersionCmpState NORMAL;
        public static final enum KeyVersionCmpState OTHER;
        public static final enum KeyVersionCmpState UAV_TOO_OLD;
        private static final KeyVersionCmpState[] lzs;

        static {
            KeyVersionCmpState.APP_LOCAL_TOO_OLD = new KeyVersionCmpState("APP_LOCAL_TOO_OLD", 0);
            KeyVersionCmpState.UAV_TOO_OLD = new KeyVersionCmpState("UAV_TOO_OLD", 1);
            KeyVersionCmpState.NORMAL = new KeyVersionCmpState("NORMAL", 2);
            KeyVersionCmpState.OTHER = new KeyVersionCmpState("OTHER", 3);
            KeyVersionCmpState.lzs = new KeyVersionCmpState[]{KeyVersionCmpState.APP_LOCAL_TOO_OLD, KeyVersionCmpState.UAV_TOO_OLD, KeyVersionCmpState.NORMAL, KeyVersionCmpState.OTHER};
        }

        private KeyVersionCmpState(String s, int v) {
        }

        public static KeyVersionCmpState valueOf(String s) {
        }

        public static KeyVersionCmpState[] values() {
        }
    }

    private static volatile String[] lzp;
    private static volatile int[] lzq;
    private static SparseArray lzr;

    static {
    }

    public static String Illllllllllllll(Context context0, int v) {
    }

    public static String Wwwwwwwwwwww(long v, long v1) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Context context0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, LicenseType licenseType0) {
    }

    public static String au(long v) {
    }

    public static long currentTimeSencs() {
    }

    public static boolean dLH() {
    }

    public static boolean dLI() {
        return DataFlycGetPushForbidStatus.getInstance().getLicenseUnlockVer() == 0 && (DataFlycGetPushForbidStatus.getInstance().isSupportLicenseUnlock());
    }

    public static boolean dLJ() {
    }

    public static boolean dLK() {
    }

    public static String dLL() {
        return String.format(Locale.US, "kv%d", ((int)FlyfrbUavInfoManager.lwP));
    }

    public static boolean isSupportLicenseUnlock() {
    }

    public static KeyVersionCmpState zQ(String s) {
    }
}

