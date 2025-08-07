package com.dji.industry.pilot.missionflight.strip.map;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.dji.industry.pandora.Pandora;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.model.missionflight.MappingCameraModel;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer;
import com.dji.industry.pilot.missionflight.common.MissionWorkMode;
import com.dji.industry.pilot.missionflight.map.MapDragHelper;
import com.dji.industry.pilot.missionflight.map.MapUtils;
import com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager;
import com.dji.industry.pilot.missionflight.strip.setting.model.Overview;
import com.dji.industry.pilot.missionflight.strip.setting.model.StripAdvancedModel;
import com.dji.industry.pilot.missionflight.strip.setting.model.StripBasicModel;
import com.dji.industry.pilot.ppe.model.DjiLatLng;
import com.dji.industry.pilot.ppe.model.StripMapModel.Area;
import com.dji.industry.pilot.utils.GpsUtils;
import com.dji.mapkit.core.callback.MapScreenShotListener;
import com.dji.mapkit.core.maps.DJIMap.OnMarkerDragListener;
import com.dji.mapkit.core.maps.DJIMap;
import com.dji.mapkit.core.models.DJIBitmapDescriptor;
import com.dji.mapkit.core.models.DJIBitmapDescriptorFactory;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.models.annotations.DJIMarker;
import com.dji.mapkit.core.models.annotations.DJIMarkerOptions;
import com.dji.mapkit.core.models.annotations.DJIPolygon;
import com.dji.mapkit.core.models.annotations.DJIPolygonOptions;
import com.dji.mapkit.core.models.annotations.DJIPolyline;
import com.dji.mapkit.core.models.annotations.DJIPolylineOptions;
import dji.common.mission.waypoint.WaypointMissionHeadingMode;
import io.reactivex.CompletableEmitter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

public class StripMapLayerImpl extends BaseMapViewLayer implements StripMapLayer {
    @interface BitmapDesc {
        public static final int ADD_POINT;
        public static final int BREAK_POINT;
        public static final int CHECKED_START_POINT;
        public static final int NORMAL_START_POINT;
        public static final int POI_ACTIVE_POINT;
        public static final int POI_INACTIVE_POINT;

    }

    @interface MarkerIconRes {
        public static final int ADDER_POINT;
        public static final int BREAK_POINT;
        public static final int EDGE_POINT_CHECKED;
        public static final int EDGE_POINT_NORMAL;
        public static final int NORMAL_START_POINT;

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
        }

        public void Wwwwwwwwwwww(DJILatLng dJILatLng0) {
        }

        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
            return dJIMarker0 == this.fCk || dJIMarker0 == this.fCl || dJIMarker0 == this.fCm;
        }

        public void bnw() {
        }

        public void destroy() {
        }

        public WaypointMissionHeadingMode getHeadingMode() {
        }
    }

    private static final String TAG;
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
    private String fFG;
    private final List fFI;
    private DJIPolylineOptions fFN;
    private int fFR;
    private static final int fJJ;
    private MapEventListener fJK;
    private StripSettingManager fJL;
    private List fJM;
    private List fJN;
    private List fJO;
    private List fJP;
    private boolean fJQ;
    private List fJR;
    private List fJS;
    private int fJT;
    private List fJU;
    private List fJV;

    public StripMapLayerImpl(MissionWorkMode missionWorkMode0) {
    }

    private void Kkkkkkkkkkkkkkkkkkk(Bitmap bitmap0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkk(int v, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void V(List list0) {
    }

    private boolean Wwwwwwww(DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwww(String s, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.map.StripMapLayer
    public void Wwwwwwwwwwww(String s, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwww(DJILatLng dJILatLng0) {
        if(this.dAa == null) {
            return;
        }
        DJIMarker dJIMarker0 = this.fBR;
        if(dJIMarker0 != null) {
            dJIMarker0.remove();
        }
        if(dJILatLng0 != null && (Location2D.Wwwwwwwwwwwwwwwwww(dJILatLng0.latitude, dJILatLng0.longitude))) {
            this.fBR = this.dAa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJIMarkerOptions().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.sK(4)).lK(false).yq(5).Kkkk(dJILatLng0));
        }
    }

    private void Wwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
        LogUtil.d("StripMapLayerImpl", "addPoint: " + dJILatLng0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new PointModel(dJILatLng0));
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, dJILatLng0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, boolean z) {
    }

    static MapEventListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMapLayerImpl stripMapLayerImpl0) {
        return stripMapLayerImpl0.fJK;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, boolean z) {
    }

    private DJIBitmapDescriptor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, boolean z) {
        if(this.fBX == null) {
            this.fBX = LayoutInflater.from(Pandora.getContext()).inflate(0x7F0D0353, null);  // layout:view_mapping_edge_distance
        }
        if(this.fBX.getParent() != null) {
            ((ViewGroup)this.fBX.getParent()).removeAllViews();
        }
        if(this.dtA) {
            ((TextView)this.fBX.findViewById(0x7F0A034A)).setText(String.format(Locale.US, "%.1f%s", ((float)(f * 3.2808f)), "ft"));  // id:dist_text
        }
        else {
            ((TextView)this.fBX.findViewById(0x7F0A034A)).setText(String.format(Locale.US, "%.1f%s", f, "m"));  // id:dist_text
        }
        this.fBX.findViewById(0x7F0A0103).setVisibility((z ? 0 : 8));  // id:add_icon
        FrameLayout frameLayout0 = new FrameLayout(Pandora.getContext());
        frameLayout0.addView(this.fBX);
        frameLayout0.destroyDrawingCache();
        frameLayout0.measure(0, 0);
        frameLayout0.layout(0, 0, frameLayout0.getMeasuredWidth(), frameLayout0.getMeasuredHeight());
        frameLayout0.setDrawingCacheEnabled(true);
        return DJIBitmapDescriptorFactory.Kkkkkkkkk(frameLayout0.getDrawingCache(true));
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMapLayerImpl stripMapLayerImpl0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0) {
    }

    static DJIMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMapLayerImpl stripMapLayerImpl0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMapLayerImpl stripMapLayerImpl0, int v, DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripAdvancedModel stripAdvancedModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripBasicModel stripBasicModel0) {
    }

    static MapScreenShotListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMapLayerImpl stripMapLayerImpl0) {
        return stripMapLayerImpl0.fAC;
    }

    private DJIBitmapDescriptor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z, float f, boolean z1) {
    }

    private DJIBitmapDescriptor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, float f, boolean z1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
        if(this.fBy != null && this.fBy.size() > v) {
            PointModel stripMapLayerImpl$PointModel0 = (PointModel)this.fBy.get(v);
            stripMapLayerImpl$PointModel0.Wwwwwwwwwwww(dJILatLng0);
            if(this.fBy.size() > 1) {
                boolean z = false;
                if(v != 0) {
                    PointModel stripMapLayerImpl$PointModel1 = (PointModel)this.fBy.get(v - 1);
                    DJIMarker dJIMarker0 = stripMapLayerImpl$PointModel0.fCl;
                    DJILatLng dJILatLng1 = MapUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripMapLayerImpl$PointModel1.fCf, stripMapLayerImpl$PointModel0.fCf);
                    float f = GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripMapLayerImpl$PointModel1.fCf, stripMapLayerImpl$PointModel0.fCf);
                    dJIMarker0.Kkkkkkkkkkkkkk(dJILatLng1);
                    dJIMarker0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, this.dro == MissionWorkMode.EDIT));
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIMarker0);
                    dJIMarker0.setTag(Float.valueOf(f));
                    dJIMarker0.Kkkkkkkkkkkkkk(dJILatLng1);
                    this.sn(v - 1);
                    this.Kkkkkkkkkkkkkkkkkkkkkkk(v - 1, v - 1 == this.fFR);
                }
                if(v != this.fBy.size() - 1) {
                    PointModel stripMapLayerImpl$PointModel2 = (PointModel)this.fBy.get(v + 1);
                    DJIMarker dJIMarker1 = stripMapLayerImpl$PointModel2.fCl;
                    DJILatLng dJILatLng2 = MapUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripMapLayerImpl$PointModel2.fCf, stripMapLayerImpl$PointModel0.fCf);
                    float f1 = GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripMapLayerImpl$PointModel2.fCf, stripMapLayerImpl$PointModel0.fCf);
                    dJIMarker1.Kkkkkkkkkkkkkk(dJILatLng2);
                    if(this.dro == MissionWorkMode.EDIT) {
                        z = true;
                    }
                    dJIMarker1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f1, z));
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIMarker1);
                    dJIMarker1.setTag(Float.valueOf(f1));
                }
                this.sn(v);
                this.fFR = v;
                this.Kkkkkkkkkkkkkkkkkkkkkkk(v, true);
            }
            this.bnf();
        }
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMapLayerImpl stripMapLayerImpl0, int v, DJILatLng dJILatLng0) {
        stripMapLayerImpl0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, dJILatLng0);
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0, float f) {
    }

    static DJIMap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMapLayerImpl stripMapLayerImpl0) {
        return stripMapLayerImpl0.dAa;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bitmap bitmap0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointModel stripMapLayerImpl$PointModel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMapLayerImpl stripMapLayerImpl0, int v) {
        stripMapLayerImpl0.sd(v);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMapLayerImpl stripMapLayerImpl0, int v, DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0, List list1) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.map.StripMapLayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapEventListener stripMapLayer$MapEventListener0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.map.StripMapLayer
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripSettingManager stripSettingManager0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Overview overview0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.industry.pilot.flightbase.map.PilotMapView$OnMapClickListener
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
        int v = 0;
        if(this.dro == MissionWorkMode.EDIT) {
            if(!this.fJQ) {
                if(!this.Wwwwwwww(dJILatLng0)) {
                    MapEventListener stripMapLayer$MapEventListener0 = this.fJK;
                    if(stripMapLayer$MapEventListener0 != null) {
                        stripMapLayer$MapEventListener0.brF();
                    }
                    return true;
                }
                this.Wwwwwwwwwwwwwwwwwww(dJILatLng0);
                MapEventListener stripMapLayer$MapEventListener1 = this.fJK;
                if(stripMapLayer$MapEventListener1 != null) {
                    stripMapLayer$MapEventListener1.Wwwwwwwww(dJILatLng0);
                }
                this.sd(this.fBy.size() - 1);
                return true;
            }
            if(this.fJR != null) {
                while(v < this.fJR.size()) {
                    if(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aB(((Area)this.fJR.get(v)).getPolygonPoints()), dJILatLng0)) {
                        this.fJT = v;
                        this.tj(v);
                        return true;
                    }
                    ++v;
                }
            }
            return true;
        }
        if(this.dro == MissionWorkMode.SELECT_AREA && this.fJR != null) {
            while(v < this.fJR.size()) {
                if(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aB(((Area)this.fJR.get(v)).getPolygonPoints()), dJILatLng0)) {
                    if(this.fJV.contains(Integer.valueOf(v))) {
                        this.fJV.remove(Integer.valueOf(v));
                    }
                    else {
                        this.fJV.add(Integer.valueOf(v));
                    }
                    MapEventListener stripMapLayer$MapEventListener2 = this.fJK;
                    if(stripMapLayer$MapEventListener2 != null) {
                        stripMapLayer$MapEventListener2.ax(this.fJV);
                    }
                    this.az(this.fJV);
                    return super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJILatLng0);
                }
                ++v;
            }
        }
        return super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJILatLng0);
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.mapkit.core.maps.DJIMap$OnMarkerClickListener
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
    }

    private void aA(List list0) {
        this.fJU.clear();
        if(list0 != null && this.fJN != null && list0.size() > 0) {
            for(int v = this.fJU.size(); v < list0.size(); ++v) {
                this.fJU.add(v, Integer.valueOf(0));
            }
            this.brG();
            for(Object object0: list0) {
                DJIPolylineOptions dJIPolylineOptions0 = new DJIPolylineOptions().aE(3.0f).yt(AndUtil.jb(0x7F060341)).aD(AndUtil.getDimension(0x7F070647));  // color:strip_polygon_normal_stroke
                dJIPolylineOptions0.lS(true);
                dJIPolylineOptions0.setPoints(this.aB(((Area)object0).getPolygonPoints()));
                dJIPolylineOptions0.Kk(new DJILatLng(((DjiLatLng)((Area)object0).getPolygonPoints().get(0)).latitude, ((DjiLatLng)((Area)object0).getPolygonPoints().get(0)).longitude));
                DJIPolyline dJIPolyline0 = this.dAa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIPolylineOptions0);
                this.fJN.add(dJIPolyline0);
            }
            return;
        }
        this.brG();
    }

    private List aB(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void aC(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void aD(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void aI(List list0) {
    }

    private void ae(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void af(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void ag(List list0) {
    }

    private static void aie() throws Exception {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void ay(List list0) {
    }

    private void az(List list0) {
    }

    private void bnf() {
    }

    private List bnm() {
        List list0 = new ArrayList(this.fBy.size());
        for(Object object0: this.fBy) {
            list0.add(((PointModel)object0).fCf);
        }
        return list0;
    }

    private DJIBitmapDescriptor bnn() {
        return DJIBitmapDescriptorFactory.yl(0x7F08054B);  // drawable:ic_waypoint_map_photo
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void bpW() {
    }

    private void brG() {
    }

    private void clear() {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.map.StripMapLayer
    public void jb(boolean z) {
    }

    public static void lambda$Ij0FE3CZeW1V3uih4oaWT9iPYWg(StripMapLayerImpl stripMapLayerImpl0, Bitmap bitmap0) {
    }

    public static void lambda$opdbBKPhD-iIO68hklY36gjqs_k() {
        StripMapLayerImpl.aie();
    }

    public static void lambda$vQVSmvL04QYHG5Ev1ZuCMl09y84(StripMapLayerImpl stripMapLayerImpl0, Bitmap bitmap0, CompletableEmitter completableEmitter0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void onClear() {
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

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void onStripMissionNameChange(String s) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.TouchEvent
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    private void sJ(int v) {
    }

    private DJIBitmapDescriptor sK(int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void sL(int v) {
    }

    private void sd(int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.map.StripMapLayer
    public void setWorkMode(MissionWorkMode missionWorkMode0) {
    }

    private DJIBitmapDescriptor sh(int v) {
    }

    private void sn(int v) {
    }

    private void ti(int v) {
        MapEventListener stripMapLayer$MapEventListener0 = this.fJK;
        if(stripMapLayer$MapEventListener0 != null) {
            stripMapLayer$MapEventListener0.O(this.fJT, v);
        }
    }

    private void tj(int v) {
        if(this.fJR != null && v >= 0 && v < this.fJR.size()) {
            for(Object object0: this.fJP) {
                ((DJIPolygon)object0).remove();
            }
            for(Object object1: this.fJO) {
                ((DJIMarker)object1).remove();
            }
            for(Object object2: this.fJS) {
                ((DJIMarker)object2).remove();
            }
            this.fJS.clear();
            this.fJO.clear();
            this.fJP.clear();
            for(int v1 = 0; v1 < this.fJR.size(); ++v1) {
                Area stripMapModel$Area0 = (Area)this.fJR.get(v1);
                if(v1 == v) {
                    DJIPolygon dJIPolygon0 = this.dAa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJIPolygonOptions().aC(4.0f).ys(AndUtil.jb(0x7F060342)).dr(this.aB(stripMapModel$Area0.getPolygonPoints())));  // color:strip_polygon_selected_exe
                    this.fJP.add(dJIPolygon0);
                    DJIBitmapDescriptor dJIBitmapDescriptor0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, true, 0.0f, false);
                    DJIMarker dJIMarker0 = this.dAa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fBw.Kkkk(new DJILatLng(stripMapModel$Area0.getCenterPoint().latitude, stripMapModel$Area0.getCenterPoint().longitude)).lK(false).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIBitmapDescriptor0));
                    this.fJO.add(dJIMarker0);
                    Iterator iterator3 = this.aB(stripMapModel$Area0.getStartPoints()).iterator();
                    for(int v2 = 0; iterator3.hasNext(); ++v2) {
                        Object object3 = iterator3.next();
                        DJIBitmapDescriptor dJIBitmapDescriptor1 = v2 == ((int)(((Integer)this.fJU.get(v1)))) ? this.sh(3) : this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(false, 0.0f, false);
                        DJIMarker dJIMarker1 = this.dAa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fBw.Kkkk(((DJILatLng)object3)).lK(false).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIBitmapDescriptor1));
                        this.fJS.add(dJIMarker1);
                    }
                }
                else {
                    DJIPolygon dJIPolygon1 = this.dAa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJIPolygonOptions().aC(4.0f).ys(AndUtil.jb(0x7F060343)).dr(this.aB(stripMapModel$Area0.getPolygonPoints())));  // color:strip_polygon_selected_un_exe
                    this.fJP.add(dJIPolygon1);
                    DJIBitmapDescriptor dJIBitmapDescriptor2 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, false, 0.0f, false);
                    DJIMarker dJIMarker2 = this.dAa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fBw.Kkkk(new DJILatLng(stripMapModel$Area0.getCenterPoint().latitude, stripMapModel$Area0.getCenterPoint().longitude)).lK(false).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIBitmapDescriptor2));
                    this.fJO.add(dJIMarker2);
                }
            }
        }
    }

    private void tk(int v) {
    }

    class com.dji.industry.pilot.missionflight.strip.map.StripMapLayerImpl.1 implements Runnable {
        final StripMapLayerImpl fJW;

        com.dji.industry.pilot.missionflight.strip.map.StripMapLayerImpl.1(StripMapLayerImpl stripMapLayerImpl0) {
        }

        @Override
        public void run() {
        }
    }


    class com.dji.industry.pilot.missionflight.strip.map.StripMapLayerImpl.2 implements OnMarkerDragListener {
        final StripMapLayerImpl fJW;

        com.dji.industry.pilot.missionflight.strip.map.StripMapLayerImpl.2(StripMapLayerImpl stripMapLayerImpl0) {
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

