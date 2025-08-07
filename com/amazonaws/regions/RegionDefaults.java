package com.amazonaws.regions;

import java.util.List;
import java.util.Map;

class RegionDefaults {
    public static List getRegions() {
    }

    private static void updateRegion(Region region0, String s, String s1, boolean z, boolean z1) {
        Map map0 = region0.getHttpSupport();
        Map map1 = region0.getHttpsSupport();
        region0.getServiceEndpoints().put(s, s1);
        map0.put(s, Boolean.valueOf(z));
        map1.put(s, Boolean.valueOf(z1));
    }
}

