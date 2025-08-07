package com.dji.industry.pilot.missionflight.map;

import android.graphics.Point;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import com.dji.industry.pilot.missionflight.common.MissionWorkMode;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.Poi;
import com.dji.mapkit.core.maps.DJIMap.OnMarkerClickListener;
import com.dji.mapkit.core.maps.DJIMap.OnMarkerDragListener;
import com.dji.mapkit.core.models.DJIBitmapDescriptor;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.models.annotations.DJIMarker;
import com.dji.mapkit.core.models.annotations.DJIMarkerOptions;
import com.dji.mapkit.core.models.annotations.DJIPolyline;
import com.dji.mapkit.core.models.annotations.DJIPolylineOptions;
import java.util.List;

public class WPMMapImpl extends BaseMissionMap implements WPMMap {
    @interface BitmapDesc {
        public static final int ADD_POINT;
        public static final int CHECKED_POINT;
        public static final int CHECKED_START_POINT;
        public static final int NORMAL_POINT;
        public static final int NORMAL_START_POINT;
        public static final int POI_ACTIVE_POINT;
        public static final int POI_INACTIVE_POINT;

    }

    private int coS;
    private OnMarkerClickListener dGK;
    private MissionWorkMode dro;
    private final PointF fBA;
    private final PointF fBB;
    private final MapDragHelper fBC;
    private boolean fBD;
    private DJIMarker fBE;
    private DJILatLng fBF;
    private DJIMarkerOptions fBG;
    private boolean fBH;
    private OnMarkerDragListener fBI;
    private MapEventListener fBs;
    private DJIPolyline fBt;
    private final List fBu;
    private final List fBv;
    private DJIMarkerOptions fBw;
    private DJIPolylineOptions fBx;
    private final List fBy;
    private DJIMarker fBz;

    public WPMMapImpl(MissionWorkMode missionWorkMode0) {
    }

    private DJILatLng Kkkkkkkkkkkkkkkkkkk(float f, float f1) {
    }

    private boolean Kkkkkkkkkkkkkkkkkkkkkk(MotionEvent motionEvent0) {
    }

    public void V(List list0) {
    }

    private void Wwwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WPMMap
    public void Wwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
        DJIMarker dJIMarker0 = this.fBE;
        if(dJIMarker0 == null) {
            this.fBE = this.dAa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fBG.Kkkk(dJILatLng0));
            return;
        }
        dJIMarker0.Kkkkkkkkkkkkkk(dJILatLng0);
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WPMMap
    public void Wwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(View view0, MotionEvent motionEvent0) {
        if(this.dro == MissionWorkMode.EDIT && (!this.fBu.isEmpty() || this.fBE != null)) {
            int v = motionEvent0.getAction();
            switch(v) {
                case 0: {
                    this.fBD = false;
                    if(this.fBz != null) {
                        float f2 = motionEvent0.getX();
                        float f3 = motionEvent0.getY();
                        this.fBA.set(f2, f3);
                        return true;
                    }
                    return false;
                }
                case 1: {
                    DJIMarker dJIMarker0 = this.fBz;
                    if(dJIMarker0 != null) {
                        if(this.fBD) {
                            this.fBI.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIMarker0);
                        }
                        else {
                            this.dGK.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIMarker0);
                        }
                        this.fBD = false;
                        this.fBz = null;
                        return true;
                    }
                    return false;
                }
                default: {
                    if(v == 2 && this.fBz != null) {
                        float f = motionEvent0.getX();
                        float f1 = motionEvent0.getY();
                        this.fBB.set(f, f1);
                        if(!this.fBD && ((MapDragHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fBA, this.fBB) > 2.0))) {
                            this.fBD = true;
                            this.fBI.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fBz);
                        }
                        if(this.fBD) {
                            DJILatLng dJILatLng0 = this.Kkkkkkkkkkkkkkkkkkk(motionEvent0.getX(), motionEvent0.getY());
                            if(dJILatLng0 != null) {
                                this.fBz.Kkkkkkkkkkkkkk(dJILatLng0);
                                this.fBI.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fBz);
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(WPMMapImpl wPMMapImpl0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(WPMMapImpl wPMMapImpl0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(WPMMapImpl wPMMapImpl0) {
        return wPMMapImpl0.fBy;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WPMMapImpl wPMMapImpl0) {
    }

    private Point Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WPMMapImpl wPMMapImpl0) {
    }

    static MapEventListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WPMMapImpl wPMMapImpl0) {
    }

    static DJIMarker Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WPMMapImpl wPMMapImpl0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WPMMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
    }

    static MissionWorkMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WPMMapImpl wPMMapImpl0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJIMarker dJIMarker0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WPMMapImpl wPMMapImpl0, int v, DJIMarker dJIMarker0) {
        wPMMapImpl0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, dJIMarker0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WPMMapImpl wPMMapImpl0, DJIMarker dJIMarker0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WPMMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WPMMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapEventListener wPMMap$MapEventListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Poi poi0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(com.dji.industry.pilot.missionflight.waypoint.setting.model.Point point0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.BaseMissionMap
    protected void axM() {
        super.axM();
        boolean z = true;
        this.fBw = new DJIMarkerOptions().lK(this.dro == MissionWorkMode.EDIT).yq(4);
        this.fBx = new DJIPolylineOptions().aE(3.0f).yt(this.mContext.getResources().getColor(0x7F06026B)).aD(this.mContext.getResources().getDimension(0x7F0706DA));  // color:mission_edit_map_wayline
        DJIMarkerOptions dJIMarkerOptions0 = new DJIMarkerOptions().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((this.fBH ? this.sh(5) : this.sh(6))).Illllllllllllllllllll(0.35f, 0.96f);
        if(this.dro != MissionWorkMode.EDIT) {
            z = false;
        }
        this.fBG = dJIMarkerOptions0.lK(z).yq(6);
        this.bng();
        this.dAa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.WPMMapImpl.aa0RTILBDW5bmKIdgf4Fxu7ZNQE(this));
        this.dAa.setOnMarkerClickListener(this.dGK);
        this.dAa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fBI);
        this.bni();
    }

    @Override  // com.dji.industry.pilot.missionflight.map.BaseMissionMap, com.dji.industry.pilot.missionflight.map.MissionMap
    public void bmD() {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.BaseMissionMap
    protected void bmG() {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WPMMap
    public void bna() {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WPMMap
    public void bnb() {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WPMMap
    public void bnc() {
    }

    private void bnf() {
    }

    private void bng() {
    }

    public void bnh() {
    }

    private void bni() {
    }

    private DJILatLng getCenterLocationOnScreen() {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WPMMap
    public void iN(boolean z) {
    }

    public void iO(boolean z) {
    }

    public static boolean lambda$2lEBtlvja5cIyQE2flBzDQVUahw(WPMMapImpl wPMMapImpl0, MotionEvent motionEvent0) {
        return wPMMapImpl0.Kkkkkkkkkkkkkkkkkkkkkk(motionEvent0);
    }

    public static void lambda$aa0RTILBDW5bmKIdgf4Fxu7ZNQE(WPMMapImpl wPMMapImpl0, DJILatLng dJILatLng0) {
    }

    public static boolean lambda$mK5vYInqsAet8iQvMW7-Je9SmZM(WPMMapImpl wPMMapImpl0, View view0, MotionEvent motionEvent0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WPMMap
    public void sd(int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.WPMMap
    public void setWorkMode(MissionWorkMode missionWorkMode0) {
    }

    private DJIBitmapDescriptor sh(int v) {
    }

    class com.dji.industry.pilot.missionflight.map.WPMMapImpl.1 implements OnMarkerClickListener {
        final WPMMapImpl fBJ;

        com.dji.industry.pilot.missionflight.map.WPMMapImpl.1(WPMMapImpl wPMMapImpl0) {
        }

        @Override  // com.dji.mapkit.core.maps.DJIMap$OnMarkerClickListener
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
        }
    }


    class com.dji.industry.pilot.missionflight.map.WPMMapImpl.2 implements OnMarkerDragListener {
        final WPMMapImpl fBJ;

        com.dji.industry.pilot.missionflight.map.WPMMapImpl.2() {
            WPMMapImpl.this = wPMMapImpl0;
            super();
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

}

