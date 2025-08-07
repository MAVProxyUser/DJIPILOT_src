package com.amap.api.services.interfaces;

import com.amap.api.services.core.AMapException;
import com.amap.api.services.traffic.CircleTrafficQuery;
import com.amap.api.services.traffic.RoadTrafficQuery;
import com.amap.api.services.traffic.TrafficSearch.OnTrafficSearchListener;
import com.amap.api.services.traffic.TrafficStatusResult;

public interface ITrafficSearch {
    TrafficStatusResult loadTrafficByCircle(CircleTrafficQuery arg1) throws AMapException;

    void loadTrafficByCircleAsyn(CircleTrafficQuery arg1);

    TrafficStatusResult loadTrafficByRoad(RoadTrafficQuery arg1) throws AMapException;

    void loadTrafficByRoadAsyn(RoadTrafficQuery arg1);

    void setTrafficSearchListener(OnTrafficSearchListener arg1);
}

