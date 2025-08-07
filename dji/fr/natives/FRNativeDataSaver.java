package dji.fr.natives;

import android.os.Handler.Callback;
import android.os.Message;
import dji.fr.model.FRObject.FRFirmwareVersionData;
import dji.fr.model.FRObject.NavigationGroupData;
import dji.fr.utils.StaticHandler.StaticHoler;
import dji.fr.utils.StaticHandler;
import java.util.List;

public class FRNativeDataSaver {
    private static final int MSG_UPDATE_LOW_FREQ_CUSTOM_DATA;
    private static final int MSG_UPDATE_NAVIGATION_GROUP_DATA;
    private static final String TAG;
    public static List mFirmwareVersionList;
    private static StaticHandler mHandler;
    public static boolean mIsJoystick;
    public static NavigationGroupData mNavigationGroupData;
    public static int mStickStyle;

    static {
    }

    private static void LOGD(String s) {
    }

    private static void LOGE(String s) {
    }

    public static FRFirmwareVersionData[] onFirmwareVersionUpdate() {
    }

    public static void onLowFreqCustomDataUpdate() {
    }

    public static void onNavigationGroupDataUpdate() {
    }

    public static void resetAll() {
    }

    final class dji.fr.natives.FRNativeDataSaver.2 implements Handler.Callback {
        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
            switch(message0.what) {
                case 1: {
                    FRCore.updateAppRCStickStyle(FRNativeDataSaver.mIsJoystick, FRNativeDataSaver.mStickStyle);
                    return false;
                }
                case 2: {
                    FRCore.updateNavigationGroupData(FRNativeDataSaver.mNavigationGroupData.jec.value(), FRNativeDataSaver.mNavigationGroupData.jed, FRNativeDataSaver.mNavigationGroupData.jee, FRNativeDataSaver.mNavigationGroupData.jef);
                    return false;
                }
                default: {
                    return false;
                }
            }
        }
    }


    final class dji.fr.natives.FRNativeDataSaver.1 implements StaticHoler {
        @Override  // dji.fr.utils.StaticHandler$StaticHoler
        public boolean isFinished() {
            return false;
        }
    }

}

