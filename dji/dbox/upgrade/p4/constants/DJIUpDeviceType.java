package dji.dbox.upgrade.p4.constants;

import dji.midware.transfer.base.FileTransferStrategies;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DJIUpDeviceType extends Enum {
    public static final String MODE_CFG_SUFFIX;
    public static final String MODE_PARSER_SUFFIX;
    public static final String MODE_TLV_SUFFIX;
    public static final enum DJIUpDeviceType ag410;
    public static final enum DJIUpDeviceType bs420;
    private final String cfgSuffix;
    public static final enum DJIUpDeviceType de01;
    public static final enum DJIUpDeviceType gl300k;
    public static final enum DJIUpDeviceType gl811;
    private static final int iWA;
    private static final DJIUpDeviceType[] iWB;
    private static final int iWz;
    private final boolean isMc;
    private final boolean isNeedVerify;
    private final boolean isOffline;
    public static final enum DJIUpDeviceType pm410;
    public static final enum DJIUpDeviceType pm420;
    private final String product_id;
    public static final enum DJIUpDeviceType rc001;
    public static final enum DJIUpDeviceType rc002;
    public static final enum DJIUpDeviceType rc003;
    public static final enum DJIUpDeviceType rc010;
    public static final enum DJIUpDeviceType rc011;
    public static final enum DJIUpDeviceType rc230;
    public static final enum DJIUpDeviceType rc240;
    public static final enum DJIUpDeviceType rc245;
    public static final enum DJIUpDeviceType rc246;
    public static final enum DJIUpDeviceType rc420;
    public static final enum DJIUpDeviceType unknow;
    private final int upgradeMode;
    public static final enum DJIUpDeviceType wm100ac;
    public static final enum DJIUpDeviceType wm220;
    public static final enum DJIUpDeviceType wm221;
    public static final enum DJIUpDeviceType wm230;
    public static final enum DJIUpDeviceType wm240;
    public static final enum DJIUpDeviceType wm245;
    public static final enum DJIUpDeviceType wm246;
    public static final enum DJIUpDeviceType wm247;
    public static final enum DJIUpDeviceType wm330;
    public static final enum DJIUpDeviceType wm331;
    public static final enum DJIUpDeviceType wm332;
    public static final enum DJIUpDeviceType wm334;
    public static final enum DJIUpDeviceType wm335;
    public static final enum DJIUpDeviceType wm620;

    static {
    }

    private DJIUpDeviceType(String s, int v, String s1, boolean z) {
        this(s, v, s1, z, false);
    }

    private DJIUpDeviceType(String s, int v, String s1, boolean z, boolean z1) {
    }

    private DJIUpDeviceType(String s, int v, String s1, boolean z, boolean z1, int v1) {
    }

    private DJIUpDeviceType(String s, int v, String s1, boolean z, boolean z1, boolean z2, int v1, String s2) {
    }

    public static DJIUpDeviceType find(String s) {
    }

    public String getCfgSuffix() {
        return this.cfgSuffix;
    }

    public String getProductId() {
        return this.product_id;
    }

    public static FileTransferStrategies getStrategy(DJIUpDeviceType dJIUpDeviceType0) {
    }

    public static boolean is1860Rc(DJIUpDeviceType dJIUpDeviceType0) {
    }

    public static boolean isGlassSeries(DJIUpDeviceType dJIUpDeviceType0) {
    }

    public boolean isMc() {
    }

    public static boolean isMcUpBefore(DJIUpDeviceType dJIUpDeviceType0) {
        return dJIUpDeviceType0 == DJIUpDeviceType.rc002 || dJIUpDeviceType0 == DJIUpDeviceType.rc230 || dJIUpDeviceType0 == DJIUpDeviceType.rc240 || dJIUpDeviceType0 == DJIUpDeviceType.rc010 || dJIUpDeviceType0 == DJIUpDeviceType.rc245 || dJIUpDeviceType0 == DJIUpDeviceType.rc246 || dJIUpDeviceType0 == DJIUpDeviceType.rc011;
    }

    public static boolean isNeedRequestReverse(DJIUpDeviceType dJIUpDeviceType0) {
    }

    public boolean isNeedVerify() {
    }

    public boolean isOffline() {
    }

    public static boolean isP4RSeries(DJIUpDeviceType dJIUpDeviceType0) {
    }

    public static boolean isPM420Series(DJIUpDeviceType dJIUpDeviceType0) {
    }

    public static boolean isRTKSeries(DJIUpDeviceType dJIUpDeviceType0) {
    }

    public static boolean isRcSeries(DJIUpDeviceType dJIUpDeviceType0) {
    }

    public static boolean isSepRc(DJIUpDeviceType dJIUpDeviceType0) {
    }

    public static boolean isSupportCompareOffline(DJIUpDeviceType dJIUpDeviceType0) {
        return dJIUpDeviceType0 == null ? false : (dJIUpDeviceType0.isOffline()) || dJIUpDeviceType0 == DJIUpDeviceType.rc240 || dJIUpDeviceType0 == DJIUpDeviceType.wm240 || dJIUpDeviceType0 == DJIUpDeviceType.rc010 || dJIUpDeviceType0 == DJIUpDeviceType.wm245 || dJIUpDeviceType0 == DJIUpDeviceType.wm246 || dJIUpDeviceType0 == DJIUpDeviceType.rc245 || dJIUpDeviceType0 == DJIUpDeviceType.rc246 || dJIUpDeviceType0 == DJIUpDeviceType.rc011 || dJIUpDeviceType0 == DJIUpDeviceType.wm247;
    }

    public static boolean isSupportUpAutoRepeat(DJIUpDeviceType dJIUpDeviceType0) {
        return !DJIUpConstants.iWw && !DJIUpConstants.iWx && !DJIUpConstants.iWy ? false : dJIUpDeviceType0 == DJIUpDeviceType.wm240 || dJIUpDeviceType0 == DJIUpDeviceType.rc240 || dJIUpDeviceType0 == DJIUpDeviceType.rc010 || dJIUpDeviceType0 == DJIUpDeviceType.wm230 || dJIUpDeviceType0 == DJIUpDeviceType.rc230 || dJIUpDeviceType0 == DJIUpDeviceType.wm245 || dJIUpDeviceType0 == DJIUpDeviceType.wm246 || dJIUpDeviceType0 == DJIUpDeviceType.rc245 || dJIUpDeviceType0 == DJIUpDeviceType.rc246 || dJIUpDeviceType0 == DJIUpDeviceType.rc011 || dJIUpDeviceType0 == DJIUpDeviceType.rc420 || dJIUpDeviceType0 == DJIUpDeviceType.pm420 || dJIUpDeviceType0 == DJIUpDeviceType.bs420 || dJIUpDeviceType0 == DJIUpDeviceType.wm247;
    }

    // String Decryptor: 1 succeeded, 0 failed
    public static boolean isTarAllCfg(DJIUpDeviceType dJIUpDeviceType0) {
    }

    public boolean isTlvMode() {
    }

    public static boolean isUpTogether(DJIUpDeviceType dJIUpDeviceType0) {
    }

    public boolean isUseMultiFile() {
    }

    public boolean isUseTar() {
    }

    public static boolean isWM220Series(DJIUpDeviceType dJIUpDeviceType0) {
    }

    @Override
    public String toString() {
    }

    public static DJIUpDeviceType valueOf(String s) {
        return (DJIUpDeviceType)Enum.valueOf(DJIUpDeviceType.class, s);
    }

    public static DJIUpDeviceType[] values() {
    }

    class dji.dbox.upgrade.p4.constants.DJIUpDeviceType.1 {
        static final int[] gsv;

        static {
        }
    }

}

