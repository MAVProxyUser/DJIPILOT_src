package dji.sdksharedlib.util;

import android.content.Context;
import dji.common.flightcontroller.flyzone.FlyZoneInformation;
import dji.common.flightcontroller.flyzone.SubFlyZoneShape;
import dji.common.flysafe.notification.FlySafeNotification;
import dji.flysafe.RTHTipsEventType;
import dji.fscore.jni.unlock.JNIWarnModelWrappers.ShowCDLWarningWrapper;
import dji.fscore.jni.unlock.JNIWarnModelWrappers.ShowTipsWrapper;
import dji.fscore.jni.unlock.JNIWarnModelWrappers.ShowWarningWrapper;
import dji.midware.data.forbid.model.FlyForbidElement.AreaShape;
import dji.midware.data.forbid.model.FlyForbidElement;

public class FlySafeUtils {
    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, Object[] arr_object) {
    }

    private static FlySafeNotification Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, RTHTipsEventType rTHTipsEventType0) {
    }

    private static FlySafeNotification Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, ShowCDLWarningWrapper jNIWarnModelWrappers$ShowCDLWarningWrapper0) {
    }

    private static FlySafeNotification Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, ShowTipsWrapper jNIWarnModelWrappers$ShowTipsWrapper0) {
    }

    public static FlySafeNotification Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, ShowTipsWrapper jNIWarnModelWrappers$ShowTipsWrapper0, ShowWarningWrapper jNIWarnModelWrappers$ShowWarningWrapper0, ShowCDLWarningWrapper jNIWarnModelWrappers$ShowCDLWarningWrapper0, RTHTipsEventType rTHTipsEventType0) {
    }

    private static FlySafeNotification Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, ShowWarningWrapper jNIWarnModelWrappers$ShowWarningWrapper0) {
    }

    public static SubFlyZoneShape transformShapeType(AreaShape flyForbidElement$AreaShape0) {
        if(flyForbidElement$AreaShape0 != AreaShape.SINGLE_POLYGON && flyForbidElement$AreaShape0 != AreaShape.MULTI_POLYGON) {
            return flyForbidElement$AreaShape0 == AreaShape.CIRCLE ? SubFlyZoneShape.CYLINDER : SubFlyZoneShape.UNKNOWN;
        }
        return SubFlyZoneShape.POLYGON;
    }

    public static FlyZoneInformation translateForbidElement(FlyForbidElement flyForbidElement0) {
    }

    class dji.sdksharedlib.util.FlySafeUtils.1 {
        static final int[] mra;

        static {
        }
    }

}

