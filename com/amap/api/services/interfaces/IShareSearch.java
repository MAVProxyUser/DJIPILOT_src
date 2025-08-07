package com.amap.api.services.interfaces;

import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonSharePoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.share.ShareSearch.OnShareSearchListener;
import com.amap.api.services.share.ShareSearch.ShareBusRouteQuery;
import com.amap.api.services.share.ShareSearch.ShareDrivingRouteQuery;
import com.amap.api.services.share.ShareSearch.ShareNaviQuery;
import com.amap.api.services.share.ShareSearch.ShareWalkRouteQuery;

public interface IShareSearch {
    String searchBusRouteShareUrl(ShareBusRouteQuery arg1) throws AMapException;

    void searchBusRouteShareUrlAsyn(ShareBusRouteQuery arg1);

    String searchDrivingRouteShareUrl(ShareDrivingRouteQuery arg1) throws AMapException;

    void searchDrivingRouteShareUrlAsyn(ShareDrivingRouteQuery arg1);

    String searchLocationShareUrl(LatLonSharePoint arg1) throws AMapException;

    void searchLocationShareUrlAsyn(LatLonSharePoint arg1);

    String searchNaviShareUrl(ShareNaviQuery arg1) throws AMapException;

    void searchNaviShareUrlAsyn(ShareNaviQuery arg1);

    String searchPoiShareUrl(PoiItem arg1) throws AMapException;

    void searchPoiShareUrlAsyn(PoiItem arg1);

    String searchWalkRouteShareUrl(ShareWalkRouteQuery arg1) throws AMapException;

    void searchWalkRouteShareUrlAsyn(ShareWalkRouteQuery arg1);

    void setOnShareSearchListener(OnShareSearchListener arg1);
}

