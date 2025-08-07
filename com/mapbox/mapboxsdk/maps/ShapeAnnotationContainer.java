package com.mapbox.mapboxsdk.maps;

import android.graphics.RectF;
import androidx.collection.LongSparseArray;
import com.mapbox.mapboxsdk.annotations.Annotation;
import java.util.ArrayList;
import java.util.List;

class ShapeAnnotationContainer implements ShapeAnnotations {
    private final LongSparseArray gZT;
    private final NativeMap iil;

    ShapeAnnotationContainer(NativeMap nativeMap0, LongSparseArray longSparseArray0) {
    }

    @Override  // com.mapbox.mapboxsdk.maps.ShapeAnnotations
    public List Wwwwwwwwwwwwwwww(RectF rectF0) {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long[] arr_v) {
        List list0 = new ArrayList();
        for(int v = 0; v < arr_v.length; ++v) {
            Annotation annotation0 = (Annotation)this.gZT.get(arr_v[v]);
            if(annotation0 != null) {
                list0.add(annotation0);
            }
        }
        return list0;
    }
}

