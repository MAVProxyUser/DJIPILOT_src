package com.amap.api.services.district;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IDistrictSearch;

public class DistrictSearch {
    public interface OnDistrictSearchListener {
        void onDistrictSearched(DistrictResult arg1);
    }

    private IDistrictSearch a;

    public DistrictSearch(Context context0) {
    }

    public DistrictSearchQuery getQuery() {
        return this.a == null ? null : this.a.getQuery();
    }

    public DistrictResult searchDistrict() throws AMapException {
    }

    public void searchDistrictAnsy() {
    }

    public void searchDistrictAsyn() {
    }

    public void setOnDistrictSearchListener(OnDistrictSearchListener districtSearch$OnDistrictSearchListener0) {
    }

    public void setQuery(DistrictSearchQuery districtSearchQuery0) {
    }
}

