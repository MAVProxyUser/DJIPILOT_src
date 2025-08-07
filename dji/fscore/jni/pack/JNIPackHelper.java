package dji.fscore.jni.pack;

import dji.fscore.jni.IJNICommonEnum;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.CmdIdFlyc.CmdIdType;
import dji.midware.data.config.P3.CmdSet;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.interfaces.CmdIdInterface;
import dji.midware.interfaces.DJIDataCallBack;

public class JNIPackHelper {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class JNIPackType extends Enum {
        private static final JNIPackType[] $VALUES;
        public static final enum JNIPackType QueryLicenseIdWithAreaId;
        public static final enum JNIPackType QueryLicenseKeyVersion;
        public static final enum JNIPackType RemoveLicensesInTheAircraft;
        public static final enum JNIPackType RequestLicenseInfoList;
        public static final enum JNIPackType RequestLicenseSwitchEnable;
        public static final enum JNIPackType RequestV1WhiteListEnable;
        public static final enum JNIPackType SendAppGPS;
        public static final enum JNIPackType SendAppTFR;
        public static final enum JNIPackType SendDJIFlightTFR;
        public static final enum JNIPackType SendLicenseData;
        public static final enum JNIPackType SendUserId;
        public static final enum JNIPackType SendV1WhiteListData;
        public static final enum JNIPackType UNKNOWN;
        private boolean hasResultCode;
        private CmdIdInterface mCmdId;
        private CmdSet mCmdSet;
        private int mReceiverId;
        private DeviceType mReceiverType;
        private int mValue;
        private static volatile JNIPackType[] sValues;

        static {
            JNIPackType.SendAppGPS = new JNIPackType("SendAppGPS", 0, 0, CmdSet.FLYC, CmdIdType.SendGpsToFlyc, false);
            JNIPackType.SendAppTFR = new JNIPackType("SendAppTFR", 1, 1, CmdSet.FLYC, CmdIdType.SetFlyForbidAreaData, false);
            JNIPackType.SendDJIFlightTFR = new JNIPackType("SendDJIFlightTFR", 2, 2, CmdSet.FLYC, CmdIdType.UpdateFlyforbidArea, true, DeviceType.SINGLE, 5);
            JNIPackType.SendLicenseData = new JNIPackType("SendLicenseData", 3, 3, CmdSet.ADS_B, dji.midware.data.config.P3.CmdIdADS_B.CmdIdType.SendWhiteList, true);
            JNIPackType.SendUserId = new JNIPackType("SendUserId", 4, 4, CmdSet.ADS_B, dji.midware.data.config.P3.CmdIdADS_B.CmdIdType.SetUserId, false);
            JNIPackType.SendV1WhiteListData = new JNIPackType("SendV1WhiteListData", 5, 5, CmdSet.FLYC, CmdIdType.UploadUnlimitAreas, false);
            JNIPackType.RequestLicenseInfoList = new JNIPackType("RequestLicenseInfoList", 6, 6, CmdSet.ADS_B, dji.midware.data.config.P3.CmdIdADS_B.CmdIdType.RequestLicense, true);
            JNIPackType.RequestLicenseSwitchEnable = new JNIPackType("RequestLicenseSwitchEnable", 7, 7, CmdSet.ADS_B, dji.midware.data.config.P3.CmdIdADS_B.CmdIdType.SetLicenseEnabled, true);
            JNIPackType.QueryLicenseIdWithAreaId = new JNIPackType("QueryLicenseIdWithAreaId", 8, 8, CmdSet.ADS_B, dji.midware.data.config.P3.CmdIdADS_B.CmdIdType.GetLicenseId, true);
            JNIPackType.QueryLicenseKeyVersion = new JNIPackType("QueryLicenseKeyVersion", 9, 9, CmdSet.ADS_B, dji.midware.data.config.P3.CmdIdADS_B.CmdIdType.GetKeyVersion, true);
            JNIPackType.RequestV1WhiteListEnable = new JNIPackType("RequestV1WhiteListEnable", 10, 10, CmdSet.FLYC, CmdIdType.EnableUnlimitAreas, false);
            JNIPackType.RemoveLicensesInTheAircraft = new JNIPackType("RemoveLicensesInTheAircraft", 11, 11, CmdSet.ADS_B, dji.midware.data.config.P3.CmdIdADS_B.CmdIdType.ClearUnlockInfo, true);
            JNIPackType.UNKNOWN = new JNIPackType("UNKNOWN", 12, 0xFF, CmdSet.OTHER, CmdIdType.Other, false);
            JNIPackType.$VALUES = new JNIPackType[]{JNIPackType.SendAppGPS, JNIPackType.SendAppTFR, JNIPackType.SendDJIFlightTFR, JNIPackType.SendLicenseData, JNIPackType.SendUserId, JNIPackType.SendV1WhiteListData, JNIPackType.RequestLicenseInfoList, JNIPackType.RequestLicenseSwitchEnable, JNIPackType.QueryLicenseIdWithAreaId, JNIPackType.QueryLicenseKeyVersion, JNIPackType.RequestV1WhiteListEnable, JNIPackType.RemoveLicensesInTheAircraft, JNIPackType.UNKNOWN};
            JNIPackType.sValues = null;
        }

        private JNIPackType(String s, int v, int v1, CmdSet cmdSet0, CmdIdInterface cmdIdInterface0, boolean z) {
        }

        private JNIPackType(String s, int v, int v1, CmdSet cmdSet0, CmdIdInterface cmdIdInterface0, boolean z, DeviceType deviceType0, int v2) {
        }

        static boolean access$000(JNIPackType jNIPackHelper$JNIPackType0) {
        }

        static int access$100(JNIPackType jNIPackHelper$JNIPackType0) {
        }

        static DeviceType access$200(JNIPackType jNIPackHelper$JNIPackType0) {
        }

        public CmdIdInterface getCmdId() {
        }

        public CmdSet getCmdSet() {
        }

        public static JNIPackType ofValue(int v) {
        }

        public static JNIPackType valueOf(String s) {
        }

        public static JNIPackType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class PackState extends Enum implements IJNICommonEnum {
        private static final PackState[] $VALUES;
        public static final enum PackState Cancel;
        public static final enum PackState Success;
        public static final enum PackState Timeout;
        int mValue;

        static {
            PackState.Success = new PackState("Success", 0, 0);
            PackState.Timeout = new PackState("Timeout", 1, 1);
            PackState.Cancel = new PackState("Cancel", 2, 2);
            PackState.$VALUES = new PackState[]{PackState.Success, PackState.Timeout, PackState.Cancel};
        }

        private PackState(String s, int v, int v1) {
        }

        @Override  // dji.fscore.jni.IJNICommonEnum
        public int getValue() {
        }

        public static PackState valueOf(String s) {
        }

        public static PackState[] values() {
            return (PackState[])PackState.$VALUES.clone();
        }
    }

    private static byte[] mDefaultByteData;

    static {
    }

    static byte[] access$300() {
    }

    public static void callSendPackMethod(int v, int v1, byte[] arr_b, int v2, int v3, float f, JNIPackReceiver jNIPackReceiver0, JNIPackCommonCallback jNIPackCommonCallback0) {

        final class dji.fscore.jni.pack.JNIPackHelper.1 implements DJIDataCallBack {
            final JNIPackCommonCallback val$callback;

            dji.fscore.jni.pack.JNIPackHelper.1(JNIPackCommonCallback jNIPackCommonCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                byte[] arr_b = JNIPackHelper.access$300();
                int v = JNIPackHelper.access$300().length;
                this.val$callback.onResult(PackState.Timeout.getValue(), arr_b, v, 0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                byte[] arr_b = ((FlySafeJNIPackSender)object0).getRecData();
                int v = ((FlySafeJNIPackSender)object0).isHasResultCode() ? ((FlySafeJNIPackSender)object0).getResultCode() : 0;
                this.val$callback.onResult(PackState.Success.getValue(), arr_b, arr_b.length, v);
            }
        }

    }

    public static native void native_PackCallback(long arg0, int arg1, byte[] arg2, int arg3, int arg4) {
    }
}

