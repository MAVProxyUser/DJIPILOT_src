package com.amap.api.services.nearby;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.interfaces.INearbySearch;

public class NearbySearch {
    public interface NearbyListener {
        void onNearbyInfoSearched(NearbySearchResult arg1, int arg2);

        void onNearbyInfoUploaded(int arg1);

        void onUserInfoCleared(int arg1);
    }

    public static class NearbyQuery {
        private LatLonPoint a;
        private NearbySearchFunctionType b;
        private int c;
        private int d;
        private int e;

        public LatLonPoint getCenterPoint() {
        }

        public int getCoordType() {
        }

        public int getRadius() {
            return this.c;
        }

        public int getTimeRange() {
        }

        public int getType() {
        }

        public void setCenterPoint(LatLonPoint latLonPoint0) {
        }

        public void setCoordType(int v) {
            switch(v) {
                case 0: 
                case 1: {
                    this.e = v;
                    return;
                }
                default: {
                    this.e = 1;
                    return;
                }
            }
        }

        public void setRadius(int v) {
        }

        public void setTimeRange(int v) {
        }

        public void setType(NearbySearchFunctionType nearbySearchFunctionType0) {
        }
    }

    public static final int AMAP;
    public static final int GPS;
    private static NearbySearch a;
    private INearbySearch b;

    private NearbySearch(Context context0) {
    }

    private void a() {
    }

    public void addNearbyListener(NearbyListener nearbySearch$NearbyListener0) {
    }

    public void clearUserInfoAsyn() {
    }

    public static void destroy() {
    }

    public static NearbySearch getInstance(Context context0) {
    }

    public void removeNearbyListener(NearbyListener nearbySearch$NearbyListener0) {
    }

    public NearbySearchResult searchNearbyInfo(NearbyQuery nearbySearch$NearbyQuery0) throws AMapException {
    }

    public void searchNearbyInfoAsyn(NearbyQuery nearbySearch$NearbyQuery0) {
    }

    public void setUserID(String s) {
    }

    public void startUploadNearbyInfoAuto(UploadInfoCallback uploadInfoCallback0, int v) {
    }

    public void stopUploadNearbyInfoAuto() {
    }

    public void uploadNearbyInfoAsyn(UploadInfo uploadInfo0) {
    }

    class com.amap.api.services.nearby.NearbySearch.1 {
        static final int[] a;

        static {
        }
    }

}

