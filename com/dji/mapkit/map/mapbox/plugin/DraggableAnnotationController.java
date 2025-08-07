package com.dji.mapkit.map.mapbox.plugin;

import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import com.mapbox.android.gestures.AndroidGesturesManager;
import com.mapbox.android.gestures.MoveDistancesObject;
import com.mapbox.android.gestures.MoveGestureDetector.OnMoveGestureListener;
import com.mapbox.android.gestures.MoveGestureDetector;
import com.mapbox.geojson.Geometry;
import com.mapbox.mapboxsdk.maps.MapView;
import com.mapbox.mapboxsdk.maps.MapboxMap;

final class DraggableAnnotationController {
    class AnnotationMoveGestureListener implements OnMoveGestureListener {
        final DraggableAnnotationController haH;

        private AnnotationMoveGestureListener() {
        }

        AnnotationMoveGestureListener(DraggableAnnotationController draggableAnnotationController0, com.dji.mapkit.map.mapbox.plugin.DraggableAnnotationController.1 draggableAnnotationController$10) {
        }

        @Override  // com.mapbox.android.gestures.MoveGestureDetector$OnMoveGestureListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0, float f, float f1) {
        }

        @Override  // com.mapbox.android.gestures.MoveGestureDetector$OnMoveGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0) {
        }

        @Override  // com.mapbox.android.gestures.MoveGestureDetector$OnMoveGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0, float f, float f1) {
        }
    }

    private final MapboxMap gZy;
    private final int haC;
    private final int haD;
    private final int haE;
    private final int haF;
    private Annotation haG;
    private AnnotationManager hac;

    DraggableAnnotationController(MapView mapView0, MapboxMap mapboxMap0) {
    }

    public DraggableAnnotationController(MapView mapView0, MapboxMap mapboxMap0, AndroidGesturesManager androidGesturesManager0, int v, int v1, int v2, int v3) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Annotation annotation0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Annotation annotation0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0) {
        if(this.haG != null && (moveGestureDetector0.coE() > 1 || !this.haG.isDraggable())) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.haG);
            return true;
        }
        if(this.haG != null) {
            MoveDistancesObject moveDistancesObject0 = moveGestureDetector0.Ax(0);
            PointF pointF0 = new PointF(moveDistancesObject0.Rq() - ((float)this.haC), moveDistancesObject0.Rr() - ((float)this.haD));
            if(pointF0.x < 0.0f || pointF0.y < 0.0f || pointF0.x > ((float)this.haE) || pointF0.y > ((float)this.haF)) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.haG);
                return true;
            }
            Geometry geometry0 = this.haG.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gZy.bUS(), moveDistancesObject0, ((float)this.haC), ((float)this.haD));
            if(geometry0 != null) {
                this.haG.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(geometry0);
                this.hac.bVH();
                return true;
            }
        }
        return false;
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AndroidGesturesManager androidGesturesManager0, View view0, MotionEvent motionEvent0) {
        androidGesturesManager0.onTouchEvent(motionEvent0);
        return this.haG != null;
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AnnotationManager annotationManager0) {
        this.hac = annotationManager0;
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0) {
    }

    void bWc() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.haG);
    }

    void bWd() {
    }

    public static boolean lambda$oLaRzdhORSMkIFTRPNODmS_dPxY(DraggableAnnotationController draggableAnnotationController0, AndroidGesturesManager androidGesturesManager0, View view0, MotionEvent motionEvent0) {
    }

    class com.dji.mapkit.map.mapbox.plugin.DraggableAnnotationController.1 {
    }

}

