package com.amap.api.services.interfaces;

import com.amap.api.services.core.AMapException;
import com.amap.api.services.geocoder.GeocodeQuery;
import com.amap.api.services.geocoder.GeocodeSearch.OnGeocodeSearchListener;
import com.amap.api.services.geocoder.RegeocodeAddress;
import com.amap.api.services.geocoder.RegeocodeQuery;
import java.util.List;

public interface IGeocodeSearch {
    RegeocodeAddress getFromLocation(RegeocodeQuery arg1) throws AMapException;

    void getFromLocationAsyn(RegeocodeQuery arg1);

    List getFromLocationName(GeocodeQuery arg1) throws AMapException;

    void getFromLocationNameAsyn(GeocodeQuery arg1);

    void setOnGeocodeSearchListener(OnGeocodeSearchListener arg1);
}

