package dji.common.util;

public class SDRLinkHelper {
    private static final int NF_1DOT4G_MIN_INDEX;
    private static final int NF_2DOT4G_MIN_INDEX;
    private static final int NF_5DOT8G_MIN_INDEX;
    private static final int NF_840M_MIN_INDEX;
    public static final int ORIGINAL_NF_1DOT4G_END_INDEX;
    public static final int ORIGINAL_NF_1DOT4G_START_FREQ;
    public static final int ORIGINAL_NF_1DOT4G_START_INDEX;
    public static final int ORIGINAL_NF_2DOT4G_END_INDEX;
    public static final int ORIGINAL_NF_2DOT4G_START_FREQ;
    public static final int ORIGINAL_NF_2DOT4G_START_INDEX;
    public static final int ORIGINAL_NF_5DOT7G_END_INDEX;
    public static final int[] ORIGINAL_NF_5DOT7G_INDEXS;
    public static final int ORIGINAL_NF_5DOT7G_START_INDEX;
    public static final int ORIGINAL_NF_5DOT8G_END_INDEX;
    public static final int ORIGINAL_NF_5DOT8G_START_FREQ;
    public static final int ORIGINAL_NF_5DOT8G_START_INDEX;
    public static final int ORIGINAL_NF_840M_END_INDEX;
    public static final int ORIGINAL_NF_840M_START_FREQ;
    public static final int ORIGINAL_NF_840M_START_INDEX;
    public static final int RANGE_SIZE_10MHZ;
    public static final int RANGE_SIZE_20MHZ;
    public static final int RANGE_SIZE_40MHZ;

    static {
    }

    private static boolean checkIn5dot7GNfIndexs(int v) {
    }

    // String Decryptor: 5 succeeded, 0 failed
    public static int convertFrequencyFormFrequencyPointIndex(int v) {
    }

    public static int convertFrequencyPointFromFrequencyIndex(int v) {
    }

    public static boolean isFrequencyIndexIn1dot4G(int v) {
    }

    public static boolean isFrequencyIndexIn2dot4G(int v) {
    }

    public static boolean isFrequencyIndexIn5dot7G(int v) {
        return SDRLinkHelper.checkIn5dot7GNfIndexs(SDRLinkHelper.convertFrequencyPointFromFrequencyIndex(v));
    }

    public static boolean isFrequencyIndexIn5dot8G(int v) {
    }

    public static boolean isFrequencyIndexIn840M(int v) {
    }
}

