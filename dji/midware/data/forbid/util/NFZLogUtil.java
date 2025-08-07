package dji.midware.data.forbid.util;

import dji.log.DJILogHelper;
import dji.log.GlobalConfig;
import java.text.SimpleDateFormat;

public class NFZLogUtil {
    private static boolean DEBUG;
    private static final String NFZ_SAVE_DIR;
    private static SimpleDateFormat df;

    static {
    }

    public static void LOGD(String s) {
        if(GlobalConfig.LOG_DEBUGGABLE) {
            DJILogHelper.getInstance().LOGD("nfz", s, true, true);
        }
    }

    public static void savedLOGD(String s) {
    }

    public static void savedLOGE(String s) {
    }

    public static void savedLOGI(String s) {
    }
}

