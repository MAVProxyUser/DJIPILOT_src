package com.amap.api.services.geocoder;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IGeocodeSearch;
import java.util.List;

public final class GeocodeSearch {
    public interface OnGeocodeSearchListener {
        void onGeocodeSearched(GeocodeResult arg1, int arg2);

        void onRegeocodeSearched(RegeocodeResult arg1, int arg2);
    }

    public static final String AMAP;
    public static final String GPS;
    private IGeocodeSearch a;

    public GeocodeSearch(Context context0) {
    }

    public RegeocodeAddress getFromLocation(RegeocodeQuery regeocodeQuery0) throws AMapException {
        return this.a == null ? null : this.a.getFromLocation(regeocodeQuery0);
    }

    public void getFromLocationAsyn(RegeocodeQuery regeocodeQuery0) {
    }

    public List getFromLocationName(GeocodeQuery geocodeQuery0) throws AMapException {
        return this.a == null ? null : this.a.getFromLocationName(geocodeQuery0);
    }

    public void getFromLocationNameAsyn(GeocodeQuery geocodeQuery0) {
    }

    public void setOnGeocodeSearchListener(OnGeocodeSearchListener geocodeSearch$OnGeocodeSearchListener0) {
    }
}

