package com.mapbox.mapboxsdk.maps;

import androidx.collection.LongSparseArray;
import com.mapbox.mapboxsdk.annotations.Annotation;
import com.mapbox.mapboxsdk.annotations.Polygon;
import com.mapbox.mapboxsdk.annotations.PolygonOptions;
import java.util.ArrayList;
import java.util.List;

class PolygonContainer implements Polygons {
    private final LongSparseArray gZT;
    private final NativeMap igi;

    PolygonContainer(NativeMap nativeMap0, LongSparseArray longSparseArray0) {
        this.igi = nativeMap0;
        this.gZT = longSparseArray0;
    }

    @Override  // com.mapbox.mapboxsdk.maps.Polygons
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon polygon0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.Polygons
    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, MapboxMap mapboxMap0) {
        int v = list0.size();
        List list1 = new ArrayList(v);
        if(this.igi != null && v > 0) {
            for(Object object0: list0) {
                Polygon polygon0 = ((PolygonOptions)object0).cpv();
                if(polygon0.getPoints().isEmpty()) {
                    continue;
                }
                list1.add(polygon0);
            }
            long[] arr_v = this.igi.dU(list1);
            for(int v1 = 0; v1 < arr_v.length; ++v1) {
                Polygon polygon1 = (Polygon)list1.get(v1);
                polygon1.setMapboxMap(mapboxMap0);
                polygon1.setId(arr_v[v1]);
                this.gZT.put(arr_v[v1], polygon1);
            }
        }
        return list1;
    }

    @Override  // com.mapbox.mapboxsdk.maps.Polygons
    public Polygon Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PolygonOptions polygonOptions0, MapboxMap mapboxMap0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.Polygons
    public List ctn() {
        List list0 = new ArrayList();
        for(int v = 0; v < this.gZT.size(); ++v) {
            long v1 = this.gZT.keyAt(v);
            Annotation annotation0 = (Annotation)this.gZT.get(v1);
            if((annotation0 instanceof Polygon)) {
                list0.add(((Polygon)annotation0));
            }
        }
        return list0;
    }
}

