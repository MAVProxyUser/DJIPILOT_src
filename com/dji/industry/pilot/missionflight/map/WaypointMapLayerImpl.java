package com.dji.industry.pilot.missionflight.map;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer;
import com.dji.industry.pilot.missionflight.common.MissionWorkMode;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.HeadingModeChangeEvent;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.Poi;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.Point;
import com.dji.industry.pilot.utils.GpsUtils;
import com.dji.mapkit.core.callback.MapScreenShotListener;
import com.dji.mapkit.core.maps.DJIMap.OnMarkerDragListener;
import com.dji.mapkit.core.maps.DJIMap;
import com.dji.mapkit.core.models.DJIBitmapDescriptor;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.models.annotations.DJIMarker;
import com.dji.mapkit.core.models.annotations.DJIMarkerOptions;
import com.dji.mapkit.core.models.annotations.DJIPolyline;
import com.dji.mapkit.core.models.annotations.DJIPolylineOptions;
import dji.common.mission.waypoint.WaypointMissionHeadingMode;
import io.reactivex.CompletableEmitter;
import java.util.ArrayList;
import java.util.List;

public class WaypointMapLayerImpl extends BaseMapViewLayer implements WaypointMapLayer {
    @interface BitmapDesc {
        public static final int ADD_POINT;
        public static final int BREAK_POINT;
        public static final int CHECKED_START_POINT;
        public static final int NORMAL_START_POINT;
        public static final int POI_ACTIVE_POINT;
        public static final int POI_INACTIVE_POINT;

    }

    static class GoAroundPointLayer {
        DJIMarker fCc;
        DJIMarker fCd;
        DJIPolyline fCe;
        List pointList;

        private GoAroundPointLayer() {
            this.pointList = new ArrayList();
        }

        GoAroundPointLayer(com.dji.industry.pilot.missionflight.map.WaypointMapLayerImpl.1 waypointMapLayerImpl$10) {
        }

        public List bnm() {
        }

        public void bns() {
        }

        public void bnt() {
        }

        public void bnu() {
        }

        public void bnv() {
        }

        public void clear() {
            DJIMarker dJIMarker0 = this.fCc;
            if(dJIMarker0 != null) {
                dJIMarker0.remove();
                this.fCc = null;
            }
            DJIMarker dJIMarker1 = this.fCd;
            if(dJIMarker1 != null) {
                dJIMarker1.remove();
                this.fCd = null;
            }
            DJIPolyline dJIPolyline0 = this.fCe;
            if(dJIPolyline0 != null) {
                dJIPolyline0.remove();
                this.fCe = null;
            }
            for(Object object0: this.pointList) {
                ((PointModel)object0).destroy();
            }
            this.pointList.clear();
        }
    }

    static class PointModel {
        DJILatLng fCf;
        boolean fCg;
        float fCh;
        float fCi;
        boolean fCj;
        DJIMarker fCk;
        DJIMarker fCl;
        DJIMarker fCm;
        WaypointMissionHeadingMode headingMode;

        public PointModel(DJILatLng dJILatLng0) {
            this.fCf = dJILatLng0;
        }

        public void Wwwwwwwwwwww(DJILatLng dJILatLng0) {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
            return dJIMarker0 == this.fCk || dJIMarker0 == this.fCl || dJIMarker0 == this.fCm;
        }

        public void bnw() {
        }

        public void bnx() {
        }

        public void destroy() {
        }

        public WaypointMissionHeadingMode getHeadingMode() {
        }
    }

    private static final String TAG;
    private int coS;
    private MissionWorkMode dro;
    private boolean dtA;
    private Runnable fAB;
    private MapScreenShotListener fAC;
    private static final int fAn;
    private String fAy;
    private final PointF fBA;
    private final PointF fBB;
    private final MapDragHelper fBC;
    private boolean fBD;
    private DJIMarker fBE;
    private DJIMarkerOptions fBG;
    private boolean fBH;
    private OnMarkerDragListener fBI;
    private static final String fBK;
    private static final float fBL;
    private static final float fBM;
    private static final int fBN;
    private static final int fBO;
    private static final String fBP;
    private boolean fBQ;
    private DJIMarker fBR;
    private DJIMarkerOptions fBS;
    private DJIMarkerOptions fBT;
    private DJIMarkerOptions fBU;
    private MapEventListener fBV;
    private MapLocationCallback fBW;
    private View fBX;
    private int fBY;
    private boolean fBZ;
    private DJIPolyline fBt;
    private DJIMarkerOptions fBw;
    private DJIPolylineOptions fBx;
    private final List fBy;
    private DJIMarker fBz;
    private GoAroundPointLayer fCa;

    public WaypointMapLayerImpl(MissionWorkMode missionWorkMode0) {
    }

    private void Kkkkkkkkkkkkkkkkkkk(Bitmap bitmap0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkk(int v, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer
    public void V(List list0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.industry.pilot.flightbase.map.layer.MapViewLayer
    public void Wwwwwwwwwwww(Bundle bundle0) {
        super.Wwwwwwwwwwww(bundle0);
        bundle0.putInt("check_index", this.coS);
        bundle0.putSerializable("mission_work_mode", this.dro);
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer
    public void Wwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    private void Wwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
    }

    static DJIMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMapLayerImpl waypointMapLayerImpl0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
        if(this.fBt != null) {
            List list0 = this.bnm();
            list0.add(v, dJILatLng0);
            this.fBt.setPoints(list0);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
    }

    static MapScreenShotListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMapLayerImpl waypointMapLayerImpl0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
    }

    static DJIMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMapLayerImpl waypointMapLayerImpl0) {
    }

    private DJIBitmapDescriptor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, boolean z) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMapLayerImpl waypointMapLayerImpl0) {
        return waypointMapLayerImpl0.fBy;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMapLayerImpl waypointMapLayerImpl0, int v, DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z, boolean z1) {
    }

    static MapEventListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMapLayerImpl waypointMapLayerImpl0) {
    }

    private DJIBitmapDescriptor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z, float f, boolean z1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
        PointModel waypointMapLayerImpl$PointModel0 = (PointModel)this.fBy.get(v);
        waypointMapLayerImpl$PointModel0.Wwwwwwwwwwww(dJILatLng0);
        if(this.fBy.size() > 1) {
            boolean z = false;
            if(v != 0) {
                PointModel waypointMapLayerImpl$PointModel1 = (PointModel)this.fBy.get(v - 1);
                DJIMarker dJIMarker0 = waypointMapLayerImpl$PointModel0.fCl;
                DJILatLng dJILatLng1 = MapUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointMapLayerImpl$PointModel1.fCf, waypointMapLayerImpl$PointModel0.fCf);
                float f = GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointMapLayerImpl$PointModel1.fCf, waypointMapLayerImpl$PointModel0.fCf);
                dJIMarker0.Kkkkkkkkkkkkkk(dJILatLng1);
                dJIMarker0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, this.dro == MissionWorkMode.EDIT));
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIMarker0);
                dJIMarker0.setTag(Float.valueOf(f));
                dJIMarker0.Kkkkkkkkkkkkkk(dJILatLng1);
                this.sn(v - 1);
                this.Kkkkkkkkkkkkkkkkkkkkkkk(v - 1, v - 1 == this.coS);
            }
            if(v != this.fBy.size() - 1) {
                PointModel waypointMapLayerImpl$PointModel2 = (PointModel)this.fBy.get(v + 1);
                DJIMarker dJIMarker1 = waypointMapLayerImpl$PointModel2.fCl;
                DJILatLng dJILatLng2 = MapUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointMapLayerImpl$PointModel2.fCf, waypointMapLayerImpl$PointModel0.fCf);
                float f1 = GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointMapLayerImpl$PointModel2.fCf, waypointMapLayerImpl$PointModel0.fCf);
                dJIMarker1.Kkkkkkkkkkkkkk(dJILatLng2);
                dJIMarker1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f1, this.dro == MissionWorkMode.EDIT));
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIMarker1);
                dJIMarker1.setTag(Float.valueOf(f1));
            }
            this.sn(v);
            if(v == this.coS) {
                z = true;
            }
            this.Kkkkkkkkkkkkkkkkkkkkkkk(v, z);
        }
        this.bnf();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointModel waypointMapLayerImpl$PointModel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMapLayerImpl waypointMapLayerImpl0, int v, DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0) {
    }

    static DJIMarker Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMapLayerImpl waypointMapLayerImpl0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointModel waypointMapLayerImpl$PointModel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMapLayerImpl waypointMapLayerImpl0, int v, DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapEventListener waypointMapLayer$MapEventListener0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapLocationCallback waypointMapLayer$MapLocationCallback0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HeadingModeChangeEvent headingModeChangeEvent0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Poi poi0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.industry.pilot.flightbase.map.PilotMapView$OnMapClickListener
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
        if(this.dro == MissionWorkMode.EDIT) {
            this.Wwwwwwwwwwwwwwwwwww(dJILatLng0);
            MapEventListener waypointMapLayer$MapEventListener0 = this.fBV;
            if(waypointMapLayer$MapEventListener0 != null) {
                waypointMapLayer$MapEventListener0.Wwwwwwwwwwwwwwwww(dJILatLng0);
            }
            return true;
        }
        return super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJILatLng0);
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.mapkit.core.maps.DJIMap$OnMarkerClickListener
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
    }

    private static void aie() throws Exception {
    }

    private void bmD() {
    }

    private void bna() {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer
    public void bnb() {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer
    public void bnc() {
    }

    private void bnf() {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer
    public void bnh() {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer
    public void bnj() {
    }

    private void bnl() {
    }

    private List bnm() {
        List list0 = new ArrayList(this.fBy.size());
        for(Object object0: this.fBy) {
            list0.add(((PointModel)object0).fCf);
        }
        return list0;
    }

    private DJIBitmapDescriptor bnn() {
    }

    private void bno() {
    }

    private void bnp() {
    }

    private void bnq() {
    }

    private void bnr() {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer
    public void iN(boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer
    public void iP(boolean z) {
    }

    public static void lambda$U4qE4qAEYH2xeYH6Ohxd7hFvPO8(WaypointMapLayerImpl waypointMapLayerImpl0, Bitmap bitmap0) {
    }

    public static void lambda$eMCHZwWQHZqy3rCYerkomIm90K8(WaypointMapLayerImpl waypointMapLayerImpl0, Bitmap bitmap0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$lkA9wrTa0kYRxRdJbOgTsRp56rI() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.industry.pilot.flightbase.map.layer.MapViewLayer
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.mapkit.core.maps.DJIMapView$OnDJIMapReadyCallback
    public void onDJIMapReady(DJIMap dJIMap0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.industry.pilot.flightbase.map.layer.MapViewLayer
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.TouchEvent
    public boolean onInterceptTouch(MotionEvent motionEvent0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.TouchEvent
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer
    public void setWorkMode(MissionWorkMode missionWorkMode0) {
    }

    private DJIBitmapDescriptor sh(int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer
    public void si(int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer
    public void sj(int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WaypointMapLayer
    public void sk(int v) {
    }

    private void sn(int v) {
    }

    private void so(int v) {
    }

    private void sp(int v) {
    }

    class com.dji.industry.pilot.missionflight.map.WaypointMapLayerImpl.1 implements OnMarkerDragListener {
        final WaypointMapLayerImpl fCb;

        com.dji.industry.pilot.missionflight.map.WaypointMapLayerImpl.1(WaypointMapLayerImpl waypointMapLayerImpl0) {
        }

        @Override  // com.dji.mapkit.core.maps.DJIMap$OnMarkerDragListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
        }

        @Override  // com.dji.mapkit.core.maps.DJIMap$OnMarkerDragListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
        }

        @Override  // com.dji.mapkit.core.maps.DJIMap$OnMarkerDragListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
        }
    }


    class com.dji.industry.pilot.missionflight.map.WaypointMapLayerImpl.2 implements Runnable {
        final WaypointMapLayerImpl fCb;

        com.dji.industry.pilot.missionflight.map.WaypointMapLayerImpl.2(WaypointMapLayerImpl waypointMapLayerImpl0) {
        }

        @Override
        public void run() {
        }
    }

}

