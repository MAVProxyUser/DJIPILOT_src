package com.dji.industry.pilot.map;

import android.content.Context;
import com.dji.industry.pilot.utils.CountryUtils;
import com.dji.mapkit.core.Mapkit;
import dji.log.DJILog;
import java.util.List;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class MapServiceLogic {
    private static final String TAG;
    private static int fvv;
    public static final MapServiceLogic fvw;

    static {
    }

    private final void Uuuuuuuuu(Context context0) {
    }

    private final void Uuuuuuuuuu(Context context0) {
    }

    public final void init(Context context0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(context0, "context");
        Mapkit.lH(CountryUtils.isHongKong());
        Mapkit.lI(CountryUtils.isMacau());
        Mapkit.lG(CountryUtils.bNj());
        DJILog.logWriteI("MapServiceLogic", "init, currentMapSpinnerIndex=" + MapServiceLogic.fvv + ", isCN=" + ((Mapkit.bNj()) || (Mapkit.isInHongKong()) || (Mapkit.isInMacau())));
        this.Uuuuuuuuuu(context0);
        this.Uuuuuuuuu(context0);
    }

    private final void jv(String s) {
        if(s != null && s.length() != 0) {
            List list0 = StringsKt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, new String[]{":"}, false, 0, 6, null);
            Mapkit.mQ(((String)list0.get(new Random().nextInt(list0.size()))));
        }
    }
}

