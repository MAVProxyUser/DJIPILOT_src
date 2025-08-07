package dji.sdksharedlib.util;

import java.util.Map.Entry;
import java.util.Map;
import java.util.Objects;

public class AreaCodeLookUp {
    public static final Map mqL;
    private static final Object[][] mqM;

    static {
    }

    public static String TS(int v) {
        for(Object object0: AreaCodeLookUp.mqL.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            if(!Objects.equals(map$Entry0.getValue(), Integer.valueOf(v))) {
                continue;
            }
            return (String)map$Entry0.getKey();
        }
        return "";
    }
}

