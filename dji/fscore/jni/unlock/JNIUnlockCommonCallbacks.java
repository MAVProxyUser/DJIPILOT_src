package dji.fscore.jni.unlock;

import dji.fscore.jni.IJNICommonEnum;

public class JNIUnlockCommonCallbacks {
    public interface JNIUnlockCallback {
        void onFailure(int arg1);

        void onSuccess();
    }

    public interface JNIUnlockCommonCallbackWith {
        void onFailure(int arg1);

        void onSuccess(Object arg1);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class JNIUnlockError extends Enum implements IJNICommonEnum {
        private static final JNIUnlockError[] $VALUES;
        public static final enum JNIUnlockError DataBaseErrorStart;
        public static final enum JNIUnlockError DataBaseFileError;
        public static final enum JNIUnlockError DataBaseFileUnknownError;
        public static final enum JNIUnlockError DataBaseInvalidParams;
        public static final enum JNIUnlockError DataBaseNotReady;
        public static final enum JNIUnlockError FetchLicenseDataInvalidKeyVersionError;
        public static final enum JNIUnlockError FetchLicenseDataLowFirmwareVersionError;
        public static final enum JNIUnlockError FetchLicenseDataNoDataError;
        public static final enum JNIUnlockError FetchLicenseDataOldDataError;
        public static final enum JNIUnlockError FetchLicenseDataUnlockVersionError;
        public static final enum JNIUnlockError FetchLicenseIdNoLicenseError;
        public static final enum JNIUnlockError LicenseUnlockErrorStart;
        public static final enum JNIUnlockError LicenseUnlockFCOpQueryFailed;
        public static final enum JNIUnlockError LicenseUnlockFCOpSetEnableFailed;
        public static final enum JNIUnlockError LicenseUnlockInvalidAreaIds;
        public static final enum JNIUnlockError LicenseUnlockNotSupported;
        public static final enum JNIUnlockError LicenseUnlockServerInvalidTokenError;
        public static final enum JNIUnlockError LicenseUnlockServerJsonDataParseError;
        public static final enum JNIUnlockError LicenseUnlockServerNotUnlockableAreaError;
        public static final enum JNIUnlockError LicenseUnlockServerTooMuchLicenseError;
        public static final enum JNIUnlockError LicenseUnlockServerUnidentifiedPhoneError;
        public static final enum JNIUnlockError LicenseUnlockServerUnlockTooManyAreasError;
        public static final enum JNIUnlockError LicenseUnlockUnknownError;
        public static final enum JNIUnlockError LocalUserTokenIsInvalid;
        public static final enum JNIUnlockError NetworkingCheckSignatureError;
        public static final enum JNIUnlockError NetworkingErrorStart;
        public static final enum JNIUnlockError NetworkingInvalidRequeset;
        public static final enum JNIUnlockError NetworkingNoNetworking;
        public static final enum JNIUnlockError NetworkingOperationCancelByUser;
        public static final enum JNIUnlockError NetworkingPageNotFound;
        public static final enum JNIUnlockError NetworkingServerDataError;
        public static final enum JNIUnlockError NetworkingSignatureError;
        public static final enum JNIUnlockError NetworkingUnknownError;
        public static final enum JNIUnlockError NetworkingUserIsNotLogin;
        public static final enum JNIUnlockError NoError;
        public static final enum JNIUnlockError PackManagerErrorStart;
        public static final enum JNIUnlockError PackManagerTimeout;
        public static final enum JNIUnlockError PackManagerUnknownError;
        public static final enum JNIUnlockError PackManagerWrongDeviceId;
        public static final enum JNIUnlockError PackManagerWrongSerialNumber;
        public static final enum JNIUnlockError PackManagerWrongUnlockVersion;
        public static final enum JNIUnlockError RemoveLicensesFailedForAircraftInAir;
        public static final enum JNIUnlockError RemoveLicensesNotSupported;
        public static final enum JNIUnlockError SetLicenseEnableDroneInSky;
        public static final enum JNIUnlockError SetLicenseEnableNoSuchLicense;
        public static final enum JNIUnlockError SetLicenseEnableParamError;
        public static final enum JNIUnlockError SetLicenseEnableUserIdError;
        public static final enum JNIUnlockError SetLicenseEnableVersionNotMatch;
        public static final enum JNIUnlockError UploadLicenseDataCrcCheckFailed;
        public static final enum JNIUnlockError UploadLicenseDataDroneInSky;
        public static final enum JNIUnlockError UploadLicenseDataError;
        public static final enum JNIUnlockError UploadLicenseDataIndexError;
        public static final enum JNIUnlockError UploadLicenseDataSNCheckFailed;
        public static final enum JNIUnlockError UploadLicenseDataUserIdError;
        public static final enum JNIUnlockError UploadLicenseDataVersionCheckError;
        int mValue;
        private static volatile JNIUnlockError[] sValues;

        static {
        }

        private JNIUnlockError(String s, int v, int v1) {
        }

        @Override  // dji.fscore.jni.IJNICommonEnum
        public int getValue() {
        }

        public static JNIUnlockError ofValue(int v) {
        }

        public static JNIUnlockError valueOf(String s) {
        }

        public static JNIUnlockError[] values() {
        }
    }

    public interface UnlockCallbackWithErrorEnum {
        void onFailure(JNIUnlockError arg1);

        void onSuccess();
    }

    public interface UnlockCommonCallbackWithInfo {
        void onFailure(JNIUnlockError arg1);

        void onSuccess(Object arg1);
    }

    private static int ERROR_NUM;

    static {
    }

    static int access$002(int v) {
        JNIUnlockCommonCallbacks.ERROR_NUM = v;
        return v;
    }

    static int access$004() {
    }
}

