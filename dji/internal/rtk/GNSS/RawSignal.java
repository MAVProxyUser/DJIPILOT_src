package dji.internal.rtk.GNSS;

import java.util.Set;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class RawSignal extends Enum {
    public static final enum RawSignal BDS_B1D1;
    public static final enum RawSignal BDS_B1D2;
    public static final enum RawSignal BDS_B2D1;
    public static final enum RawSignal BDS_B2D2;
    public static final enum RawSignal BDS_B3D1;
    public static final enum RawSignal BDS_B3D2;
    public static final Set CA_CODE;
    public static final enum RawSignal GAL_AltBOC_Q;
    public static final enum RawSignal GAL_E1B;
    public static final enum RawSignal GAL_E1BC;
    public static final enum RawSignal GAL_E1C;
    public static final enum RawSignal GAL_E5a_IQ;
    public static final enum RawSignal GAL_E5a_Q;
    public static final enum RawSignal GAL_E5b_I;
    public static final enum RawSignal GAL_E5b_IQ;
    public static final enum RawSignal GAL_E5b_Q;
    public static final enum RawSignal GLO_L1_CA;
    public static final enum RawSignal GLO_L1_P;
    public static final enum RawSignal GLO_L2_CA;
    public static final enum RawSignal GLO_L2_P;
    public static final enum RawSignal GLO_L3_IQ;
    public static final enum RawSignal GPS_L1C_DP;
    public static final enum RawSignal GPS_L1_CA;
    public static final enum RawSignal GPS_L1_PY;
    public static final enum RawSignal GPS_L2C_L;
    public static final enum RawSignal GPS_L2C_M;
    public static final enum RawSignal GPS_L2C_ML;
    public static final enum RawSignal GPS_L2_C;
    public static final enum RawSignal GPS_L2_PY_CORRELATED;
    public static final enum RawSignal GPS_L2_PY_CROSS;
    public static final enum RawSignal GPS_L2_PY_DIRECT;
    public static final enum RawSignal GPS_L5_IQ;
    public static final enum RawSignal GPS_L5_Q;
    public static final enum RawSignal OmniSTAR;
    public static final Set P_CODE;
    public static final enum RawSignal QZSS_L1CA;
    public static final enum RawSignal QZSS_L1C_DP;
    public static final enum RawSignal QZSS_L1SAIF;
    public static final enum RawSignal QZSS_L2C_L;
    public static final enum RawSignal QZSS_L2C_M;
    public static final enum RawSignal QZSS_L2C_ML;
    public static final enum RawSignal QZSS_L5Q;
    public static final enum RawSignal QZSS_L5_IQ;
    public static final enum RawSignal SBAS_L1CA;
    public static final enum RawSignal SBAS_L5I;
    public final char attr;
    public final int bandIdx;
    public final double frequency;
    public final double frequencyStep;
    public final SatSystem gnss;
    private static final RawSignal[] jJa;
    private static final RawSignal[] jJb;

    static {
    }

    private RawSignal(String s, int v, SatSystem satSystem0, int v1, char c, double f) {
    }

    private RawSignal(String s, int v, SatSystem satSystem0, int v1, char c, double f, double f1) {
    }

    public static int[] bands() {
        return new int[]{1, 2, 5, 6, 7, 8, 0};
    }

    public static RawSignal forIdx(int v) {
    }

    public double frequency(int v) {
    }

    public static RawSignal valueOf(String s) {
    }

    public static RawSignal[] values() {
    }
}

