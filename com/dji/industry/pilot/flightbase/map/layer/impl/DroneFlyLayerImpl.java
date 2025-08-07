package com.dji.industry.pilot.flightbase.map.layer.impl;

import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import com.dji.industry.pilot.common.event.NullEvent;
import com.dji.industry.pilot.flightbase.map.PointGPSInfoMarker;
import com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer;
import com.dji.industry.pilot.flightbase.map.layer.DroneFlyLayer.MapCenterLock;
import com.dji.industry.pilot.flightbase.map.layer.DroneFlyLayer;
import com.dji.mapkit.core.maps.DJIMap.OnMarkerClickListener;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.models.annotations.DJIMarker;
import com.dji.mapkit.core.models.annotations.DJIPolyline;
import com.dji.mapkit.core.models.annotations.DJIPolylineOptions;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.Disposable;
import java.util.BitSet;
import java.util.LinkedList;

public class DroneFlyLayerImpl extends BaseMapViewLayer implements DroneFlyLayer, OnMarkerClickListener {
    private static final String TAG;
    private double dHO;
    private double dHP;
    private Disposable dHV;
    private static final int dHX;
    private static final int dHY;
    private static final int dHZ;
    private final LinkedList dIA;
    private final LinkedList dIB;
    private DJILatLng dIC;
    private float dID;
    private float dIE;
    private double dIF;
    private double dIG;
    private float dIH;
    private MapCenterLock dII;
    private boolean dIJ;
    private boolean dIK;
    private boolean dIL;
    private boolean dIM;
    private int dIN;
    private int dIO;
    private int dIP;
    private boolean dIQ;
    private boolean dIR;
    private static final int dIS;
    private static final int dIT;
    private static final int dIU;
    private static final int dIV;
    private BitSet dIW;
    private static final double dIa;
    private static final double dIb;
    private static final double dIc;
    private static final float dId;
    private static final int dIe;
    private static final int dIf;
    private DJIKey dIg;
    private DJIKey dIh;
    private DJIKey dIi;
    private DJIKey dIj;
    private DJIKey dIk;
    private DJIKey dIl;
    private double dIm;
    private double dIn;
    private double dIo;
    private boolean dIp;
    private DJIMarker dIq;
    private DJIMarker dIr;
    private DJIMarker dIs;
    private PointGPSInfoMarker dIt;
    private PointGPSInfoMarker dIu;
    private DJIPolyline dIv;
    private boolean dIw;
    private final LinkedList dIx;
    private final LinkedList dIy;
    private final LinkedList dIz;
    private DJIKey dwh;
    private DJIKey dyZ;

    private void Kkkkkk(Long long0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkk(float f, float f1) {

        class com.dji.industry.pilot.flightbase.map.layer.impl.DroneFlyLayerImpl.2 implements ValueAnimator.AnimatorUpdateListener {
            final DroneFlyLayerImpl dIZ;
            final float dJa;
            final float dJb;

            com.dji.industry.pilot.flightbase.map.layer.impl.DroneFlyLayerImpl.2(DroneFlyLayerImpl droneFlyLayerImpl0, float f, float f1) {
            }

            @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator0) {
            }
        }

    }

    private void Uuuuuuuuu(float f) {
    }

    private void Uuuuuuuuuu(float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
        if(this.dIq != null && this.dAa != null && (this.dIM)) {
            this.ayE();
            this.dIy.add(dJILatLng0);
            if(this.dIy.size() > 1) {
                if(!this.dIA.isEmpty() && !this.dIw) {
                    ((DJIPolyline)this.dIA.getLast()).setPoints(this.dIy);
                    return;
                }
                DJIPolylineOptions dJIPolylineOptions0 = this.ayG();
                dJIPolylineOptions0.setPoints(this.dIy);
                DJIPolyline dJIPolyline0 = this.dAa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIPolylineOptions0);
                this.dIA.add(dJIPolyline0);
                this.dIw = false;
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneFlyLayerImpl droneFlyLayerImpl0) {
    }

    static DJIMarker Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneFlyLayerImpl droneFlyLayerImpl0) {
    }

    static DJIMarker Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneFlyLayerImpl droneFlyLayerImpl0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapCenterLock droneFlyLayer$MapCenterLock0, float f) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneFlyLayerImpl droneFlyLayerImpl0, float f) {
        droneFlyLayerImpl0.Uuuuuuuuuu(f);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneFlyLayerImpl droneFlyLayerImpl0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0, DJILatLng dJILatLng1) {

        class com.dji.industry.pilot.flightbase.map.layer.impl.DroneFlyLayerImpl.1 implements ValueAnimator.AnimatorUpdateListener {
            final DJILatLng dIX;
            final DJILatLng dIY;
            final DroneFlyLayerImpl dIZ;

            com.dji.industry.pilot.flightbase.map.layer.impl.DroneFlyLayerImpl.1(DroneFlyLayerImpl droneFlyLayerImpl0, DJILatLng dJILatLng0, DJILatLng dJILatLng1) {
            }

            @Override  // android.animation.ValueAnimator$AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator0) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.industry.pilot.flightbase.map.PilotMapView$OnMapClickListener
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.mapkit.core.maps.DJIMap$OnMarkerClickListener
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
    }

    private void ayC() {
    }

    private void ayD() {
    }

    private void ayE() {
    }

    private void ayF() {
    }

    private DJIPolylineOptions ayG() {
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

    private void ayI() {
        if(this.dAa == null) {
            return;
        }
        if(this.dIs != null) {
            this.Uuuuuuuuu(this.dIH + this.dID - this.dAa.bRu().bearing);
        }
    }

    private void ayJ() {
    }

    private void ayK() {
    }

    private void ayL() {
    }

    private void ayM() {
    }

    private DJILatLng ayN() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer
    public void ayo() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.DroneFlyLayer
    public void ayp() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.DroneFlyLayer
    public void ayq() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.DroneFlyLayer
    public void ayr() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.DroneFlyLayer
    public void ays() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.DroneFlyLayer
    public void ayt() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.DroneFlyLayer
    public void ayu() {
        this.dIL = false;
        this.ayL();
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.DroneFlyLayer
    public void ayv() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.DroneFlyLayer
    public void ayw() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.DroneFlyLayer
    public void ayx() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.DroneFlyLayer
    public void dP(boolean z) {
    }

    private void dR(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.DroneFlyLayer
    public MapCenterLock getMapCenterLock() {
    }

    private boolean isHeadingValid() {
        return ((this.dID >= 0.0f && this.dIE >= 0.0f)) || ((this.dID <= 0.0f)) && ((this.dIE <= 0.0f));
    }

    public static void lambda$UNLYWosF2leN_bk52-WTwxdJfc8(DroneFlyLayerImpl droneFlyLayerImpl0, Long long0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.DroneFlyLayer
    public void nr(int v) {
    }

    private void nt(int v) {
    }

    @Subscribe(tags = {@Tag("tag_pilot_map_clear_trace")}, thread = EventThread.MAIN_THREAD)
    public void onClearTrace(NullEvent nullEvent0) {
        this.ayM();
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.industry.pilot.flightbase.map.layer.MapViewLayer
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.industry.pilot.flightbase.map.layer.MapViewLayer
    public void onDestroy() {
    }

    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(View view0, MotionEvent motionEvent0) {
        switch(motionEvent0.getAction()) {
            case 0: {
                this.dIR = true;
                return true;
            }
            case 1: {
                this.dIR = false;
                return true;
            }
            default: {
                return true;
            }
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.DroneFlyLayer
    public void setMapCenterLock(MapCenterLock droneFlyLayer$MapCenterLock0) {
        this.dII = droneFlyLayer$MapCenterLock0;
        if(this.dAa != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(droneFlyLayer$MapCenterLock0, -1.0f);
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.layer.BaseMapViewLayer, com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.flightbase.map.layer.impl.DroneFlyLayerImpl.3 {
        static final int[] dJc;

        static {
        }
    }

}

