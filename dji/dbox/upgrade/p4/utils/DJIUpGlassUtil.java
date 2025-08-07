package dji.dbox.upgrade.p4.utils;

import dji.midware.data.model.P3.DataGlassGetPushCheckStatus;
import dji.midware.data.model.P3.DataGlassPushParam.GlassType;

public class DJIUpGlassUtil {
    public static boolean cQY() {
        return DataGlassGetPushCheckStatus.getInstance().isGetted();
    }

    public static GlassType cQZ() {
    }

    public static boolean cRa() {
    }

    public static boolean cRb() {
        return (DJIUpGlassUtil.cQY()) && DJIUpGlassUtil.cQZ() == GlassType.ZV810Adv;
    }
}

