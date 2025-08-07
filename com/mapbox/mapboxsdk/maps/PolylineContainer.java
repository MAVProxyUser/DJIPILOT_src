package com.mapbox.mapboxsdk.maps;

import androidx.collection.LongSparseArray;
import com.mapbox.mapboxsdk.annotations.Polyline;
import com.mapbox.mapboxsdk.annotations.PolylineOptions;
import java.util.ArrayList;
import java.util.List;

class PolylineContainer implements Polylines {
    private final LongSparseArray gZT;
    private final NativeMap igi;

    PolylineContainer(NativeMap nativeMap0, LongSparseArray longSparseArray0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.Polylines
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polyline polyline0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.Polylines
    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, MapboxMap mapboxMap0) {
        int v = list0.size();
        List list1 = new ArrayList(v);
        if(this.igi != null && v > 0) {
            for(Object object0: list0) {
                Polyline polyline0 = ((PolylineOptions)object0).cpw();
                if(polyline0.getPoints().isEmpty()) {
                    continue;
                }
                list1.add(polyline0);
            }
            long[] arr_v = this.igi.dT(list1);
            for(int v1 = 0; v1 < arr_v.length; ++v1) {
                Polyline polyline1 = (Polyline)list1.get(v1);
                polyline1.setMapboxMap(mapboxMap0);
                polyline1.setId(arr_v[v1]);
                this.gZT.put(arr_v[v1], polyline1);
            }
        }
        return list1;
    }

    @Override  // com.mapbox.mapboxsdk.maps.Polylines
    public Polyline Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PolylineOptions polylineOptions0, MapboxMap mapboxMap0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.Polylines
    public List ctn() {
    }
}

