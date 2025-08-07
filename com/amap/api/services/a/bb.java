package com.amap.api.services.a;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonSharePoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.interfaces.IShareSearch;
import com.amap.api.services.share.ShareSearch.OnShareSearchListener;
import com.amap.api.services.share.ShareSearch.ShareBusRouteQuery;
import com.amap.api.services.share.ShareSearch.ShareDrivingRouteQuery;
import com.amap.api.services.share.ShareSearch.ShareNaviQuery;
import com.amap.api.services.share.ShareSearch.ShareWalkRouteQuery;

public class bb implements IShareSearch {
    private Context a;
    private static String b;
    private static String c;
    private static String d;
    private static String e;
    private static final String f;
    private OnShareSearchListener g;

    static {
    }

    public bb(Context context0) {
    }

    static OnShareSearchListener a(bb bb0) {
    }

    @Override  // com.amap.api.services.interfaces.IShareSearch
    public String searchBusRouteShareUrl(ShareBusRouteQuery shareSearch$ShareBusRouteQuery0) throws AMapException {
    }

    @Override  // com.amap.api.services.interfaces.IShareSearch
    public void searchBusRouteShareUrlAsyn(ShareBusRouteQuery shareSearch$ShareBusRouteQuery0) {
        try {
            aj.a().a(new Runnable(shareSearch$ShareBusRouteQuery0) {
                final ShareBusRouteQuery a;
                final bb b;

                {
                    bb.this = bb0;
                    this.a = shareSearch$ShareBusRouteQuery0;
                    super();
                }

                @Override
                public void run() {
                }
            });
        }
        catch(Throwable throwable0) {
            throwable0.printStackTrace();
        }
    }

    @Override  // com.amap.api.services.interfaces.IShareSearch
    public String searchDrivingRouteShareUrl(ShareDrivingRouteQuery shareSearch$ShareDrivingRouteQuery0) throws AMapException {
    }

    @Override  // com.amap.api.services.interfaces.IShareSearch
    public void searchDrivingRouteShareUrlAsyn(ShareDrivingRouteQuery shareSearch$ShareDrivingRouteQuery0) {

        class com.amap.api.services.a.bb.4 implements Runnable {
            final ShareDrivingRouteQuery a;
            final bb b;

            com.amap.api.services.a.bb.4(bb bb0, ShareDrivingRouteQuery shareSearch$ShareDrivingRouteQuery0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.amap.api.services.interfaces.IShareSearch
    public String searchLocationShareUrl(LatLonSharePoint latLonSharePoint0) throws AMapException {
        if(latLonSharePoint0 == null) {
            throw new AMapException("无效的参数 - IllegalArgumentException");
        }
        try {
            String s = bb.c;
            Object[] arr_object = {latLonSharePoint0.getLatitude(), latLonSharePoint0.getLongitude(), latLonSharePoint0.getSharePointName()};
            return (String)new ah(this.a, String.format(s, arr_object)).c();
        }
        catch(AMapException aMapException0) {
        }
        j.a(aMapException0, "ShareSearch", "searchLocationShareUrl");
        throw aMapException0;
    }

    @Override  // com.amap.api.services.interfaces.IShareSearch
    public void searchLocationShareUrlAsyn(LatLonSharePoint latLonSharePoint0) {

        class com.amap.api.services.a.bb.6 implements Runnable {
            final LatLonSharePoint a;
            final bb b;

            com.amap.api.services.a.bb.6(bb bb0, LatLonSharePoint latLonSharePoint0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.amap.api.services.interfaces.IShareSearch
    public String searchNaviShareUrl(ShareNaviQuery shareSearch$ShareNaviQuery0) throws AMapException {
    }

    @Override  // com.amap.api.services.interfaces.IShareSearch
    public void searchNaviShareUrlAsyn(ShareNaviQuery shareSearch$ShareNaviQuery0) {

        class com.amap.api.services.a.bb.5 implements Runnable {
            final ShareNaviQuery a;
            final bb b;

            com.amap.api.services.a.bb.5(ShareNaviQuery shareSearch$ShareNaviQuery0) {
                bb.this = bb0;
                this.a = shareSearch$ShareNaviQuery0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.amap.api.services.interfaces.IShareSearch
    public String searchPoiShareUrl(PoiItem poiItem0) throws AMapException {
    }

    @Override  // com.amap.api.services.interfaces.IShareSearch
    public void searchPoiShareUrlAsyn(PoiItem poiItem0) {

        class com.amap.api.services.a.bb.1 implements Runnable {
            final PoiItem a;
            final bb b;

            com.amap.api.services.a.bb.1(bb bb0, PoiItem poiItem0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.amap.api.services.interfaces.IShareSearch
    public String searchWalkRouteShareUrl(ShareWalkRouteQuery shareSearch$ShareWalkRouteQuery0) throws AMapException {
    }

    @Override  // com.amap.api.services.interfaces.IShareSearch
    public void searchWalkRouteShareUrlAsyn(ShareWalkRouteQuery shareSearch$ShareWalkRouteQuery0) {

        class com.amap.api.services.a.bb.3 implements Runnable {
            final ShareWalkRouteQuery a;
            final bb b;

            com.amap.api.services.a.bb.3(bb bb0, ShareWalkRouteQuery shareSearch$ShareWalkRouteQuery0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // com.amap.api.services.interfaces.IShareSearch
    public void setOnShareSearchListener(OnShareSearchListener shareSearch$OnShareSearchListener0) {
    }
}

