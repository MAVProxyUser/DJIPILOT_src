package com.amap.api.services.interfaces;

import com.amap.api.services.cloud.CloudSearch.OnCloudSearchListener;
import com.amap.api.services.cloud.CloudSearch.Query;

public interface ICloudSearch {
    void searchCloudAsyn(Query arg1);

    void searchCloudDetailAsyn(String arg1, String arg2);

    void setOnCloudSearchListener(OnCloudSearchListener arg1);
}

