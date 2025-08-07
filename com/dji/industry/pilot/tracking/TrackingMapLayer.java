package com.dji.industry.pilot.tracking;

import android.graphics.Point;
import android.os.Bundle;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.dji.industry.pandora.Pandora;
import com.dji.industry.pilot.domain.model.Location3D;
import com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer;
import com.dji.industry.pilot.tracking.pinpoint.PinPointCommands.DeletePinPoint;
import com.dji.industry.pilot.tracking.pinpoint.PinPointCommands.UpdatePinPoint;
import com.dji.industry.pilot.tracking.pinpoint.PinPointService;
import com.dji.industry.pilot.tracking.pinpoint.view.PinPointEditorView.Model;
import com.dji.industry.pilot.tracking.pinpoint.view.PinPointEditorView.OnActionListener;
import com.dji.industry.pilot.tracking.pinpoint.view.PinPointEditorView;
import com.dji.industry.pilot.tracking.smarttrack.SmartTrackService;
import com.dji.industry.pilot.utils.Navigator;
import com.dji.mapkit.core.maps.DJIMap;
import com.dji.mapkit.core.models.DJIBitmapDescriptor;
import com.dji.mapkit.core.models.DJIBitmapDescriptorFactory;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.models.annotations.DJIMarker;
import com.dji.mapkit.core.models.annotations.DJIMarkerOptions;
import dji.common.flightcontroller.flightassistant.SmartTrackPositionInfo;
import dji.common.flightcontroller.flightassistant.SmartTrackState;
import dji.common.flightcontroller.flightassistant.SmartTrackTargetMode;
import dji.common.flightcontroller.flightassistant.SmartTrackTrackInfo;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;

public class TrackingMapLayer extends BaseMapViewLayer {
    class PinPointsMarker {
        private List bcF;
        final TrackingMapLayer goS;

        private PinPointsMarker() {
            this.bcF = new ArrayList();
        }

        PinPointsMarker(TrackingMapLayer trackingMapLayer0, com.dji.industry.pilot.tracking.TrackingMapLayer.1 trackingMapLayer$10) {
        }

        private DJIMarker Kkkkkkkkkkkkkkkkkkkkkkkkkk(DJILatLng dJILatLng0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
        }

        int Wwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
            return this.bcF.indexOf(dJIMarker0);
        }

        DJIMarker Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0) {
        }

        void bDz() {
            for(Object object0: this.bcF) {
                ((DJIMarker)object0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIBitmapDescriptorFactory.yl(0x7F0804C2));  // drawable:ic_pin_map
                ((DJIMarker)object0).setAnchor(0.5f, 0.5f);
            }
        }

        void clear() {
        }

        void ct(List list0) {
        }

        private void cu(List list0) {
        }

        private void vQ(int v) {
        }

        private void vR(int v) {
        }
    }

    class PointInfoMarker {
        private DJIMarker dGO;
        private View dGP;
        final TrackingMapLayer goS;

        private PointInfoMarker() {
        }

        PointInfoMarker(TrackingMapLayer trackingMapLayer0, com.dji.industry.pilot.tracking.TrackingMapLayer.1 trackingMapLayer$10) {
        }

        private DJIBitmapDescriptor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0, float f) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0, float f) {
            DJIMarker dJIMarker0 = this.dGO;
            if(dJIMarker0 == null) {
                DJIMarkerOptions dJIMarkerOptions0 = new DJIMarkerOptions();
                dJIMarkerOptions0.Kkkk(dJILatLng0).lK(false).Illllllllllllllllllll(0.0f, 0.5f).yq(14).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJILatLng0, f));
                this.dGO = TrackingMapLayer.Wwwwwwwwwwwwwwwwwwwww(TrackingMapLayer.this).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIMarkerOptions0);
                return;
            }
            dJIMarker0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJILatLng0, f));
            this.dGO.Kkkkkkkkkkkkkk(dJILatLng0);
            this.dGO.setAnchor(0.0f, 0.5f);
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0, float f) {
        }

        void ayg() {
        }

        void clear() {
        }

        boolean isShowing() {
        }
    }

    class RNGMarker {
        private DJIMarker dGO;
        final TrackingMapLayer goS;
        private PointInfoMarker goU;

        private RNGMarker(TrackingMapLayer trackingMapLayer0) {
        }

        RNGMarker(TrackingMapLayer trackingMapLayer0, com.dji.industry.pilot.tracking.TrackingMapLayer.1 trackingMapLayer$10) {
        }

        void Kkkkkkkkkkkkkkkkkkkkkkkkk(DJILatLng dJILatLng0) {
        }

        DJIMarker Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location3D location3D0) {
        }

        void bDA() {
        }

        void bDB() {
            this.goU.ayg();
        }

        void clear() {
        }
    }

    class TrackTargetMarker {
        private DJIMarker dGO;
        final TrackingMapLayer goS;
        private PointInfoMarker goU;
        private DJIBitmapDescriptor goV;
        private DJIBitmapDescriptor goW;

        private TrackTargetMarker(TrackingMapLayer trackingMapLayer0) {
        }

        TrackTargetMarker(TrackingMapLayer trackingMapLayer0, com.dji.industry.pilot.tracking.TrackingMapLayer.1 trackingMapLayer$10) {
        }

        DJIMarker Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location3D location3D0, boolean z) {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0, boolean z) {
        }

        void bDA() {
        }

        void bDB() {
        }

        void clear() {
        }
    }

    public static final String TAG;
    private CompositeDisposable cCd;
    public static final int cqX;
    private GestureDetector dDe;
    private TrackTargetMarker goC;
    private PinPointsMarker goD;
    private RNGMarker goE;
    private DJIMarker goF;
    private boolean goG;
    private boolean goH;
    private boolean goI;
    private Disposable goJ;
    private int goK;
    private static final int goL;
    private static final int goM;
    private static final int goN;
    private Disposable goO;

    private void Illllll(Long long0) throws Exception {
        this.goD.bDz();
        this.goO = null;
        this.goI = false;
    }

    private void Illllllllllllllllllllllll(float f, float f1) {
    }

    private void Ooooooooooo(Integer integer0) throws Exception {
    }

    static DJIMap Wwwwwwwwwwwwwwwwwwwww(TrackingMapLayer trackingMapLayer0) {
    }

    static DJIMap Wwwwwwwwwwwwwwwwwwwwww(TrackingMapLayer trackingMapLayer0) {
    }

    static DJIMap Wwwwwwwwwwwwwwwwwwwwwww(TrackingMapLayer trackingMapLayer0) {
    }

    static DJIMap Wwwwwwwwwwwwwwwwwwwwwwww(TrackingMapLayer trackingMapLayer0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
        Point point0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIMarker0.bSs());
        Model pinPointEditorView$Model0 = new Model();
        pinPointEditorView$Model0.gqz = (float)point0.x;
        pinPointEditorView$Model0.gqA = (float)point0.y;
        pinPointEditorView$Model0.lat = dJIMarker0.bSs().latitude;
        pinPointEditorView$Model0.lng = dJIMarker0.bSs().longitude;
        pinPointEditorView$Model0.alt = (float)(((Float)dJIMarker0.getTag()));
        pinPointEditorView$Model0.gqy = PinPointService.getInstance().bDk();
        pinPointEditorView$Model0.gqx = 1;
        int v = this.goD.Wwwwwwwwwwwwwwwwwwwwwww(dJIMarker0);
        if(Navigator.getCurrentActivity() != null) {
            PinPointEditorView pinPointEditorView0 = new PinPointEditorView(Navigator.getCurrentActivity());
            pinPointEditorView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new OnActionListener(v, pinPointEditorView$Model0) {
                final TrackingMapLayer goS;
                final Model goT;
                final int val$index;

                @Override  // com.dji.industry.pilot.tracking.pinpoint.view.PinPointEditorView$OnActionListener
                public void V(float f) {
                    DJILatLng dJILatLng0 = new DJILatLng(this.goT.lat, this.goT.lng, ((double)f));
                    Scheduler scheduler0 = AndroidSchedulers.eiu();
                    TrackingMapLayer.Wwwwwwwwwwwwwwwwwwwwwwwww(this.goS).Wwwwwwwwwwwwwwwwwwwwwwww(PinPointService.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new UpdatePinPoint(this.val$index, dJILatLng0)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(scheduler0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.TrackingMapLayer.2.GDd255x1s-LIk6_A8-m_Ibz2Ajc.INSTANCE, -..Lambda.TrackingMapLayer.2.UhrxACelLZZBw3QmKw4ezK_z4CQ.INSTANCE));
                }

                @Override  // com.dji.industry.pilot.tracking.pinpoint.view.PinPointEditorView$OnActionListener
                public void Www(double f, double f1) {
                }

                private static void bDw() throws Exception {
                }

                private static void bDx() throws Exception {
                }

                private static void bDy() throws Exception {
                }

                public static void lambda$4mdpgYntG7nTGkOhREifzfscYxM(Throwable throwable0) {
                }

                public static void lambda$GDd255x1s-LIk6_A8-m_Ibz2Ajc() {
                }

                public static void lambda$L8Gt1k8xM8P8m3L5W2Nronc0W9A(Throwable throwable0) {
                }

                public static void lambda$MZ_4GvB-YaqanQ80qnJxJTk_q-w() {
                }

                public static void lambda$UhrxACelLZZBw3QmKw4ezK_z4CQ(Throwable throwable0) {
                }

                public static void lambda$a3VmuXMidbzgUA6RlwDHWH9t-uo() {
                }

                @Override  // com.dji.industry.pilot.tracking.pinpoint.view.PinPointEditorView$OnActionListener
                public void onDelete() {
                    Scheduler scheduler0 = AndroidSchedulers.eiu();
                    TrackingMapLayer.Wwwwwwwwwwwwwwwwwwwwwwwww(this.goS).Wwwwwwwwwwwwwwwwwwwwwwww(PinPointService.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DeletePinPoint(this.val$index)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(scheduler0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.TrackingMapLayer.2.a3VmuXMidbzgUA6RlwDHWH9t-uo.INSTANCE, -..Lambda.TrackingMapLayer.2.4mdpgYntG7nTGkOhREifzfscYxM.INSTANCE));
                }

                private static void u(Throwable throwable0) throws Exception {
                }

                private static void v(Throwable throwable0) throws Exception {
                }

                private static void x(Throwable throwable0) throws Exception {
                }
            });
            pinPointEditorView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(pinPointEditorView$Model0);
        }
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwww(TrackingMapLayer trackingMapLayer0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMapLayer trackingMapLayer0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMapLayer trackingMapLayer0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMapLayer trackingMapLayer0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMapLayer trackingMapLayer0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMapLayer trackingMapLayer0) {
    }

    static DJIMarker Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMapLayer trackingMapLayer0) {
    }

    static PinPointsMarker Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMapLayer trackingMapLayer0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location3D location3D0) throws Exception {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0, Point point1) {
    }

    static TrackTargetMarker Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMapLayer trackingMapLayer0) {
    }

    static DJILatLng Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMapLayer trackingMapLayer0, float f, float f1) {
        return trackingMapLayer0.Kkkkkkkkkkkkkkkkkkk(f, f1);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMapLayer trackingMapLayer0, DJIMarker dJIMarker0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMapLayer trackingMapLayer0, boolean z) {
    }

    static Point Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMapLayer trackingMapLayer0, DJILatLng dJILatLng0) {
        return trackingMapLayer0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJILatLng0);
    }

    static RNGMarker Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMapLayer trackingMapLayer0) {
    }

    static DJIMarker Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMapLayer trackingMapLayer0, DJIMarker dJIMarker0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, Long long0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMapLayer trackingMapLayer0, float f, float f1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackTrackInfo smartTrackTrackInfo0) throws Exception {
        boolean z = smartTrackTrackInfo0.getMode() == SmartTrackTargetMode.NORMAL;
        SmartTrackPositionInfo smartTrackPositionInfo0 = smartTrackTrackInfo0.getPositionInfo();
        Location3D location3D0 = smartTrackPositionInfo0 == null ? new Location3D(0.0, 0.0, 0.0f) : new Location3D(smartTrackPositionInfo0.getLat(), smartTrackPositionInfo0.getLng(), smartTrackPositionInfo0.getAlt());
        if(!location3D0.isAvailable() && SmartTrackService.getInstance().getCurrentState() == SmartTrackState.SPOTLIGHT) {
            location3D0 = PinPointService.getInstance().bDQ();
        }
        this.goC.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(location3D0, z);
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMapLayer trackingMapLayer0, DJIMarker dJIMarker0, Point point0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMapLayer trackingMapLayer0, boolean z) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0, Point point0) {
    }

    public void bDo() {
    }

    private void bDp() {
    }

    private void bDq() {
    }

    private void bDr() {
    }

    private void bDs() {
    }

    private void bDt() {
    }

    private static void bDu() throws Exception {
    }

    private static void bDv() throws Exception {
    }

    private void cr(List list0) throws Exception {
        this.goD.ct(list0);
    }

    private static SmartTrackTrackInfo cs(List list0) throws Exception {
    }

    public static void lambda$7TjgIE_hfNRoS9Nns-Kdfq_8ECQ(TrackingMapLayer trackingMapLayer0, SmartTrackTrackInfo smartTrackTrackInfo0) {
    }

    public static SmartTrackTrackInfo lambda$8hH5lEHWVbNJbvuyQOAELkbTnhs(List list0) {
        return TrackingMapLayer.cs(list0);
    }

    public static void lambda$An5qhyavRuS7wOMNGO2nk_26sTc(TrackingMapLayer trackingMapLayer0, float f, float f1, Long long0) {
    }

    public static void lambda$Fr-Iq5cj4pCzgRlbDCIPozfE_nY() {
    }

    public static void lambda$KiPPvWBC8Kz3dU19wlXOEUx60-U(TrackingMapLayer trackingMapLayer0, List list0) {
        trackingMapLayer0.cr(list0);
    }

    public static void lambda$bPMXXzbxefukvVQSnYMLo1eDsA0(Throwable throwable0) {
    }

    public static void lambda$gkmmCQ1ny1bRE-2Dqg1v8On4Zy0(Throwable throwable0) {
    }

    public static void lambda$hel82WvmYKRuSLL4wc3cJ_IzuT8() {
    }

    public static void lambda$mryiIUKPDnLwCfVAwLAAd-TUUoI(TrackingMapLayer trackingMapLayer0, Long long0) {
    }

    public static void lambda$pw5h9LqFgDSMnu43ifnWPlxqsWs(TrackingMapLayer trackingMapLayer0, Integer integer0) {
        trackingMapLayer0.Ooooooooooo(integer0);
    }

    public static void lambda$wfKmURGtWftpWSo_UiPTKcG80z4(TrackingMapLayer trackingMapLayer0, Location3D location3D0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.goK = Pandora.getContext().getResources().getDrawable(0x7F0804C4).getIntrinsicHeight() * 4 / 5;  // drawable:ic_pin_map_drag
        this.dDe = new GestureDetector(Pandora.getContext(), new GestureDetector.SimpleOnGestureListener() {
            private boolean goP;
            private boolean goQ;
            private boolean goR;
            final TrackingMapLayer goS;

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onDown(MotionEvent motionEvent0) {
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onScroll(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
                TrackingMapLayer.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.goS);
                if((this.goP) && (TrackingMapLayer.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.goS))) {
                    Point point0 = TrackingMapLayer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.goS, TrackingMapLayer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.goS).bSs());
                    if(((int)Math.sqrt(Math.pow(((float)point0.x) - motionEvent1.getX(), 2.0) + Math.pow(((float)point0.y) - motionEvent1.getY(), 2.0))) > 30) {
                        TrackingMapLayer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.goS, true);
                        float f2 = motionEvent1.getY() - ((float)TrackingMapLayer.Wwwwwwwwwwwwwwwwwwwwwwwwww(this.goS));
                        float f3 = motionEvent1.getX();
                        DJILatLng dJILatLng0 = TrackingMapLayer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.goS, f3, f2);
                        TrackingMapLayer.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.goS).Kkkkkkkkkkkkkk(dJILatLng0);
                    }
                }
                return true;
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent0) {
            }
        });
        this.dDe.setIsLongpressEnabled(false);
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer
    public void onDJIMapReady(DJIMap dJIMap0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer
    public void onDestroy() {
    }

    public boolean onInterceptTouch(MotionEvent motionEvent0) {
    }

    public boolean onTouchEvent(MotionEvent motionEvent0) {
        if(motionEvent0.getActionMasked() == 1) {
            if(this.goG) {
                this.bDq();
            }
            this.bDs();
            this.bDr();
        }
        return motionEvent0.getActionMasked() == 0 || (this.dDe.onTouchEvent(motionEvent0));
    }

    private static void s(Throwable throwable0) throws Exception {
    }

    private static void t(Throwable throwable0) throws Exception {
    }
}

