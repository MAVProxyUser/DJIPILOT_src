package dji.gs.control;

import android.content.Context;
import java.util.ArrayList;

public class WarnAreaAlertController {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class WarningAreaUserSelectType extends Enum {
        public static final enum WarningAreaUserSelectType IGNORE;
        public static final enum WarningAreaUserSelectType WARN;
        public static final enum WarningAreaUserSelectType WARN_SHOW;
        private int data;
        private static final WarningAreaUserSelectType[] jiU;

        static {
        }

        private WarningAreaUserSelectType(String s, int v, int v1) {
        }

        public int value() {
        }

        public static WarningAreaUserSelectType valueOf(String s) {
        }

        public static WarningAreaUserSelectType[] values() {
        }
    }

    public static final int jiO;
    private String[] jiP;
    private int[] jiQ;
    private ArrayList jiR;
    private static final String jiS;
    private static WarnAreaAlertController jiT;
    private Context mContext;

    static {
    }

    private WarnAreaAlertController(Context context0) {
    }

    public int FR(int v) {
    }

    public int FS(int v) {
    }

    public void bZ(int v, int v1) {
    }

    private void cUN() {
    }

    public String[] cUO() {
    }

    public int[] cUP() {
    }

    public ArrayList cUQ() {
    }

    public static WarnAreaAlertController getInstance(Context context0) {
    }

    public static boolean vn(String s) {
    }
}

