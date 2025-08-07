package com.mapbox.mapboxsdk.maps;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.collection.LongSparseArray;
import com.mapbox.mapboxsdk.annotations.Annotation;
import com.mapbox.mapboxsdk.annotations.BaseMarkerOptions;
import com.mapbox.mapboxsdk.annotations.Marker;
import com.mapbox.mapboxsdk.annotations.Polygon;
import com.mapbox.mapboxsdk.annotations.PolygonOptions;
import com.mapbox.mapboxsdk.annotations.Polyline;
import com.mapbox.mapboxsdk.annotations.PolylineOptions;
import java.util.List;

class AnnotationManager {
    static class MarkerHit {
        private final List bcF;
        private final RectF igw;

        MarkerHit(RectF rectF0, List list0) {
            this.igw = rectF0;
            this.bcF = list0;
        }

        static RectF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MarkerHit annotationManager$MarkerHit0) {
        }

        static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MarkerHit annotationManager$MarkerHit0) {
        }

        float ctt() {
        }

        float ctu() {
        }
    }

    static class MarkerHitResolver {
        private Bitmap bitmap;
        private int bitmapHeight;
        private int bitmapWidth;
        private final Projection gYL;
        private RectF igA;
        private RectF igB;
        private long igC;
        private final int igx;
        private PointF igy;
        private Rect igz;
        private View view;

        MarkerHitResolver(MapboxMap mapboxMap0) {
        }

        private boolean Wwwwwwwwwwwwwwwww(RectF rectF0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MarkerHit annotationManager$MarkerHit0) {
            for(Object object0: MarkerHit.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(annotationManager$MarkerHit0)) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(annotationManager$MarkerHit0, ((Marker)object0));
            }
        }

        public long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MarkerHit annotationManager$MarkerHit0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MarkerHit annotationManager$MarkerHit0, Marker marker0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MarkerHit annotationManager$MarkerHit0, Marker marker0, RectF rectF0) {
        }
    }

    static class ShapeAnnotationHit {
        private final RectF igD;

        ShapeAnnotationHit(RectF rectF0) {
        }

        static RectF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShapeAnnotationHit annotationManager$ShapeAnnotationHit0) {
        }
    }

    static class ShapeAnnotationHitResolver {
        private ShapeAnnotations igs;

        ShapeAnnotationHitResolver(ShapeAnnotations shapeAnnotations0) {
        }

        public Annotation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShapeAnnotationHit annotationManager$ShapeAnnotationHit0) {
        }
    }

    private static final String TAG;
    private MapboxMap gZy;
    private final MapView hYk;
    private static final long igj;
    private final IconManager igk;
    private final InfoWindowManager igl;
    private final LongSparseArray igm;
    private final List ign;
    private OnMarkerClickListener igo;
    private OnPolygonClickListener igp;
    private OnPolylineClickListener igq;
    private Annotations igr;
    private ShapeAnnotations igs;
    private Markers igt;
    private Polygons igu;
    private Polylines igv;

    AnnotationManager(MapView mapView0, LongSparseArray longSparseArray0, IconManager iconManager0, Annotations annotations0, Markers markers0, Polygons polygons0, Polylines polylines0, ShapeAnnotations shapeAnnotations0) {
    }

    private boolean Ccccccccccc(long v) {
    }

    private MarkerHit Wwwwwwwwwwwwwwwwww(PointF pointF0) {
    }

    List Wwwwwwwwwwwwwwwwww(RectF rectF0) {
    }

    private ShapeAnnotationHit Wwwwwwwwwwwwwwwwwww(PointF pointF0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwww(PointF pointF0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Annotation annotation0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Annotation annotation0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Marker marker0) {
        if(!this.ign.contains(marker0)) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(marker0);
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(marker0);
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Annotation annotation0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Marker marker0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMap mapboxMap0) {
        int v = this.igm.size();
        for(int v1 = 0; v1 < v; ++v1) {
            Annotation annotation0 = (Annotation)this.igm.get(((long)v1));
            if((annotation0 instanceof Marker)) {
                ((Marker)annotation0).AF(this.igk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Marker)annotation0).cpr()));
            }
        }
        for(Object object0: this.ign) {
            Marker marker0 = (Marker)object0;
            if(!marker0.isInfoWindowShown()) {
                continue;
            }
            marker0.hideInfoWindow();
            marker0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mapboxMap0, this.hYk);
        }
    }

    AnnotationManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMap mapboxMap0) {
    }

    List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, MapboxMap mapboxMap0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Annotation annotation0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Marker marker0) {
    }

    List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, MapboxMap mapboxMap0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Marker marker0) {
    }

    Marker Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseMarkerOptions baseMarkerOptions0, MapboxMap mapboxMap0) {
    }

    Polygon Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PolygonOptions polygonOptions0, MapboxMap mapboxMap0) {
    }

    Polyline Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PolylineOptions polylineOptions0, MapboxMap mapboxMap0) {
        return this.igv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(polylineOptions0, mapboxMap0);
    }

    List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, MapboxMap mapboxMap0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Marker marker0, MapboxMap mapboxMap0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon polygon0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polyline polyline0) {
        if(!this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(polyline0)) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(polyline0);
            return;
        }
        this.igv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(polyline0);
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMarkerClickListener mapboxMap$OnMarkerClickListener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnPolygonClickListener mapboxMap$OnPolygonClickListener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnPolylineClickListener mapboxMap$OnPolylineClickListener0) {
        this.igq = mapboxMap$OnPolylineClickListener0;
    }

    void Zz(long v) {
        this.igr.Zzzz(v);
    }

    Annotation Zzz(long v) {
    }

    void cto() {
    }

    void ctp() {
    }

    void ctq() {
    }

    List ctr() {
        return this.ign;
    }

    InfoWindowManager cts() {
    }

    void dO(List list0) {
        for(Object object0: list0) {
            Annotation annotation0 = (Annotation)object0;
            if(!(annotation0 instanceof Marker)) {
                continue;
            }
            ((Marker)annotation0).hideInfoWindow();
            if(this.ign.contains(((Marker)annotation0))) {
                this.ign.remove(((Marker)annotation0));
            }
            this.igk.Wwwwwwwwwwwwwwwwwwwwwwwwwww(((Marker)annotation0).cpr());
        }
        this.igr.dN(list0);
    }

    List getAnnotations() {
    }

    List getPolygons() {
        return this.igu.ctn();
    }

    List getPolylines() {
    }

    List ua() {
        return this.igt.ctn();
    }

    void update() {
    }
}

