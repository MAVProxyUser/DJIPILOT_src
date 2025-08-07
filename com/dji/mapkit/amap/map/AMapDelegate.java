package com.dji.mapkit.amap.map;

import android.graphics.Bitmap;
import android.view.View;
import com.amap.api.maps.AMap.OnCameraChangeListener;
import com.amap.api.maps.AMap.OnInfoWindowClickListener;
import com.amap.api.maps.AMap.OnMapClickListener;
import com.amap.api.maps.AMap.OnMapLongClickListener;
import com.amap.api.maps.AMap.OnMapScreenShotListener;
import com.amap.api.maps.AMap.OnMarkerClickListener;
import com.amap.api.maps.AMap.OnMarkerDragListener;
import com.amap.api.maps.AMap;
import com.amap.api.maps.model.CameraPosition;
import com.amap.api.maps.model.CircleOptions;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.Marker;
import com.dji.mapkit.amap.annotations.ACircle;
import com.dji.mapkit.amap.utils.AMapUtils;
import com.dji.mapkit.core.callback.MapScreenShotListener;
import com.dji.mapkit.core.camera.DJICameraUpdate;
import com.dji.mapkit.core.maps.DJIBaseMap;
import com.dji.mapkit.core.maps.DJIMap.InfoWindowAdapter;
import com.dji.mapkit.core.maps.DJIMap.MapType;
import com.dji.mapkit.core.maps.DJIProjection;
import com.dji.mapkit.core.maps.DJIUiSettings;
import com.dji.mapkit.core.models.DJICameraPosition;
import com.dji.mapkit.core.models.annotations.DJICircle;
import com.dji.mapkit.core.models.annotations.DJICircleOptions;
import com.dji.mapkit.core.models.annotations.DJIGroupCircle;
import com.dji.mapkit.core.models.annotations.DJIGroupCircleOptions;
import com.dji.mapkit.core.models.annotations.DJIMarker;
import com.dji.mapkit.core.models.annotations.DJIMarkerOptions;
import com.dji.mapkit.core.models.annotations.DJIPolygon;
import com.dji.mapkit.core.models.annotations.DJIPolygonOptions;
import com.dji.mapkit.core.models.annotations.DJIPolyline;
import com.dji.mapkit.core.models.annotations.DJIPolylineOptions;
import java.util.Map;

public class AMapDelegate extends DJIBaseMap implements OnCameraChangeListener, OnInfoWindowClickListener, OnMapClickListener, OnMapLongClickListener, OnMarkerClickListener, OnMarkerDragListener {
    private static final String TAG;
    private AMap gRU;
    private Map gRV;

    static {
    }

    public AMapDelegate(AMap aMap0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPosition dJICameraPosition0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public DJICircle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICircleOptions dJICircleOptions0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapType dJIMap$MapType0) {
        int v = com.dji.mapkit.amap.map.AMapDelegate.3.gRZ[dJIMap$MapType0.ordinal()];
        if(v != 1) {
            switch(v) {
                case 2: {
                    this.gRU.setMapType(3);
                    return;
                }
                case 3: {
                    break;
                }
                default: {
                    this.gRU.setMapType(1);
                    return;
                }
            }
            this.gRU.setMapType(2);
            return;
        }
        this.gRU.setMapType(1);
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public DJICircle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICircleOptions dJICircleOptions0) {
        CircleOptions circleOptions0 = new CircleOptions();
        circleOptions0.center(AMapUtils.Kkkkkkkkkk(dJICircleOptions0.bRq())).radius(dJICircleOptions0.getRadius()).strokeWidth(dJICircleOptions0.getStrokeWidth()).strokeColor(dJICircleOptions0.getStrokeColor()).fillColor(dJICircleOptions0.getFillColor());
        return new ACircle(this.gRU.addCircle(circleOptions0));
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public DJIPolygon Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPolygonOptions dJIPolygonOptions0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public DJIPolyline Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPolylineOptions dJIPolylineOptions0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraUpdate dJICameraUpdate0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public DJIGroupCircle Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIGroupCircleOptions dJIGroupCircleOptions0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public DJIMarker Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarkerOptions dJIMarkerOptions0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Marker marker0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapScreenShotListener mapScreenShotListener0) {

        class com.dji.mapkit.amap.map.AMapDelegate.2 implements OnMapScreenShotListener {
            final AMapDelegate gRX;
            final MapScreenShotListener gRY;

            com.dji.mapkit.amap.map.AMapDelegate.2(AMapDelegate aMapDelegate0, MapScreenShotListener mapScreenShotListener0) {
            }

            @Override  // com.amap.api.maps.AMap$OnMapScreenShotListener
            public void onMapScreenShot(Bitmap bitmap0) {
            }

            @Override  // com.amap.api.maps.AMap$OnMapScreenShotListener
            public void onMapScreenShot(Bitmap bitmap0, int v) {
            }
        }

    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraUpdate dJICameraUpdate0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InfoWindowAdapter dJIMap$InfoWindowAdapter0) {

        class com.dji.mapkit.amap.map.AMapDelegate.1 implements com.amap.api.maps.AMap.InfoWindowAdapter {
            final InfoWindowAdapter gRW;
            final AMapDelegate gRX;

            com.dji.mapkit.amap.map.AMapDelegate.1(InfoWindowAdapter dJIMap$InfoWindowAdapter0) {
                AMapDelegate.this = aMapDelegate0;
                this.gRW = dJIMap$InfoWindowAdapter0;
                super();
            }

            @Override  // com.amap.api.maps.AMap$InfoWindowAdapter
            public View getInfoContents(Marker marker0) {
            }

            @Override  // com.amap.api.maps.AMap$InfoWindowAdapter
            public View getInfoWindow(Marker marker0) {
            }
        }

    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public Object bRt() {
        return this.gRU;
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public DJICameraPosition bRu() {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public DJIUiSettings bRv() {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public DJIProjection bRw() {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void clear() {
    }

    @Override  // com.amap.api.maps.AMap$OnCameraChangeListener
    public void onCameraChange(CameraPosition cameraPosition0) {
    }

    @Override  // com.amap.api.maps.AMap$OnCameraChangeListener
    public void onCameraChangeFinish(CameraPosition cameraPosition0) {
    }

    @Override  // com.amap.api.maps.AMap$OnInfoWindowClickListener
    public void onInfoWindowClick(Marker marker0) {
    }

    @Override  // com.amap.api.maps.AMap$OnMapClickListener
    public void onMapClick(LatLng latLng0) {
    }

    @Override  // com.amap.api.maps.AMap$OnMapLongClickListener
    public void onMapLongClick(LatLng latLng0) {
        this.Kkkkkkkkk(AMapUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(latLng0));
    }

    @Override  // com.amap.api.maps.AMap$OnMarkerClickListener
    public boolean onMarkerClick(Marker marker0) {
        if(this.gRV.containsKey(marker0)) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DJIMarker)this.gRV.get(marker0)));
        }
        return true;
    }

    @Override  // com.amap.api.maps.AMap$OnMarkerDragListener
    public void onMarkerDrag(Marker marker0) {
    }

    @Override  // com.amap.api.maps.AMap$OnMarkerDragListener
    public void onMarkerDragEnd(Marker marker0) {
    }

    @Override  // com.amap.api.maps.AMap$OnMarkerDragListener
    public void onMarkerDragStart(Marker marker0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void setMapType(int v) {
        switch(v) {
            case 1: {
                this.gRU.setMapType(1);
                return;
            }
            case 2: {
                this.gRU.setMapType(3);
                return;
            }
            case 4: {
                this.gRU.setMapType(2);
                return;
            }
            default: {
                this.gRU.setMapType(1);
                return;
            }
        }
    }

    class com.dji.mapkit.amap.map.AMapDelegate.3 {
        static final int[] gRZ;

        static {
        }
    }

}

