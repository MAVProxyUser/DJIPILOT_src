package com.amap.api.mapcore.util;

import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.autonavi.amap.mapcore.Inner_3dMap_location;
import com.autonavi.amap.mapcore.Inner_3dMap_locationListener;
import com.autonavi.amap.mapcore.Inner_3dMap_locationOption.Inner_3dMap_Enum_LocationMode;
import com.autonavi.amap.mapcore.Inner_3dMap_locationOption;

public final class kb {
    public static Inner_3dMap_location a;
    jo b;

    static {
    }

    private static AMapLocationClientOption a(Inner_3dMap_locationOption inner_3dMap_locationOption0) {
    }

    public static Inner_3dMap_location a(AMapLocation aMapLocation0) {
    }

    public static void a(Object object0, Inner_3dMap_locationOption inner_3dMap_locationOption0) {
    }

    public final void a(Object object0, Inner_3dMap_locationListener inner_3dMap_locationListener0) {
        if(this.b == null) {
            this.b = new jo();
        }
        this.b.a(inner_3dMap_locationListener0);
        ((AMapLocationClient)object0).setLocationListener(this.b);
    }

    final class com.amap.api.mapcore.util.kb.1 {
        static final int[] a;

        static {
            com.amap.api.mapcore.util.kb.1.a = new int[Inner_3dMap_Enum_LocationMode.values().length];
            try {
                com.amap.api.mapcore.util.kb.1.a[Inner_3dMap_Enum_LocationMode.Battery_Saving.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.amap.api.mapcore.util.kb.1.a[Inner_3dMap_Enum_LocationMode.Device_Sensors.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.amap.api.mapcore.util.kb.1.a[Inner_3dMap_Enum_LocationMode.Hight_Accuracy.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

