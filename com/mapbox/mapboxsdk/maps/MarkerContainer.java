package com.mapbox.mapboxsdk.maps;

import android.graphics.RectF;
import androidx.collection.LongSparseArray;
import com.mapbox.mapboxsdk.annotations.Annotation;
import com.mapbox.mapboxsdk.annotations.BaseMarkerOptions;
import com.mapbox.mapboxsdk.annotations.Marker;
import java.util.ArrayList;
import java.util.List;

class MarkerContainer implements Markers {
    private final LongSparseArray gZT;
    private final IconManager igk;
    private final NativeMap iil;

    MarkerContainer(NativeMap nativeMap0, LongSparseArray longSparseArray0, IconManager iconManager0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.Markers
    public List Wwwwwwwwwwwwwwww(RectF rectF0) {
        RectF rectF1 = this.iil.Wwwwwwwwwwwww(rectF0);
        long[] arr_v = this.iil.Wwwwwwwwwwwwwww(rectF1);
        ArrayList arrayList0 = new ArrayList(arr_v.length);
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            arrayList0.add(Long.valueOf(arr_v[v1]));
        }
        ArrayList arrayList1 = new ArrayList(arr_v.length);
        List list0 = this.cvj();
        int v2 = list0.size();
        for(int v = 0; v < v2; ++v) {
            Annotation annotation0 = (Annotation)list0.get(v);
            if(((annotation0 instanceof Marker)) && (arrayList0.contains(Long.valueOf(annotation0.getId())))) {
                arrayList1.add(((Marker)annotation0));
            }
        }
        return new ArrayList(arrayList1);
    }

    @Override  // com.mapbox.mapboxsdk.maps.Markers
    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, MapboxMap mapboxMap0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.Markers
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Marker marker0, MapboxMap mapboxMap0) {
    }

    private Marker Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseMarkerOptions baseMarkerOptions0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Marker marker0, MapboxMap mapboxMap0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.Markers
    public Marker Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseMarkerOptions baseMarkerOptions0, MapboxMap mapboxMap0) {
        Marker marker0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(baseMarkerOptions0);
        long v = this.iil == null ? 0L : this.iil.Wwwwwwwwwwwwwwwwwww(marker0);
        marker0.setMapboxMap(mapboxMap0);
        marker0.setId(v);
        this.gZT.put(v, marker0);
        return marker0;
    }

    @Override  // com.mapbox.mapboxsdk.maps.Markers
    public List ctn() {
    }

    private List cvj() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.Markers
    public void reload() {
    }
}

