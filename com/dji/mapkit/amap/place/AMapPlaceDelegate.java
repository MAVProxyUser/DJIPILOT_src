package com.dji.mapkit.amap.place;

import android.content.Context;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.geocoder.GeocodeResult;
import com.amap.api.services.geocoder.GeocodeSearch.OnGeocodeSearchListener;
import com.amap.api.services.geocoder.RegeocodeResult;
import com.amap.api.services.poisearch.PoiResult;
import com.amap.api.services.poisearch.PoiSearch.OnPoiSearchListener;
import com.amap.api.services.poisearch.PoiSearch.Query;
import com.amap.api.services.poisearch.PoiSearch.SearchBound;
import com.amap.api.services.poisearch.PoiSearch;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.places.DJIPlacesClient.OnRegeocodeSearchListener;
import com.dji.mapkit.core.places.DJIPoiSearchQuery;
import com.dji.mapkit.core.places.IInternalPlacesClient;
import com.dji.mapkit.core.utils.DJIGpsUtils;

public class AMapPlaceDelegate implements OnPoiSearchListener, IInternalPlacesClient {
    private Context context;
    private static final int gTu;
    private PoiSearch gTv;
    private Query gTw;
    private com.dji.mapkit.core.places.DJIPlacesClient.OnPoiSearchListener gTx;
    private OnRegeocodeSearchListener gTy;

    public AMapPlaceDelegate(Context context0) {
    }

    @Override  // com.dji.mapkit.core.places.IInternalPlacesClient
    public void Kkkkkkkkkkk(DJILatLng dJILatLng0) {

        class com.dji.mapkit.amap.place.AMapPlaceDelegate.1 implements OnGeocodeSearchListener {
            final AMapPlaceDelegate gTz;

            com.dji.mapkit.amap.place.AMapPlaceDelegate.1(AMapPlaceDelegate aMapPlaceDelegate0) {
            }

            @Override  // com.amap.api.services.geocoder.GeocodeSearch$OnGeocodeSearchListener
            public void onGeocodeSearched(GeocodeResult geocodeResult0, int v) {
            }

            @Override  // com.amap.api.services.geocoder.GeocodeSearch$OnGeocodeSearchListener
            public void onRegeocodeSearched(RegeocodeResult regeocodeResult0, int v) {
            }
        }

    }

    @Override  // com.dji.mapkit.core.places.IInternalPlacesClient
    public void Kkkkkkkkkkkk(DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.mapkit.core.places.IInternalPlacesClient
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0, int v) {
        DJILatLng dJILatLng1 = DJIGpsUtils.Illlllllllllllllllllllllllll(dJILatLng0);
        this.gTv.setOnPoiSearchListener(this);
        this.gTv.setBound(new SearchBound(new LatLonPoint(dJILatLng1.getLatitude(), dJILatLng1.getLongitude()), v));
        this.gTv.searchPOIAsyn();
    }

    static OnRegeocodeSearchListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AMapPlaceDelegate aMapPlaceDelegate0) {
    }

    @Override  // com.dji.mapkit.core.places.IInternalPlacesClient
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(com.dji.mapkit.core.places.DJIPlacesClient.OnPoiSearchListener dJIPlacesClient$OnPoiSearchListener0) {
    }

    @Override  // com.dji.mapkit.core.places.IInternalPlacesClient
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnRegeocodeSearchListener dJIPlacesClient$OnRegeocodeSearchListener0) {
    }

    @Override  // com.dji.mapkit.core.places.IInternalPlacesClient
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPoiSearchQuery dJIPoiSearchQuery0) {
        this.gTw = new Query(dJIPoiSearchQuery0.bSY(), "");
        this.gTv.setQuery(this.gTw);
    }

    @Override  // com.amap.api.services.poisearch.PoiSearch$OnPoiSearchListener
    public void onPoiItemSearched(PoiItem poiItem0, int v) {
    }

    @Override  // com.amap.api.services.poisearch.PoiSearch$OnPoiSearchListener
    public void onPoiSearched(PoiResult poiResult0, int v) {
    }
}

