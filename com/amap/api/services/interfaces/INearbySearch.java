package com.amap.api.services.interfaces;

import com.amap.api.services.core.AMapException;
import com.amap.api.services.nearby.NearbySearch.NearbyListener;
import com.amap.api.services.nearby.NearbySearch.NearbyQuery;
import com.amap.api.services.nearby.NearbySearchResult;
import com.amap.api.services.nearby.UploadInfo;
import com.amap.api.services.nearby.UploadInfoCallback;

public interface INearbySearch {
    void addNearbyListener(NearbyListener arg1);

    void clearUserInfoAsyn();

    void destroy();

    void removeNearbyListener(NearbyListener arg1);

    NearbySearchResult searchNearbyInfo(NearbyQuery arg1) throws AMapException;

    void searchNearbyInfoAsyn(NearbyQuery arg1);

    void setUserID(String arg1);

    void startUploadNearbyInfoAuto(UploadInfoCallback arg1, int arg2);

    void stopUploadNearbyInfoAuto();

    void uploadNearbyInfoAsyn(UploadInfo arg1);
}

