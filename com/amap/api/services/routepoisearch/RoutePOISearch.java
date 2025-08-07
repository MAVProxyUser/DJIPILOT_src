package com.amap.api.services.routepoisearch;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IRoutePOISearch;

public class RoutePOISearch {
    public interface OnRoutePOISearchListener {
        void onRoutePoiSearched(RoutePOISearchResult arg1, int arg2);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RoutePOISearchType extends Enum {
        public static final enum RoutePOISearchType TypeATM;
        public static final enum RoutePOISearchType TypeFillingStation;
        public static final enum RoutePOISearchType TypeGasStation;
        public static final enum RoutePOISearchType TypeMaintenanceStation;
        public static final enum RoutePOISearchType TypeServiceArea;
        public static final enum RoutePOISearchType TypeToilet;
        private static final RoutePOISearchType[] a;

        static {
        }

        private RoutePOISearchType(String s, int v) {
        }

        public static RoutePOISearchType valueOf(String s) {
        }

        public static RoutePOISearchType[] values() {
        }
    }

    public static final int DrivingAvoidCongestion;
    public static final int DrivingDefault;
    public static final int DrivingNoExpressways;
    public static final int DrivingNoHighAvoidCongestionSaveMoney;
    public static final int DrivingNoHighWay;
    public static final int DrivingNoHighWaySaveMoney;
    public static final int DrivingSaveMoney;
    public static final int DrivingSaveMoneyAvoidCongestion;
    public static final int DrivingShortDistance;
    private IRoutePOISearch a;

    public RoutePOISearch(Context context0, RoutePOISearchQuery routePOISearchQuery0) {
    }

    public RoutePOISearchResult searchRoutePOI() throws AMapException {
    }

    public void searchRoutePOIAsyn() {
        IRoutePOISearch iRoutePOISearch0 = this.a;
        if(iRoutePOISearch0 != null) {
            iRoutePOISearch0.searchRoutePOIAsyn();
        }
    }

    public void setPoiSearchListener(OnRoutePOISearchListener routePOISearch$OnRoutePOISearchListener0) {
    }

    public void setQuery(RoutePOISearchQuery routePOISearchQuery0) {
    }
}

