package com.dji.industry.pilot.missionflight.mapping.map;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.model.missionflight.MappingCameraModel;
import com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer;
import com.dji.industry.pilot.missionflight.common.MissionWorkMode;
import com.dji.industry.pilot.missionflight.map.MapDragHelper;
import com.dji.industry.pilot.missionflight.map.MapUtils;
import com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingAdvanced2DModel;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingBasic2DModel;
import com.dji.industry.pilot.missionflight.mapping.setting.model.Overview;
import com.dji.industry.pilot.utils.GpsUtils;
import com.dji.mapkit.core.callback.MapScreenShotListener;
import com.dji.mapkit.core.maps.DJIMap.OnMarkerDragListener;
import com.dji.mapkit.core.maps.DJIMap;
import com.dji.mapkit.core.models.DJIBitmapDescriptor;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.models.annotations.DJIMarker;
import com.dji.mapkit.core.models.annotations.DJIMarkerOptions;
import com.dji.mapkit.core.models.annotations.DJIPolygon;
import com.dji.mapkit.core.models.annotations.DJIPolygonOptions;
import com.dji.mapkit.core.models.annotations.DJIPolyline;
import com.dji.mapkit.core.models.annotations.DJIPolylineOptions;
import io.reactivex.CompletableEmitter;
import java.util.List;

public class MappingMapLayerImpl extends BaseMapViewLayer implements MappingMapLayer {
    @interface MarkerIconRes {
        public static final int ADDER_POINT;
        public static final int BREAK_POINT;
        public static final int EDGE_POINT_CHECKED;
        public static final int EDGE_POINT_NORMAL;
        public static final int NORMAL_START_POINT;

    }

    private MissionWorkMode dro;
    private boolean dtA;
    private Runnable fAB;
    private MapScreenShotListener fAC;
    private static final int fAn;
    private final PointF fBA;
    private final PointF fBB;
    private final MapDragHelper fBC;
    private boolean fBD;
    private OnMarkerDragListener fBI;
    private static final float fBL;
    private static final float fBM;
    private static final int fBN;
    private static final int fBO;
    private DJIMarker fBR;
    private DJIMarkerOptions fBS;
    private View fBX;
    private boolean fBZ;
    private DJIPolyline fBt;
    private DJIMarkerOptions fBw;
    private DJIPolylineOptions fBx;
    private final List fBy;
    private DJIMarker fBz;
    private static final int fFE;
    private static final int fFF;
    private String fFG;
    private final List fFH;
    private final List fFI;
    private DJIPolygon fFJ;
    private DJILatLng fFK;
    private DJIMarker fFL;
    private DJIPolyline fFM;
    private DJIPolylineOptions fFN;
    private MapEventListener fFO;
    private DJIPolygon fFP;
    private MappingSettingManager fFQ;
    private int fFR;
    private boolean fFS;

    public MappingMapLayerImpl(MissionWorkMode missionWorkMode0) {
    }

    private void Kkkkkkkkkkkkkkkkkkk(Bitmap bitmap0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void V(List list0) {
    }

    private void Wwwwwwwwwww(DJILatLng dJILatLng0) {
        Point point0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJILatLng0);
        if(point0 != null) {
            int v = (int)AndUtil.getDimension(0x7F07078C);  // dimen:mission_mapping_area_offset
            DJILatLng dJILatLng1 = this.Kkkkkkkkkkkkkkkkkkk(((float)(point0.x - v)), ((float)(point0.y - v)));
            DJILatLng dJILatLng2 = this.Kkkkkkkkkkkkkkkkkkk(((float)(point0.x + v)), ((float)(point0.y - v)));
            DJILatLng dJILatLng3 = this.Kkkkkkkkkkkkkkkkkkk(((float)(point0.x - v)), ((float)(point0.y + v)));
            DJILatLng dJILatLng4 = this.Kkkkkkkkkkkkkkkkkkk(((float)(point0.x + v)), ((float)(point0.y + v)));
            this.fBy.add(dJILatLng1);
            DJILatLng dJILatLng5 = MapUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJILatLng1, dJILatLng3);
            this.fBy.add(dJILatLng5);
            this.fBy.add(dJILatLng3);
            DJILatLng dJILatLng6 = MapUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJILatLng3, dJILatLng4);
            this.fBy.add(dJILatLng6);
            this.fBy.add(dJILatLng4);
            DJILatLng dJILatLng7 = MapUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJILatLng4, dJILatLng2);
            this.fBy.add(dJILatLng7);
            this.fBy.add(dJILatLng2);
            DJILatLng dJILatLng8 = MapUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJILatLng2, dJILatLng1);
            this.fBy.add(dJILatLng8);
            this.fFJ = this.dAa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJIPolygonOptions().aC(4.0f).ys(AndUtil.jb(0x7F060276)).dr(this.fBy));  // color:mission_mapping_area
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fBy, true);
            this.ad(this.fBy);
            MapEventListener mappingMapLayer$MapEventListener0 = this.fFO;
            if(mappingMapLayer$MapEventListener0 != null) {
                mappingMapLayer$MapEventListener0.bpV();
            }
        }
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwww(String s, boolean z) {
        int v;
        if(this.dAa == null) {
            return;
        }
        this.fFG = s;
        if(z) {
            this.bmD();
            v = 500;
        }
        else {
            v = 0;
        }
        MapUtils.bmQ().postDelayed(this.fAB, ((long)v));
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.map.MappingMapLayer
    public void Wwwwwwwwwwww(String s, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    static DJILatLng Wwwwwwwwwwwwwwwwwwwwww(MappingMapLayerImpl mappingMapLayerImpl0) {
    }

    static DJIPolyline Wwwwwwwwwwwwwwwwwwwwwww(MappingMapLayerImpl mappingMapLayerImpl0) {
    }

    static DJIPolylineOptions Wwwwwwwwwwwwwwwwwwwwwwww(MappingMapLayerImpl mappingMapLayerImpl0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwww(MappingMapLayerImpl mappingMapLayerImpl0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwww(MappingMapLayerImpl mappingMapLayerImpl0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMapLayerImpl mappingMapLayerImpl0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMapLayerImpl mappingMapLayerImpl0) {
        return mappingMapLayerImpl0.fFI;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
    }

    static MapEventListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMapLayerImpl mappingMapLayerImpl0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
    }

    static DJIPolygon Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMapLayerImpl mappingMapLayerImpl0) {
    }

    private DJIBitmapDescriptor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, boolean z) {
    }

    static DJIPolygon Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMapLayerImpl mappingMapLayerImpl0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, boolean z) {
        for(int v = 0; true; ++v) {
            boolean z1 = true;
            if(v >= list0.size()) {
                break;
            }
            DJILatLng dJILatLng0 = (DJILatLng)list0.get(v);
            if(v % 2 == 0) {
                DJIMarker dJIMarker0 = this.dAa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fBw.Kkkk(dJILatLng0).lK(this.dro == MissionWorkMode.EDIT).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.sK((v == list0.size() - 2 ? 1 : 0))));
                if(this.dro != MissionWorkMode.EDIT) {
                    z1 = false;
                }
                dJIMarker0.setVisible(z1);
                this.fFH.add(dJIMarker0);
                MapEventListener mappingMapLayer$MapEventListener0 = this.fFO;
                if(mappingMapLayer$MapEventListener0 != null && (z)) {
                    mappingMapLayer$MapEventListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(v / 2, dJILatLng0);
                }
            }
            else {
                DJILatLng dJILatLng1 = (DJILatLng)list0.get(v - 1);
                float f = GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJILatLng1.latitude, dJILatLng1.longitude, dJILatLng0.latitude, dJILatLng0.longitude) * 2.0f;
                if(this.dro != MissionWorkMode.EDIT) {
                    z1 = false;
                }
                DJIMarker dJIMarker1 = this.dAa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fBS.Kkkk(dJILatLng0).lK(z1).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, z1)));
                if(z1) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIMarker1);
                }
                else {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIMarker1);
                }
                dJIMarker1.setTag(Float.valueOf(f));
                this.fFI.add(dJIMarker1);
            }
        }
        this.fFR = list0.size() / 2 - 1;
        MapEventListener mappingMapLayer$MapEventListener1 = this.fFO;
        if(mappingMapLayer$MapEventListener1 != null) {
            mappingMapLayer$MapEventListener1.sI(this.fFR);
        }
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingBasic2DModel mappingBasic2DModel0) {
    }

    static DJIMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMapLayerImpl mappingMapLayerImpl0) {
        return mappingMapLayerImpl0.dAa;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJIMarker dJIMarker0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingAdvanced2DModel mappingAdvanced2DModel0) {
    }

    static MapScreenShotListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMapLayerImpl mappingMapLayerImpl0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJIMarker dJIMarker0) {
        if(this.fFH.isEmpty()) {
            return;
        }
        if(this.fFR != v) {
            dJIMarker0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.sK(1));
            if(this.fFR >= 0 && this.fFR < this.fFH.size()) {
                ((DJIMarker)this.fFH.get(this.fFR)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.sK(0));
            }
            this.fFR = v;
            MapEventListener mappingMapLayer$MapEventListener0 = this.fFO;
            if(mappingMapLayer$MapEventListener0 != null) {
                mappingMapLayer$MapEventListener0.sI(v);
            }
        }
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMapLayerImpl mappingMapLayerImpl0, int v, DJIMarker dJIMarker0) {
    }

    static DJIMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMapLayerImpl mappingMapLayerImpl0) {
    }

    static DJILatLng Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMapLayerImpl mappingMapLayerImpl0, DJILatLng dJILatLng0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, CompletableEmitter completableEmitter0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMapLayerImpl mappingMapLayerImpl0, int v, DJILatLng dJILatLng0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMapLayerImpl mappingMapLayerImpl0, int v, DJIMarker dJIMarker0) {
        mappingMapLayerImpl0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, dJIMarker0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMapLayerImpl mappingMapLayerImpl0, DJIMarker dJIMarker0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMapLayerImpl mappingMapLayerImpl0, List list0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMapLayerImpl mappingMapLayerImpl0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0, float f) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.map.MappingMapLayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapEventListener mappingMapLayer$MapEventListener0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.map.MappingMapLayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingSettingManager mappingSettingManager0) {
        this.fFQ = mappingSettingManager0;
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Overview overview0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.industry.pilot.flightbase.map.PilotMapView$OnMapClickListener
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.mapkit.core.maps.DJIMap$OnMarkerClickListener
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
    }

    private void ad(List list0) {
    }

    private void ae(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void af(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void ag(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void ah(List list0) {
    }

    private static void aie() throws Exception {
    }

    private void bmD() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void bpW() {
    }

    private void clear() {
        for(Object object0: this.fFH) {
            ((DJIMarker)object0).remove();
        }
        for(Object object1: this.fFI) {
            ((DJIMarker)object1).remove();
        }
        this.fFH.clear();
        this.fFI.clear();
        DJIPolyline dJIPolyline0 = this.fFM;
        if(dJIPolyline0 != null) {
            dJIPolyline0.remove();
        }
        DJIPolygon dJIPolygon0 = this.fFJ;
        if(dJIPolygon0 != null) {
            dJIPolygon0.remove();
        }
        DJIMarker dJIMarker0 = this.fFL;
        if(dJIMarker0 != null) {
            dJIMarker0.remove();
        }
        DJIMarker dJIMarker1 = this.fBR;
        if(dJIMarker1 != null) {
            dJIMarker1.remove();
        }
        DJIPolyline dJIPolyline1 = this.fBt;
        if(dJIPolyline1 != null) {
            dJIPolyline1.remove();
        }
        DJIPolygon dJIPolygon1 = this.fFP;
        if(dJIPolygon1 != null) {
            dJIPolygon1.remove();
        }
        this.fFP = null;
        this.fFK = null;
        this.fBt = null;
        this.fFL = null;
        this.fBR = null;
        this.fFM = null;
        this.fFJ = null;
        this.fFS = false;
        this.fFR = -1;
        this.fBy.clear();
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.map.MappingMapLayer
    public void jb(boolean z) {
    }

    public static void lambda$GTZVKAE9s717WfxTbDX94VZKSxA(MappingMapLayerImpl mappingMapLayerImpl0, Bitmap bitmap0) {
    }

    public static void lambda$_5nwqHpDGX20qG-9HkIeSjCJZdY() {
    }

    public static void lambda$bEtqYt05gPptT3GLIhucsNm79p4(MappingMapLayerImpl mappingMapLayerImpl0, Bitmap bitmap0, CompletableEmitter completableEmitter0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void onClear() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.mapkit.core.maps.DJIMapView$OnDJIMapReadyCallback
    public void onDJIMapReady(DJIMap dJIMap0) {
        super.onDJIMapReady(dJIMap0);
        boolean z = true;
        this.fBw = new DJIMarkerOptions().lK(this.dro == MissionWorkMode.EDIT).yq(4);
        DJIMarkerOptions dJIMarkerOptions0 = new DJIMarkerOptions();
        if(this.dro != MissionWorkMode.EDIT) {
            z = false;
        }
        this.fBS = dJIMarkerOptions0.lK(z).yq(4);
        this.fFN = new DJIPolylineOptions().aE(3.0f).yt(AndUtil.jb(0x7F0601A2)).aD(AndUtil.getDimension(0x7F070647));  // color:mapping_polygon_normal_stroke
        this.fBx = new DJIPolylineOptions().aE(3.0f).yt(AndUtil.jb(0x7F06026B)).aD(AndUtil.getDimension(0x7F070647));  // color:mission_edit_map_wayline
        MappingSettingManager mappingSettingManager0 = this.fFQ;
        if(mappingSettingManager0 != null) {
            this.fFO = mappingSettingManager0.bqh();
            this.V(this.fFQ.bqn());
            this.ag(this.fFQ.bqo());
            this.af(this.fFQ.bqp());
            this.Wwwwwwwwwwwww(this.fFQ.bqq());
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.industry.pilot.flightbase.map.layer.MapViewLayer
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.TouchEvent
    public boolean onInterceptTouch(MotionEvent motionEvent0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void onMappingMissionNameChange(String s) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.TouchEvent
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    private void sJ(int v) {
    }

    private DJIBitmapDescriptor sK(int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void sL(int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.map.MappingMapLayer
    public void setWorkMode(MissionWorkMode missionWorkMode0) {
    }

    class com.dji.industry.pilot.missionflight.mapping.map.MappingMapLayerImpl.1 implements Runnable {
        final MappingMapLayerImpl fFT;

        com.dji.industry.pilot.missionflight.mapping.map.MappingMapLayerImpl.1(MappingMapLayerImpl mappingMapLayerImpl0) {
        }

        @Override
        public void run() {
        }
    }


    class com.dji.industry.pilot.missionflight.mapping.map.MappingMapLayerImpl.2 implements OnMarkerDragListener {
        final MappingMapLayerImpl fFT;

        com.dji.industry.pilot.missionflight.mapping.map.MappingMapLayerImpl.2(MappingMapLayerImpl mappingMapLayerImpl0) {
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

