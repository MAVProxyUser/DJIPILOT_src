package com.dji.industry.pilot.missionflight.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.ViewGroup;
import com.dji.industry.pandora.utils.NetworkUtil;
import com.dji.industry.pilot.common.event.NullEvent;
import com.dji.industry.pilot.flightbase.flyzone.FlyZoneController;
import com.dji.mapkit.core.callback.MapScreenShotListener;
import com.dji.mapkit.core.callback.OnCameraChangeListener;
import com.dji.mapkit.core.camera.DJICameraUpdateFactory;
import com.dji.mapkit.core.maps.DJIMap.MapType;
import com.dji.mapkit.core.maps.DJIMap;
import com.dji.mapkit.core.models.DJIBitmapDescriptorFactory;
import com.dji.mapkit.core.models.DJICameraPosition.Builder;
import com.dji.mapkit.core.models.DJICameraPosition;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.models.annotations.DJIMarker;
import com.dji.mapkit.core.models.annotations.DJIMarkerOptions;
import com.dji.mapkit.core.models.annotations.DJIPolyline;
import com.dji.mapkit.core.models.annotations.DJIPolylineOptions;
import com.hwangjr.rxbus.RxBus;
import java.util.LinkedList;

public class BaseMissionMap implements View, MissionMap {
    protected DJIMap dAa;
    private boolean dGN;
    private final LinkedList dIA;
    private final LinkedList dIB;
    private static final float dId;
    private static final int dIe;
    private static final int dIf;
    private DJIMarker dIr;
    protected boolean dIw;
    private final LinkedList dIx;
    private final LinkedList dIy;
    private final LinkedList dIz;
    private FlyZoneController dKq;
    private OnCameraChangeListener fAA;
    private Runnable fAB;
    private MapScreenShotListener fAC;
    private static final int fAm;
    private static final int fAn;
    protected MissionMapOptions fAo;
    protected ViewGroup fAp;
    protected MissionMapView fAq;
    private Presenter fAr;
    protected OnMapReadyListener fAs;
    private boolean fAt;
    private DJILatLng fAu;
    private DJIMarker fAv;
    private DJIMarker fAw;
    private DJIMarker fAx;
    protected String fAy;
    private boolean fAz;
    protected Object mBusListener;
    protected Context mContext;

    private void Kkkkkkkkkkkkkkkkkkk(Bitmap bitmap0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.BaseMissionMapContract$View
    public void Mm(float f) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.MissionMap
    public void Wwwwwwwwwwwww(String s, boolean z) {
        int v;
        if(this.dAa == null) {
            return;
        }
        this.fAy = s;
        if(z) {
            this.bmD();
            v = 500;
        }
        else {
            v = 0;
        }
        MapUtils.bmQ().postDelayed(this.fAB, ((long)v));
    }

    @Override  // com.dji.industry.pilot.missionflight.map.BaseMissionMapContract$View
    public void Wwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.BaseMissionMapContract$View
    public void Wwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.BaseMissionMapContract$View
    public void Wwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
        this.fAu = dJILatLng0;
        if(this.fAo.fBc) {
            DJIMap dJIMap0 = this.dAa;
            if(dJIMap0 != null && (this.fAt)) {
                DJIMarker dJIMarker0 = this.fAv;
                if(dJIMarker0 == null) {
                    this.fAv = dJIMap0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJIMarkerOptions().Kkkk(dJILatLng0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIBitmapDescriptorFactory.yl(this.fAo.fBd)));
                    return;
                }
                dJIMarker0.Kkkkkkkkkkkkkk(dJILatLng0);
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMap dJIMap0) {
        this.dAa = dJIMap0;
        this.fAt = true;
        this.dAa.bRv().lE(false);
        this.dAa.bRv().lD(this.dGN);
        this.dAa.bRv().setCompassEnabled(false);
        this.dAa.bRv().setMyLocationButtonEnabled(false);
        this.dAa.bRv().setZoomControlsEnabled(false);
        if(NetworkUtil.isNetworkAvailable(this.mContext)) {
            this.dAa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapType.Hybrid);
        }
        this.axM();
        OnMapReadyListener missionMap$OnMapReadyListener0 = this.fAs;
        if(missionMap$OnMapReadyListener0 != null) {
            missionMap$OnMapReadyListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dAa);
        }
        this.bmA();
        this.fAr.bmI();
        this.dKq = new FlyZoneController(this.dAa, this.mContext);
        this.dKq.onStart();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPosition dJICameraPosition0) {
    }

    static MapScreenShotListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseMissionMap baseMissionMap0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseMissionMap baseMissionMap0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseMissionMap baseMissionMap0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.MissionMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapReadyListener missionMap$OnMapReadyListener0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.MissionMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionMapOptions missionMapOptions0, ViewGroup viewGroup0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.MissionMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapType dJIMap$MapType0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.MissionMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0, int v) {
    }

    protected void axM() {
    }

    private void ayE() {
    }

    private void ayF() {
    }

    private DJIPolylineOptions ayG() {
        return new DJIPolylineOptions().aE(2.0f).aD(this.mContext.getResources().getDimension(0x7F0706DA)).lS(this.fAo.fBn).aF(2.0f).yt(this.fAo.fBl);  // dimen:mission_edit_map_waline_width
    }

    private void ayH() {
        this.dIx.addAll(this.dIz);
        this.dIx.addAll(this.dIy);
        this.dIy.clear();
        this.dIz.clear();
        if(!this.dIx.isEmpty()) {
            DJIPolylineOptions dJIPolylineOptions0 = this.ayG();
            dJIPolylineOptions0.setPoints(this.dIx);
            this.dIB.addAll(this.dIA);
            for(Object object0: this.dIB) {
                ((DJIPolyline)object0).remove();
            }
            this.dIA.clear();
            this.dIB.clear();
            DJIPolyline dJIPolyline0 = this.dAa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIPolylineOptions0);
            this.dIA.add(dJIPolyline0);
            this.dIw = true;
        }
    }

    @Override  // com.dji.industry.pilot.missionflight.map.MissionMap
    public void ayM() {
    }

    private void aye() {
        DJIMap dJIMap0 = this.dAa;
        if(dJIMap0 != null) {
            DJICameraPosition dJICameraPosition0 = dJIMap0.bRu();
            DJICameraPosition dJICameraPosition1 = new Builder().Kkkkkkkk(dJICameraPosition0.gUb).aq(dJICameraPosition0.zoom).ar(dJICameraPosition0.tilt).as(0.0f).bSt();
            this.dAa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraUpdateFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJICameraPosition1));
        }
    }

    private void bmA() {
        RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("tag_mission_map_rotate_compass", Float.valueOf(0.0f));
        this.dAa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fAA);
    }

    @Override  // com.dji.industry.pilot.missionflight.map.MissionMap
    public void bmB() {
        DJILatLng dJILatLng0 = this.fAu;
        if(dJILatLng0 != null) {
            DJIMap dJIMap0 = this.dAa;
            if(dJIMap0 != null) {
                dJIMap0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraUpdateFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPosition.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJILatLng0, ((float)this.fAo.fBk))));
            }
        }
    }

    private void bmC() {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.MissionMap
    public void bmD() {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.BaseMissionMapContract$View
    public void bmE() {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.BaseMissionMapContract$View
    public void bmF() {
    }

    protected void bmG() {
    }

    private void bmH() {
    }

    private void bmz() {

        class com.dji.industry.pilot.missionflight.map.BaseMissionMap.1 {
            final BaseMissionMap fAD;

            com.dji.industry.pilot.missionflight.map.BaseMissionMap.1(BaseMissionMap baseMissionMap0) {
            }

            public void onClearTrace(NullEvent nullEvent0) {
            }

            public void onGoCenter(NullEvent nullEvent0) {
            }

            public void onRotateGestureEnabled(Boolean boolean0) {
            }

            public void onSwitchType(MapType dJIMap$MapType0) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.missionflight.map.MissionMap
    public void iG(boolean z) {
    }

    public static void lambda$I-AcNHXCYoF7kBBtwgI2b-bDnDc(BaseMissionMap baseMissionMap0, DJIMap dJIMap0) {
    }

    public static void lambda$r1bYQ7KY3ScmiU3oFPcb-MF7APM(BaseMissionMap baseMissionMap0) {
    }

    public static void lambda$rrLOTceW_jY8crYtS_LZgLN6zMk(BaseMissionMap baseMissionMap0, Bitmap bitmap0) {
        baseMissionMap0.Kkkkkkkkkkkkkkkkkkk(bitmap0);
    }

    public static void lambda$zh5z_OVBwoy7xoZPtUDH9HRR0p8(BaseMissionMap baseMissionMap0, DJICameraPosition dJICameraPosition0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.MissionMap
    public void onCreate(Bundle bundle0) {
        this.fAq.onCreate(bundle0);
        this.fAr.start();
        this.fAq.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.BaseMissionMap.I-AcNHXCYoF7kBBtwgI2b-bDnDc(this));
        this.bmz();
    }

    @Override  // com.dji.industry.pilot.missionflight.map.MissionMap
    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.MissionMap
    public void onLowMemory() {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.MissionMap
    public void onPause() {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.MissionMap
    public void onResume() {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.MissionMap
    public void onSaveInstanceState(Bundle bundle0) {
        this.fAq.onSaveInstanceState(bundle0);
    }

    @Override  // com.dji.industry.pilot.missionflight.map.MissionMap
    public void onStart() {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.MissionMap
    public void onStop() {
    }

    private void setRotateGesturesEnabled(boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.map.BaseMissionMapContract$View
    public void tooYoung(float f) {
    }

    class com.dji.industry.pilot.missionflight.map.BaseMissionMap.2 implements Runnable {
        final BaseMissionMap fAD;

        com.dji.industry.pilot.missionflight.map.BaseMissionMap.2(BaseMissionMap baseMissionMap0) {
        }

        @Override
        public void run() {
            if(this.fAD.dAa != null) {
                MapScreenShotListener mapScreenShotListener0 = BaseMissionMap.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fAD);
                this.fAD.dAa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mapScreenShotListener0);
            }
        }
    }

}

