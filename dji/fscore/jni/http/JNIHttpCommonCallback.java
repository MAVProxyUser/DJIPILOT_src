package dji.fscore.jni.http;

import dji.fscore.jni.IJNICommonEnum;

public interface JNIHttpCommonCallback {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class JNIHttpErrorCode extends Enum implements IJNICommonEnum {
        private static final JNIHttpErrorCode[] $VALUES;
        public static final enum JNIHttpErrorCode CHECK_SIGNATURE_ERROR;
        public static final enum JNIHttpErrorCode INVALID_REQUEST;
        public static final enum JNIHttpErrorCode NO_ERROR;
        public static final enum JNIHttpErrorCode NO_NETWORKING;
        public static final enum JNIHttpErrorCode NetworkingUserIsNotLogin;
        public static final enum JNIHttpErrorCode PAGE_NOT_FOUND;
        public static final enum JNIHttpErrorCode SERVER_DATA_ERROR;
        public static final enum JNIHttpErrorCode SIGNATURE_ERROR;
        public static final enum JNIHttpErrorCode UNKNOWN_ERROR;
        int mValue;

        static {
            JNIHttpErrorCode.NO_ERROR = new JNIHttpErrorCode("NO_ERROR", 0, 0);
            JNIHttpErrorCode.NO_NETWORKING = new JNIHttpErrorCode("NO_NETWORKING", 1, 101);
            JNIHttpErrorCode.SERVER_DATA_ERROR = new JNIHttpErrorCode("SERVER_DATA_ERROR", 2, 102);
            JNIHttpErrorCode.SIGNATURE_ERROR = new JNIHttpErrorCode("SIGNATURE_ERROR", 3, 103);
            JNIHttpErrorCode.CHECK_SIGNATURE_ERROR = new JNIHttpErrorCode("CHECK_SIGNATURE_ERROR", 4, 104);
            JNIHttpErrorCode.INVALID_REQUEST = new JNIHttpErrorCode("INVALID_REQUEST", 5, 105);
            JNIHttpErrorCode.PAGE_NOT_FOUND = new JNIHttpErrorCode("PAGE_NOT_FOUND", 6, 106);
            JNIHttpErrorCode.NetworkingUserIsNotLogin = new JNIHttpErrorCode("NetworkingUserIsNotLogin", 7, 107);
            JNIHttpErrorCode.UNKNOWN_ERROR = new JNIHttpErrorCode("UNKNOWN_ERROR", 8, 0xC7);
            JNIHttpErrorCode.$VALUES = new JNIHttpErrorCode[]{JNIHttpErrorCode.NO_ERROR, JNIHttpErrorCode.NO_NETWORKING, JNIHttpErrorCode.SERVER_DATA_ERROR, JNIHttpErrorCode.SIGNATURE_ERROR, JNIHttpErrorCode.CHECK_SIGNATURE_ERROR, JNIHttpErrorCode.INVALID_REQUEST, JNIHttpErrorCode.PAGE_NOT_FOUND, JNIHttpErrorCode.NetworkingUserIsNotLogin, JNIHttpErrorCode.UNKNOWN_ERROR};
        }

        private JNIHttpErrorCode(String s, int v, int v1) {
            super(s, v);
            this.mValue = -1;
            this.mValue = v1;
        }

        @Override  // dji.fscore.jni.IJNICommonEnum
        public int getValue() {
        }

        public static JNIHttpErrorCode valueOf(String s) {
            return (JNIHttpErrorCode)Enum.valueOf(JNIHttpErrorCode.class, s);
        }

        public static JNIHttpErrorCode[] values() {
            return (JNIHttpErrorCode[])JNIHttpErrorCode.$VALUES.clone();
        }
    }

    public static final int JNI_HTTP_ERROR_CODE_START;

    void onResult(String arg1, String arg2, JNIHttpErrorCode arg3);
}

