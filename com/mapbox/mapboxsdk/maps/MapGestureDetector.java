package com.mapbox.mapboxsdk.maps;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PointF;
import android.os.Handler;
import android.view.MotionEvent;
import com.mapbox.android.gestures.AndroidGesturesManager;
import com.mapbox.android.gestures.MoveGestureDetector.SimpleOnMoveGestureListener;
import com.mapbox.android.gestures.MoveGestureDetector;
import com.mapbox.android.gestures.MultiFingerTapGestureDetector.OnMultiFingerTapGestureListener;
import com.mapbox.android.gestures.MultiFingerTapGestureDetector;
import com.mapbox.android.gestures.RotateGestureDetector.SimpleOnRotateGestureListener;
import com.mapbox.android.gestures.RotateGestureDetector;
import com.mapbox.android.gestures.ShoveGestureDetector.SimpleOnShoveGestureListener;
import com.mapbox.android.gestures.ShoveGestureDetector;
import com.mapbox.android.gestures.StandardGestureDetector.SimpleStandardOnGestureListener;
import com.mapbox.android.gestures.StandardScaleGestureDetector.SimpleStandardOnScaleGestureListener;
import com.mapbox.android.gestures.StandardScaleGestureDetector;
import com.mapbox.mapboxsdk.utils.MathUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

final class MapGestureDetector {
    final class MoveGestureListener extends SimpleOnMoveGestureListener {
        final MapGestureDetector ihO;

        private MoveGestureListener(MapGestureDetector mapGestureDetector0) {
        }

        MoveGestureListener(MapGestureDetector mapGestureDetector0, com.mapbox.mapboxsdk.maps.MapGestureDetector.1 mapGestureDetector$10) {
        }

        @Override  // com.mapbox.android.gestures.MoveGestureDetector$SimpleOnMoveGestureListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0, float f, float f1) {
            MapGestureDetector.Wwwwwwwwwwwwwwwwwwwwwwwwww(this.ihO);
            this.ihO.Wwwwwwwwwwwwwwwwwwwwwwww(moveGestureDetector0);
        }

        @Override  // com.mapbox.android.gestures.MoveGestureDetector$SimpleOnMoveGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0) {
            if(!MapGestureDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ihO).isScrollGesturesEnabled()) {
                return false;
            }
            MapGestureDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.ihO);
            this.ihO.Wwwwwwwwwwwwwwwwwwwwwwwwww(moveGestureDetector0);
            return true;
        }

        @Override  // com.mapbox.android.gestures.MoveGestureDetector$SimpleOnMoveGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0, float f, float f1) {
        }
    }

    final class RotateGestureListener extends SimpleOnRotateGestureListener {
        final MapGestureDetector ihO;
        private final float ihQ;
        private final float ihR;
        private final float ihS;
        private final double ihT;
        private final float ihU;

        RotateGestureListener(MapGestureDetector mapGestureDetector0, float f, double f1, float f2, float f3, float f4) {
        }

        private PointF Wwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector rotateGestureDetector0) {
            return MapGestureDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ihO) == null ? rotateGestureDetector0.coF() : MapGestureDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ihO);
        }

        private Animator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, long v, PointF pointF0) {

            class com.mapbox.mapboxsdk.maps.MapGestureDetector.RotateGestureListener.1 implements ValueAnimator.AnimatorUpdateListener {
                final PointF ihP;
                final RotateGestureListener ihV;

                com.mapbox.mapboxsdk.maps.MapGestureDetector.RotateGestureListener.1(RotateGestureListener mapGestureDetector$RotateGestureListener0, PointF pointF0) {
                }

                @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator0) {
                }
            }


            class com.mapbox.mapboxsdk.maps.MapGestureDetector.RotateGestureListener.2 extends AnimatorListenerAdapter {
                final RotateGestureListener ihV;

                com.mapbox.mapboxsdk.maps.MapGestureDetector.RotateGestureListener.2(RotateGestureListener mapGestureDetector$RotateGestureListener0) {
                }

                @Override  // android.animation.AnimatorListenerAdapter
                public void onAnimationCancel(Animator animator0) {
                }

                @Override  // android.animation.AnimatorListenerAdapter
                public void onAnimationEnd(Animator animator0) {
                }

                @Override  // android.animation.AnimatorListenerAdapter
                public void onAnimationStart(Animator animator0) {
                }
            }

        }

        @Override  // com.mapbox.android.gestures.RotateGestureDetector$SimpleOnRotateGestureListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector rotateGestureDetector0, float f, float f1, float f2) {
        }

        @Override  // com.mapbox.android.gestures.RotateGestureDetector$SimpleOnRotateGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector rotateGestureDetector0) {
            if(!MapGestureDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ihO).isRotateGesturesEnabled()) {
                return false;
            }
            float f = Math.abs(rotateGestureDetector0.coN());
            double f1 = (double)rotateGestureDetector0.Rs().getEventTime();
            double f2 = (double)rotateGestureDetector0.coc().getEventTime();
            if(f1 == f2) {
                return false;
            }
            double f3 = ((double)f) / (f1 - f2);
            float f4 = Math.abs(rotateGestureDetector0.coM());
            if(f3 >= 0.04 && (f3 <= 0.07 || f4 >= 5.0f) && (f3 <= 0.15 || f4 >= 7.0f) && (f3 <= 0.5 || f4 >= 15.0f)) {
                if(MapGestureDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ihO).cwm()) {
                    MapGestureDetector.Wwwwwwwwwwwwwwwwwwwwwwwww(this.ihO).cnU().aQ(this.ihQ);
                    MapGestureDetector.Wwwwwwwwwwwwwwwwwwwwwwwww(this.ihO).cnU().interrupt();
                }
                this.ihO.ctS();
                this.ihO.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rotateGestureDetector0);
                return true;
            }
            return false;
        }

        @Override  // com.mapbox.android.gestures.RotateGestureDetector$SimpleOnRotateGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector rotateGestureDetector0, float f, float f1) {
        }
    }

    final class ScaleGestureListener extends SimpleStandardOnScaleGestureListener {
        final MapGestureDetector ihO;
        private final float ihW;
        private final float ihX;
        private final float ihY;
        private final double ihZ;
        private boolean iia;
        private float iib;
        private double iic;
        private double iid;

        ScaleGestureListener(MapGestureDetector mapGestureDetector0, double f, float f1, float f2, float f3) {
        }

        private PointF Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(StandardScaleGestureDetector standardScaleGestureDetector0) {
        }

        @Override  // com.mapbox.android.gestures.StandardScaleGestureDetector$SimpleStandardOnScaleGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StandardScaleGestureDetector standardScaleGestureDetector0) {
        }

        private double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, boolean z) {
            double f1 = MathUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f * 2.5 * 0.0001, 0.0, 2.5);
            return z ? -f1 : f1;
        }

        @Override  // com.mapbox.android.gestures.StandardScaleGestureDetector$SimpleStandardOnScaleGestureListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StandardScaleGestureDetector standardScaleGestureDetector0, float f, float f1) {
        }

        @Override  // com.mapbox.android.gestures.StandardScaleGestureDetector$SimpleStandardOnScaleGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StandardScaleGestureDetector standardScaleGestureDetector0) {
            this.iia = standardScaleGestureDetector0.coE() == 1;
            if(!MapGestureDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ihO).isZoomGesturesEnabled()) {
                return false;
            }
            if(this.iia) {
                if(!MapGestureDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ihO).cwd()) {
                    return false;
                }
                MapGestureDetector.Wwwwwwwwwwwwwwwwwwwwwwwww(this.ihO).cnY().setEnabled(false);
                goto label_23;
            }
            if((standardScaleGestureDetector0.getPreviousSpan() > 0.0f)) {
                float f = standardScaleGestureDetector0.getCurrentSpan();
                float f1 = standardScaleGestureDetector0.getPreviousSpan();
                double f2 = (double)standardScaleGestureDetector0.Rs().getEventTime();
                double f3 = (double)standardScaleGestureDetector0.coc().getEventTime();
                if(f2 == f3) {
                    return false;
                }
                double f4 = ((double)Math.abs(f - f1)) / (f2 - f3);
                if((f4 < ((double)this.ihW))) {
                    return false;
                }
                if(!MapGestureDetector.Wwwwwwwwwwwwwwwwwwwwwwwww(this.ihO).cnV().isInProgress()) {
                    if(((((double)Math.abs(MapGestureDetector.Wwwwwwwwwwwwwwwwwwwwwwwww(this.ihO).cnV().coN())) > 0.4)) && ((f4 < ((double)this.ihX)))) {
                        return false;
                    }
                    if(MapGestureDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ihO).cwl()) {
                        MapGestureDetector.Wwwwwwwwwwwwwwwwwwwwwwwww(this.ihO).cnV().setEnabled(false);
                    }
                }
            label_23:
                this.iic = (double)Resources.getSystem().getDisplayMetrics().heightPixels;
                this.iid = MapGestureDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ihO).cvJ();
                MapGestureDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.ihO);
                this.ihO.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(standardScaleGestureDetector0);
                this.iib = Math.abs(standardScaleGestureDetector0.getCurrentSpan() - standardScaleGestureDetector0.getPreviousSpan());
                return true;
            }
            return false;
        }
    }

    final class ShoveGestureListener extends SimpleOnShoveGestureListener {
        final MapGestureDetector ihO;

        private ShoveGestureListener(MapGestureDetector mapGestureDetector0) {
        }

        ShoveGestureListener(MapGestureDetector mapGestureDetector0, com.mapbox.mapboxsdk.maps.MapGestureDetector.1 mapGestureDetector$10) {
        }

        @Override  // com.mapbox.android.gestures.ShoveGestureDetector$SimpleOnShoveGestureListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShoveGestureDetector shoveGestureDetector0, float f, float f1) {
        }

        @Override  // com.mapbox.android.gestures.ShoveGestureDetector$SimpleOnShoveGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShoveGestureDetector shoveGestureDetector0) {
        }

        @Override  // com.mapbox.android.gestures.ShoveGestureDetector$SimpleOnShoveGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShoveGestureDetector shoveGestureDetector0, float f, float f1) {
            MapGestureDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ihO).yW(1);
            MapGestureDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ihO).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Double.valueOf(MathUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapGestureDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ihO).cpU() - ((double)(f * 0.1f)), 0.0, 60.0)));
            this.ihO.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(shoveGestureDetector0);
            return true;
        }
    }

    final class StandardGestureListener extends SimpleStandardOnGestureListener {
        final MapGestureDetector ihO;
        private final float iie;

        StandardGestureListener(float f) {
            this.iie = f;
        }

        @Override  // com.mapbox.android.gestures.StandardGestureDetector$SimpleStandardOnGestureListener
        public boolean onDoubleTapEvent(MotionEvent motionEvent0) {
        }

        @Override  // com.mapbox.android.gestures.StandardGestureDetector$SimpleStandardOnGestureListener
        public boolean onDown(MotionEvent motionEvent0) {
            return true;
        }

        @Override  // com.mapbox.android.gestures.StandardGestureDetector$SimpleStandardOnGestureListener
        public boolean onFling(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
        }

        @Override  // com.mapbox.android.gestures.StandardGestureDetector$SimpleStandardOnGestureListener
        public void onLongPress(MotionEvent motionEvent0) {
        }

        @Override  // com.mapbox.android.gestures.StandardGestureDetector$SimpleStandardOnGestureListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent0) {
        }

        @Override  // com.mapbox.android.gestures.StandardGestureDetector$SimpleStandardOnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent0) {
        }
    }

    final class TapGestureListener implements OnMultiFingerTapGestureListener {
        final MapGestureDetector ihO;

        private TapGestureListener() {
        }

        TapGestureListener(MapGestureDetector mapGestureDetector0, com.mapbox.mapboxsdk.maps.MapGestureDetector.1 mapGestureDetector$10) {
        }

        @Override  // com.mapbox.android.gestures.MultiFingerTapGestureDetector$OnMultiFingerTapGestureListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiFingerTapGestureDetector multiFingerTapGestureDetector0, int v) {
        }
    }

    private final Projection gYL;
    private AndroidGesturesManager hWy;
    private final Transform ibD;
    private final CopyOnWriteArrayList ihA;
    private final CopyOnWriteArrayList ihB;
    private final CopyOnWriteArrayList ihC;
    private final CopyOnWriteArrayList ihD;
    private final CopyOnWriteArrayList ihE;
    private final CopyOnWriteArrayList ihF;
    private PointF ihG;
    private PointF ihH;
    private Animator ihI;
    private Animator ihJ;
    private final List ihK;
    private Handler ihL;
    private boolean ihM;
    private final Runnable ihN;
    private final UiSettings ihw;
    private final AnnotationManager ihx;
    private final CameraChangeDispatcher ihy;
    private final CopyOnWriteArrayList ihz;

    MapGestureDetector(Context context0, Transform transform0, Projection projection0, UiSettings uiSettings0, AnnotationManager annotationManager0, CameraChangeDispatcher cameraChangeDispatcher0) {
        this.ihz = new CopyOnWriteArrayList();
        this.ihA = new CopyOnWriteArrayList();
        this.ihB = new CopyOnWriteArrayList();
        this.ihC = new CopyOnWriteArrayList();
        this.ihD = new CopyOnWriteArrayList();
        this.ihE = new CopyOnWriteArrayList();
        this.ihF = new CopyOnWriteArrayList();
        this.ihH = new PointF();
        this.ihK = new ArrayList();
        this.ihL = new Handler();
        this.ihN = new Runnable() {
            final MapGestureDetector ihO;

            {
                MapGestureDetector.this = mapGestureDetector0;
                super();
            }

            @Override
            public void run() {
            }
        };
        this.ihx = annotationManager0;
        this.ibD = transform0;
        this.gYL = projection0;
        this.ihw = uiSettings0;
        this.ihy = cameraChangeDispatcher0;
        if(context0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new AndroidGesturesManager(context0), true);
            this.Wwwwwwwwwwwwwwwwwwwwww(context0, true);
        }
    }

    void Wwwwwwwwwwwwww(PointF pointF0) {
    }

    void Wwwwwwwwwwwwwww(PointF pointF0) {
    }

    void Wwwwwwwwwwwwwwww(PointF pointF0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(Context context0, boolean z) {
    }

    static Animator Wwwwwwwwwwwwwwwwwwwwwww(MapGestureDetector mapGestureDetector0) {
        return mapGestureDetector0.ihJ;
    }

    static Animator Wwwwwwwwwwwwwwwwwwwwwwww(MapGestureDetector mapGestureDetector0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0) {
    }

    static AndroidGesturesManager Wwwwwwwwwwwwwwwwwwwwwwwww(MapGestureDetector mapGestureDetector0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwww(MapGestureDetector mapGestureDetector0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwww(MoveGestureDetector moveGestureDetector0) {
    }

    static CameraChangeDispatcher Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MapGestureDetector mapGestureDetector0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator animator0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector rotateGestureDetector0) {
        for(Object object0: this.ihD) {
            ((OnRotateListener)object0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rotateGestureDetector0);
        }
    }

    static PointF Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapGestureDetector mapGestureDetector0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Animator animator0) {
        if(animator0 != null && (animator0.isStarted())) {
            animator0.cancel();
        }
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector rotateGestureDetector0) {
        for(Object object0: this.ihD) {
            ((OnRotateListener)object0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rotateGestureDetector0);
        }
    }

    static PointF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapGestureDetector mapGestureDetector0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RotateGestureDetector rotateGestureDetector0) {
        for(Object object0: this.ihD) {
            ((OnRotateListener)object0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rotateGestureDetector0);
        }
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StandardScaleGestureDetector standardScaleGestureDetector0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapGestureDetector mapGestureDetector0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShoveGestureDetector shoveGestureDetector0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StandardScaleGestureDetector standardScaleGestureDetector0) {
    }

    static Animator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapGestureDetector mapGestureDetector0, Animator animator0) {
        mapGestureDetector0.ihJ = animator0;
        return animator0;
    }

    static UiSettings Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapGestureDetector mapGestureDetector0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShoveGestureDetector shoveGestureDetector0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StandardScaleGestureDetector standardScaleGestureDetector0) {
    }

    static AnnotationManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapGestureDetector mapGestureDetector0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapGestureDetector mapGestureDetector0, Animator animator0) {
        mapGestureDetector0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(animator0);
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointF pointF0, boolean z) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShoveGestureDetector shoveGestureDetector0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnFlingListener mapboxMap$OnFlingListener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapClickListener mapboxMap$OnMapClickListener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapLongClickListener mapboxMap$OnMapLongClickListener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMoveListener mapboxMap$OnMoveListener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnRotateListener mapboxMap$OnRotateListener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnScaleListener mapboxMap$OnScaleListener0) {
        this.ihE.remove(mapboxMap$OnScaleListener0);
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnShoveListener mapboxMap$OnShoveListener0) {
    }

    private Animator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, PointF pointF0, long v) {

        class com.mapbox.mapboxsdk.maps.MapGestureDetector.2 implements ValueAnimator.AnimatorUpdateListener {
            final MapGestureDetector ihO;
            final PointF ihP;

            com.mapbox.mapboxsdk.maps.MapGestureDetector.2(PointF pointF0) {
                MapGestureDetector.this = mapGestureDetector0;
                this.ihP = pointF0;
                super();
            }

            @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator0) {
            }
        }


        class com.mapbox.mapboxsdk.maps.MapGestureDetector.3 extends AnimatorListenerAdapter {
            final MapGestureDetector ihO;

            com.mapbox.mapboxsdk.maps.MapGestureDetector.3(MapGestureDetector mapGestureDetector0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationCancel(Animator animator0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationEnd(Animator animator0) {
            }

            @Override  // android.animation.AnimatorListenerAdapter
            public void onAnimationStart(Animator animator0) {
            }
        }

    }

    static Animator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapGestureDetector mapGestureDetector0, double f, double f1, PointF pointF0, long v) {
    }

    static Animator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapGestureDetector mapGestureDetector0, Animator animator0) {
    }

    static PointF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapGestureDetector mapGestureDetector0, PointF pointF0) {
        mapGestureDetector0.ihH = pointF0;
        return pointF0;
    }

    static Transform Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapGestureDetector mapGestureDetector0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AndroidGesturesManager androidGesturesManager0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, PointF pointF0, boolean z1) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ihI);
        this.ihI = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ibD.cvJ(), (z ? 1.0 : -1.0), pointF0, 300L);
        if(z1) {
            this.ihI.start();
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ihI);
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AndroidGesturesManager androidGesturesManager0, boolean z, boolean z1) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointF pointF0, boolean z) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnFlingListener mapboxMap$OnFlingListener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapClickListener mapboxMap$OnMapClickListener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapLongClickListener mapboxMap$OnMapLongClickListener0) {
        this.ihA.add(mapboxMap$OnMapLongClickListener0);
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMoveListener mapboxMap$OnMoveListener0) {
        this.ihC.add(mapboxMap$OnMoveListener0);
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnRotateListener mapboxMap$OnRotateListener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnScaleListener mapboxMap$OnScaleListener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnShoveListener mapboxMap$OnShoveListener0) {
    }

    void ctO() {
    }

    private void ctP() {
    }

    private void ctQ() {
    }

    private void ctR() {
    }

    private void ctS() {
    }

    private boolean ctT() {
    }

    void ctU() {
    }

    AndroidGesturesManager ctV() {
    }

    boolean onGenericMotionEvent(MotionEvent motionEvent0) {
    }

    boolean onTouchEvent(MotionEvent motionEvent0) {
    }
}

