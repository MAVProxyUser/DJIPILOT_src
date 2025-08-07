package com.dji.mapkit.core.places;

import android.content.Context;
import com.dji.mapkit.core.MapkitOptions;
import com.dji.mapkit.core.models.DJILatLng;
import java.util.List;

public class DJIPlacesClient {
    public interface OnPoiSearchListener {
        void bSW();

        void dt(List arg1);
    }

    public interface OnRegeocodeSearchListener {
        void onSearched(DJIRegeocodeResult arg1);
    }

    private static final int gTu;
    private static final int gWq;
    private IInternalPlacesClient gWr;

    public DJIPlacesClient(Context context0, MapkitOptions mapkitOptions0) {
    }

    public void Kkkkkkkkkkk(DJILatLng dJILatLng0) {
        this.gWr.Kkkkkkkkkkk(dJILatLng0);
    }

    public void Kkkkkkkkkkkk(DJILatLng dJILatLng0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnPoiSearchListener dJIPlacesClient$OnPoiSearchListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnRegeocodeSearchListener dJIPlacesClient$OnRegeocodeSearchListener0) {
        this.gWr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIPlacesClient$OnRegeocodeSearchListener0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPoiSearchQuery dJIPoiSearchQuery0) {
    }
}

