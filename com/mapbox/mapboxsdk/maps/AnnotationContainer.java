package com.mapbox.mapboxsdk.maps;

import androidx.collection.LongSparseArray;
import com.mapbox.mapboxsdk.annotations.Annotation;
import java.util.List;

class AnnotationContainer implements Annotations {
    private final LongSparseArray gZT;
    private final NativeMap igi;

    AnnotationContainer(NativeMap nativeMap0, LongSparseArray longSparseArray0) {
        this.igi = nativeMap0;
        this.gZT = longSparseArray0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v) {
        NativeMap nativeMap0 = this.igi;
        if(nativeMap0 != null) {
            nativeMap0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_v);
        }
    }

    @Override  // com.mapbox.mapboxsdk.maps.Annotations
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Annotation annotation0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.Annotations
    public void Zzzz(long v) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.Annotations
    public Annotation Zzzzz(long v) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.Annotations
    public List ctn() {
    }

    @Override  // com.mapbox.mapboxsdk.maps.Annotations
    public void dN(List list0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.Annotations
    public void removeAll() {
    }
}

