package dji.fscore.jni;

import dji.flysafe.ShowRTHTipsContext;
import dji.fscore.jni.unlock.JNIUnlockCommonCallbacks.JNIUnlockCommonCallbackWith;
import dji.fscore.jni.unlock.JNIWarnModelWrappers.ShowCDLWarningWrapper;
import dji.midware.data.forbid.util.NFZLogUtil;
import dji.midware.util.DJIEventBusUtil;
import java.io.IOException;

public class JNIFSHintHelper {
    static final class LazyHolder {
        private static final JNIFSHintHelper INSTANCE;

        static {
        }

        static JNIFSHintHelper access$000() {
        }
    }

    private static final String TAG;
    private static ShowCDLWarningWrapper mCDLWarningWrapper;

    static {
        JNIFSHintHelper.mCDLWarningWrapper = new ShowCDLWarningWrapper();
    }

    private static void acceptEventFromJni(int v, byte[] arr_b) {
    }

    public static ShowCDLWarningWrapper getCDLWarningWrapper() {
    }

    public static JNIFSHintHelper getInstance() {
    }

    private static void handleChinaAirportWarningEvent(byte[] arr_b) {
    }

    private static void handleFlySafeLimitInfoEvent(byte[] arr_b) {
    }

    private static void handleSupervisorEvent(byte[] arr_b) {
    }

    public static native void native_fetchLimitArea(int arg0, JNIUnlockCommonCallbackWith arg1) {
    }

    public static native byte[] native_fetchLimitAreaSync(int arg0) {
    }

    public static native void native_fetchLimitAreas(LatLngJni arg0, int arg1, boolean arg2, JNIUnlockCommonCallbackWith arg3) {
    }

    private static void postCDLAlert(byte[] arr_b) {
    }

    private static void postNormalAlert(byte[] arr_b) {
    }

    private static void postNormalTips(byte[] arr_b) {
    }

    private static void postRTHTips(byte[] arr_b) {
        ShowRTHTipsContext showRTHTipsContext0;
        try {
            showRTHTipsContext0 = (ShowRTHTipsContext)ShowRTHTipsContext.ADAPTER.Illlllllllll(arr_b);
        }
        catch(IOException iOException0) {
            iOException0.printStackTrace();
            showRTHTipsContext0 = null;
        }
        if(showRTHTipsContext0 == null) {
            NFZLogUtil.savedLOGE("rth tips from jni fail, context null");
            return;
        }
        DJIEventBusUtil.getDefault().post(showRTHTipsContext0.type);
    }
}

