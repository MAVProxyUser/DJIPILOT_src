package com.amap.api.services.share;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.LatLonSharePoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.interfaces.IShareSearch;

public class ShareSearch {
    public interface OnShareSearchListener {
        void onBusRouteShareUrlSearched(String arg1, int arg2);

        void onDrivingRouteShareUrlSearched(String arg1, int arg2);

        void onLocationShareUrlSearched(String arg1, int arg2);

        void onNaviShareUrlSearched(String arg1, int arg2);

        void onPoiShareUrlSearched(String arg1, int arg2);

        void onWalkRouteShareUrlSearched(String arg1, int arg2);
    }

    public static class ShareBusRouteQuery {
        private ShareFromAndTo a;
        private int b;

        public ShareBusRouteQuery(ShareFromAndTo shareSearch$ShareFromAndTo0, int v) {
        }

        public int getBusMode() {
        }

        public ShareFromAndTo getShareFromAndTo() {
        }
    }

    public static class ShareDrivingRouteQuery {
        private ShareFromAndTo a;
        private int b;

        public ShareDrivingRouteQuery(ShareFromAndTo shareSearch$ShareFromAndTo0, int v) {
        }

        public int getDrivingMode() {
        }

        public ShareFromAndTo getShareFromAndTo() {
        }
    }

    public static class ShareFromAndTo {
        private LatLonPoint a;
        private LatLonPoint b;
        private String c;
        private String d;

        public ShareFromAndTo(LatLonPoint latLonPoint0, LatLonPoint latLonPoint1) {
            this.c = "起点";
            this.d = "终点";
            this.a = latLonPoint0;
            this.b = latLonPoint1;
        }

        public LatLonPoint getFrom() {
            return this.a;
        }

        public String getFromName() {
        }

        public LatLonPoint getTo() {
        }

        public String getToName() {
        }

        public void setFromName(String s) {
        }

        public void setToName(String s) {
            this.d = s;
        }
    }

    public static class ShareNaviQuery {
        private ShareFromAndTo a;
        private int b;

        public ShareNaviQuery(ShareFromAndTo shareSearch$ShareFromAndTo0, int v) {
        }

        public ShareFromAndTo getFromAndTo() {
        }

        public int getNaviMode() {
        }
    }

    public static class ShareWalkRouteQuery {
        private ShareFromAndTo a;
        private int b;

        public ShareWalkRouteQuery(ShareFromAndTo shareSearch$ShareFromAndTo0, int v) {
        }

        public ShareFromAndTo getShareFromAndTo() {
        }

        public int getWalkMode() {
        }
    }

    public static final int BusComfortable;
    public static final int BusDefault;
    public static final int BusLeaseChange;
    public static final int BusLeaseWalk;
    public static final int BusNoSubway;
    public static final int BusSaveMoney;
    public static final int DrivingAvoidCongestion;
    public static final int DrivingDefault;
    public static final int DrivingNoHighWay;
    public static final int DrivingNoHighWayAvoidCongestion;
    public static final int DrivingNoHighWaySaveMoney;
    public static final int DrivingNoHighWaySaveMoneyAvoidCongestion;
    public static final int DrivingSaveMoney;
    public static final int DrivingSaveMoneyAvoidCongestion;
    public static final int DrivingShortDistance;
    public static final int NaviAvoidCongestion;
    public static final int NaviDefault;
    public static final int NaviNoHighWay;
    public static final int NaviNoHighWayAvoidCongestion;
    public static final int NaviNoHighWaySaveMoney;
    public static final int NaviNoHighWaySaveMoneyAvoidCongestion;
    public static final int NaviSaveMoney;
    public static final int NaviSaveMoneyAvoidCongestion;
    public static final int NaviShortDistance;
    private IShareSearch a;

    public ShareSearch(Context context0) {
    }

    public String searchBusRouteShareUrl(ShareBusRouteQuery shareSearch$ShareBusRouteQuery0) throws AMapException {
    }

    public void searchBusRouteShareUrlAsyn(ShareBusRouteQuery shareSearch$ShareBusRouteQuery0) {
    }

    public String searchDrivingRouteShareUrl(ShareDrivingRouteQuery shareSearch$ShareDrivingRouteQuery0) throws AMapException {
    }

    public void searchDrivingRouteShareUrlAsyn(ShareDrivingRouteQuery shareSearch$ShareDrivingRouteQuery0) {
        IShareSearch iShareSearch0 = this.a;
        if(iShareSearch0 != null) {
            iShareSearch0.searchDrivingRouteShareUrlAsyn(shareSearch$ShareDrivingRouteQuery0);
        }
    }

    public String searchLocationShareUrl(LatLonSharePoint latLonSharePoint0) throws AMapException {
    }

    public void searchLocationShareUrlAsyn(LatLonSharePoint latLonSharePoint0) {
    }

    public String searchNaviShareUrl(ShareNaviQuery shareSearch$ShareNaviQuery0) throws AMapException {
    }

    public void searchNaviShareUrlAsyn(ShareNaviQuery shareSearch$ShareNaviQuery0) {
        IShareSearch iShareSearch0 = this.a;
        if(iShareSearch0 != null) {
            iShareSearch0.searchNaviShareUrlAsyn(shareSearch$ShareNaviQuery0);
        }
    }

    public String searchPoiShareUrl(PoiItem poiItem0) throws AMapException {
    }

    public void searchPoiShareUrlAsyn(PoiItem poiItem0) {
    }

    public String searchWalkRouteShareUrl(ShareWalkRouteQuery shareSearch$ShareWalkRouteQuery0) throws AMapException {
    }

    public void searchWalkRouteShareUrlAsyn(ShareWalkRouteQuery shareSearch$ShareWalkRouteQuery0) {
    }

    public void setOnShareSearchListener(OnShareSearchListener shareSearch$OnShareSearchListener0) {
    }
}

