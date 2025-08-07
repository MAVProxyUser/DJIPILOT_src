package dji.midware.component.rc;

import android.text.TextUtils;
import dji.log.DJILog;
import dji.midware.component.DJIComponentManager.RcComponentType;
import dji.midware.data.config.P3.ProductType;
import dji.midware.util.BytesUtil;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class RcHardWareType extends Enum {
    public static final enum RcHardWareType IN1_GL658A;
    public static final enum RcHardWareType IN1_GL658B;
    public static final enum RcHardWareType IN1_GL690A;
    public static final enum RcHardWareType IN2_V3;
    public static final enum RcHardWareType IN2_V4;
    public static final enum RcHardWareType LB2_GL858A;
    public static final enum RcHardWareType LB2_GL890A;
    public static final enum RcHardWareType MATRICE_SDR;
    public static final enum RcHardWareType P3C_GL358wA;
    public static final enum RcHardWareType P3C_GL358wB;
    public static final enum RcHardWareType P3C_GL390wA;
    public static final enum RcHardWareType P3_GL300A;
    public static final enum RcHardWareType P3_GL300B;
    public static final enum RcHardWareType P4_GL300C;
    public static final enum RcHardWareType P4_PV1;
    public static final enum RcHardWareType P4_PV2;
    public static final enum RcHardWareType P4_PVS;
    public static final enum RcHardWareType P4_PVSK;
    public static final enum RcHardWareType P4_RTK;
    public static final enum RcHardWareType P4_RTK_3288;
    public static final enum RcHardWareType PM430;
    public static final enum RcHardWareType POTATO;
    public static final enum RcHardWareType RM500;
    private static final String TAG;
    public static final enum RcHardWareType WM240;
    public static final enum RcHardWareType WM240_PIGEON;
    public static final enum RcHardWareType WM245;
    public static final enum RcHardWareType WM245_PIGEON;
    protected String hwName;
    private static final RcHardWareType[] kcR;
    protected ProductType productType;
    protected RcComponentType rcComponentType;

    static {
    }

    private RcHardWareType(String s, int v, String s1, ProductType productType0, RcComponentType dJIComponentManager$RcComponentType0) {
    }

    public static RcHardWareType getByDeviceString(String s) {
    }

    public static RcHardWareType getByOsdData(byte[] arr_b) {
        if(arr_b == null) {
            return null;
        }
        String s = BytesUtil.Wwwwww(arr_b, 1, 16);
        DJILog.d("RcHardWareType", "hardwareVer : " + s, new Object[0]);
        if(TextUtils.isEmpty(s)) {
            DJIRcDetectHelper.getInstance().xG("RcHardWareType hardwareVer is null");
            return null;
        }
        RcHardWareType[] arr_rcHardWareType = RcHardWareType.values();
        for(int v = 0; v < arr_rcHardWareType.length; ++v) {
            RcHardWareType rcHardWareType0 = arr_rcHardWareType[v];
            if(s.contains(rcHardWareType0.hwName)) {
                return rcHardWareType0 == RcHardWareType.P4_PV1 || rcHardWareType0 == RcHardWareType.P4_PV2 || rcHardWareType0 == RcHardWareType.IN2_V3 || RcHardWareType.IN2_V4 == rcHardWareType0 || RcHardWareType.POTATO == rcHardWareType0 || RcHardWareType.P4_GL300C == rcHardWareType0 || RcHardWareType.P4_PVS == rcHardWareType0 || RcHardWareType.P4_PVSK == rcHardWareType0 || RcHardWareType.P4_RTK_3288 == rcHardWareType0 || RcHardWareType.P4_RTK == rcHardWareType0 || (RcHardWareType.MATRICE_SDR == rcHardWareType0 || RcHardWareType.WM240 == rcHardWareType0 || RcHardWareType.WM240_PIGEON == rcHardWareType0 || RcHardWareType.WM245 == rcHardWareType0 || RcHardWareType.WM245_PIGEON == rcHardWareType0 || RcHardWareType.MATRICE_SDR == rcHardWareType0 || RcHardWareType.RM500 == rcHardWareType0 || RcHardWareType.PM430 == rcHardWareType0) ? rcHardWareType0 : null;
            }
        }
        return null;
    }

    public static RcHardWareType valueOf(String s) {
    }

    public static RcHardWareType[] values() {
    }
}

