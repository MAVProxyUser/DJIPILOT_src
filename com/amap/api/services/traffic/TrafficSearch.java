package com.amap.api.services.traffic;

import android.content.Context;
import com.amap.api.services.a.bc;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.ITrafficSearch;

public class TrafficSearch {
    public interface OnTrafficSearchListener {
        void onRoadTrafficSearched(TrafficStatusResult arg1, int arg2);
    }

    public static int ROAD_LEVEL_CITY_QUICK_WAY;
    public static int ROAD_LEVEL_HIGH_WAY;
    public static int ROAD_LEVEL_HIGH_WAY_BYROAD;
    public static int ROAD_LEVEL_MAIN_WAY;
    public static int ROAD_LEVEL_NONAME_WAY;
    public static int ROAD_LEVEL_NORMAL_WAY;
    private ITrafficSearch a;

    static {
    }

    public TrafficSearch(Context context0) {
        if(this.a == null) {
            try {
                this.a = new bc(context0);
            }
            catch(Exception exception0) {
                exception0.printStackTrace();
            }
            return;
        }
    }

    public TrafficStatusResult loadTrafficByCircle(CircleTrafficQuery circleTrafficQuery0) throws AMapException {
    }

    public void loadTrafficByCircleAsyn(CircleTrafficQuery circleTrafficQuery0) {
    }

    public TrafficStatusResult loadTrafficByRoad(RoadTrafficQuery roadTrafficQuery0) throws AMapException {
    }

    public void loadTrafficByRoadAsyn(RoadTrafficQuery roadTrafficQuery0) {
    }

    public void setTrafficSearchListener(OnTrafficSearchListener trafficSearch$OnTrafficSearchListener0) {
    }
}

