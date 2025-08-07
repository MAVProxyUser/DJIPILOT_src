package com.amap.api.services.a;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.amap.api.services.busline.BusLineResult;
import com.amap.api.services.busline.BusLineSearch.OnBusLineSearchListener;
import com.amap.api.services.busline.BusStationResult;
import com.amap.api.services.busline.BusStationSearch.OnBusStationSearchListener;
import com.amap.api.services.cloud.CloudItemDetail;
import com.amap.api.services.cloud.CloudResult;
import com.amap.api.services.cloud.CloudSearch.OnCloudSearchListener;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.geocoder.GeocodeResult;
import com.amap.api.services.geocoder.GeocodeSearch.OnGeocodeSearchListener;
import com.amap.api.services.geocoder.RegeocodeResult;
import com.amap.api.services.help.Inputtips.InputtipsListener;
import com.amap.api.services.nearby.NearbySearch.NearbyListener;
import com.amap.api.services.nearby.NearbySearchResult;
import com.amap.api.services.poisearch.PoiResult;
import com.amap.api.services.poisearch.PoiSearch.OnPoiSearchListener;
import com.amap.api.services.route.DistanceResult;
import com.amap.api.services.route.DistanceSearch.OnDistanceSearchListener;
import com.amap.api.services.routepoisearch.RoutePOISearch.OnRoutePOISearchListener;
import com.amap.api.services.routepoisearch.RoutePOISearchResult;
import com.amap.api.services.weather.LocalWeatherForecastResult;
import com.amap.api.services.weather.LocalWeatherLiveResult;
import com.amap.api.services.weather.WeatherSearch.OnWeatherSearchListener;
import java.util.List;

public class t extends Handler {
    public static class a {
        public BusLineResult a;
        public OnBusLineSearchListener b;

    }

    public static class b {
        public BusStationResult a;
        public OnBusStationSearchListener b;

    }

    public static class c {
        public CloudItemDetail a;
        public OnCloudSearchListener b;

    }

    public static class d {
        public CloudResult a;
        public OnCloudSearchListener b;

    }

    public static class e {
        public GeocodeResult a;
        public OnGeocodeSearchListener b;

    }

    public static class f {
        public List a;
        public NearbySearchResult b;

    }

    public static class g {
        public PoiItem a;
        public OnPoiSearchListener b;

    }

    public static class h {
        public PoiResult a;
        public OnPoiSearchListener b;

    }

    public static class i {
        public RegeocodeResult a;
        public OnGeocodeSearchListener b;

    }

    public static class j {
        public RoutePOISearchResult a;
        public OnRoutePOISearchListener b;

    }

    public static class k {
        public LocalWeatherForecastResult a;
        public OnWeatherSearchListener b;

    }

    public static class l {
        public LocalWeatherLiveResult a;
        public OnWeatherSearchListener b;

    }

    private static t a;

    t() {
    }

    t(Looper looper0) {
    }

    public static t a() {
    }

    private void a(Message message0) {
    }

    private void b(Message message0) {
        List list0 = (List)message0.obj;
        if(list0 != null && list0.size() != 0) {
            for(Object object0: list0) {
                ((NearbyListener)object0).onNearbyInfoUploaded(message0.what);
            }
        }
    }

    private void c(Message message0) {
    }

    private void d(Message message0) {
    }

    private void e(Message message0) {
    }

    private void f(Message message0) {
    }

    private void g(Message message0) {
        InputtipsListener inputtips$InputtipsListener0 = (InputtipsListener)message0.obj;
        if(inputtips$InputtipsListener0 == null) {
            return;
        }
        inputtips$InputtipsListener0.onGetInputtips((message0.what == 1000 ? message0.getData().getParcelableArrayList("result") : null), message0.what);
    }

    private void h(Message message0) {
    }

    @Override  // android.os.Handler
    public void handleMessage(Message message0) {
    }

    private void i(Message message0) {
    }

    private void j(Message message0) {
    }

    private void k(Message message0) {
    }

    private void l(Message message0) {
    }

    private void m(Message message0) {
    }

    private void n(Message message0) {
    }

    private void o(Message message0) {
    }

    private void p(Message message0) {
    }

    private void q(Message message0) {
    }

    private void r(Message message0) {
        OnDistanceSearchListener distanceSearch$OnDistanceSearchListener0 = (OnDistanceSearchListener)message0.obj;
        if(distanceSearch$OnDistanceSearchListener0 == null) {
            return;
        }
        if(message0.what == 400) {
            Bundle bundle0 = message0.getData();
            if(bundle0 != null) {
                int v = bundle0.getInt("errorCode");
                distanceSearch$OnDistanceSearchListener0.onDistanceSearched(((DistanceResult)message0.getData().getParcelable("result")), v);
            }
        }
    }
}

