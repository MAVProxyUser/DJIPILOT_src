package dji.internal.geofeature.flyforbid;

import dji.common.flightcontroller.flyzone.CustomUnlockZone;
import dji.common.flightcontroller.flyzone.FlyZoneInformation;
import dji.common.flightcontroller.flyzone.SubFlyZoneShape;
import dji.common.flysafe.UnlockZoneType;
import dji.fscore.jni.unlock.JNIWarnModelWrappers.ShowCDLWarningWrapper;
import dji.fscore.jni.unlock.JNIWarnModelWrappers.ShowTipsWrapper;
import dji.fscore.jni.unlock.JNIWarnModelWrappers.ShowWarningWrapper;
import dji.internal.flyzone.CountDownLandingModel;
import dji.internal.flyzone.FlyZoneTipsModel;
import dji.internal.flyzone.FlyZoneWarningModel;
import dji.log.DJILog;
import dji.midware.data.forbid.model.FlyForbidElement.AreaShape;
import dji.midware.data.forbid.model.FlyForbidElement;
import dji.midware.data.forbid.model.FlyfrbLicenseV3Info;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class Utils {
    private static List extractPointsFromWkt(String s) {
    }

    private static UnlockZoneType getUnlockZoneType(FlyfrbLicenseV3Info flyfrbLicenseV3Info0) {
    }

    public static String getUserAccount() {
    }

    public static String getUserId() {
    }

    public static String getUserToken() {
    }

    public static boolean isAccountInfoValid() {
    }

    public static boolean isAccountTokenValid(String s) {
        return "N/A".equals(s) ^ 1;
    }

    public static boolean isInChina() {
    }

    public static boolean isInHongKong() {
    }

    public static boolean isInMacau() {
    }

    public static boolean isVerified() {
    }

    public static CountDownLandingModel transformCountDownLandingModel(ShowCDLWarningWrapper jNIWarnModelWrappers$ShowCDLWarningWrapper0) {
    }

    public static FlyZoneTipsModel transformFlyZoneTipsModel(ShowTipsWrapper jNIWarnModelWrappers$ShowTipsWrapper0) {
    }

    public static FlyZoneWarningModel transformFlyZoneWarningModel(ShowWarningWrapper jNIWarnModelWrappers$ShowWarningWrapper0) {
    }

    public static SubFlyZoneShape transformShapeType(AreaShape flyForbidElement$AreaShape0) {
    }

    public static FlyZoneInformation translateForbidElement(FlyForbidElement flyForbidElement0) {
    }

    private static FlyZoneInformation translateForbidElement(FlyForbidElement flyForbidElement0, int v, String s, String s1, boolean z) {
    }

    private static List translatePoints(List list0) {
    }

    public static CustomUnlockZone translateToCustomUnlockZone(Object object0) {
    }

    public static List translateToFlyZoneInformation(Object object0) {
    }

    public static void upZipFile(File file0) throws IOException {
        ZipFile zipFile0 = new ZipFile(file0);
        Enumeration enumeration0 = zipFile0.entries();
        byte[] arr_b = new byte[0x400];
        while(enumeration0.hasMoreElements()) {
            ZipEntry zipEntry0 = (ZipEntry)enumeration0.nextElement();
            if(zipEntry0.isDirectory()) {
                continue;
            }
            BufferedInputStream bufferedInputStream0 = new BufferedInputStream(zipFile0.getInputStream(zipEntry0));
            String s;
            for(s = ""; true; s = s + new String(arr_b, 0, v, Charset.forName("UTF-8"))) {
                int v = bufferedInputStream0.read(arr_b, 0, 0x400);
                if(v == -1) {
                    break;
                }
            }
            DJILog.d("fly_unlimit", s, new Object[0]);
            bufferedInputStream0.close();
        }
        zipFile0.close();
    }

    private static FlyZoneInformation wrapUpFlyZoneInformation(int v, int v1, String s, String s1, boolean z) {
    }

    class dji.internal.geofeature.flyforbid.Utils.1 {
        static final int[] $SwitchMap$dji$common$useraccount$UserAccountState;
        static final int[] $SwitchMap$dji$pilot$flyforbid$FlyfrbTipEventManager$NewFlyFrbUIAction;

        static {
        }
    }

}

